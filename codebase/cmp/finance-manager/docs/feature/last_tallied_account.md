# Last tallied account

## Goal

Show when each account was last manually marked as tallied. From the Accounts screen, a user can mark an account as tallied and record the current timestamp at the time of the action.

Marking an account is a personal acknowledgement. It does not calculate a balance, create a transaction, or verify reconciliation.

## Default and behavior

- Store the last tallied timestamp as a nullable Unix epoch timestamp in milliseconds. `null` means “Never tallied.”
- New accounts and existing accounts start as never tallied. Older backups without the field also restore as never tallied.
- Avoid using 01 Jan 2020 at 12 AM as the default. It looks like a real update and could also be a legitimate timestamp. A nullable value distinguishes the two states without a special date.
- The user explicitly selects **Mark as tallied**. Capture the current time once when the action is handled, and save it for that account. Repeating the action replaces the previous timestamp.
- Ordinary account edits, transactions, balance recalculations, archiving and unarchiving preserve the timestamp.
- The action records the current time only. Selecting a past date and keeping a tally history are outside this feature.

## Accounts screen

- Display **Last tallied** with the saved date and time in the device's local time zone, using the existing date/time formatting conventions. Show **Never tallied** for an unset value.
- Add **Mark as tallied** to the account's existing overflow menu in `AccountsMenuBottomSheet`. Make it available for each account, including archived accounts displayed on the screen.
- Pass the selected account ID through the menu event and event handler to the ViewModel. Close the menu after a successful update and let the existing account flow refresh the row.
- Prevent duplicate submissions while an update is in progress. On failure, keep the prior value and show an actionable error using the screen's feedback conventions. If the account no longer exists, report that it could not be updated and refresh the list.
- A confirmation dialog is unnecessary for this reversible, low-impact timestamp update. Use localized Compose resources for the action, label, empty state and feedback.

## Persistence and compatibility

1. Add a nullable `lastTalliedTimestamp` property to `Account` and `AccountEntity`, with a default of `null`. Use `last_tallied_timestamp` for the Room column and serialized field. Update both entity/domain mappers.
2. Increment the Room database version from the current version (1) to 2. Add and register a non-destructive migration that adds a nullable INTEGER column with no non-null default. Export the new schema and retain the old schema. Check the existing migration registration and supported upgrade paths before choosing the migration implementation.
3. Ensure backup and restore retain the timestamp when present and decode old records without it. Preserve the stored instant across time zones.
4. Add a focused DAO update for the timestamp by account ID, returning the affected row count. Expose it through `AccountRepository` and its implementation. Update only the timestamp to avoid overwriting concurrent balance or account edits.
5. Follow the existing data-change notification convention so the update is included in backup/change tracking. Only signal a successful change when a row was updated.

## Implementation steps

### 1. Data and domain

- Implement the schema, migration, mapping and serialization changes above.
- Add an `UpdateAccountLastTalliedUseCase` that accepts the account ID, obtains the current milliseconds from the injected `DateTimeKit`, and delegates the focused update to the repository.
- Return a success/failure result based on the affected row count and follow existing database error-handling conventions. Keep time acquisition injectable for deterministic tests.

### 2. Presentation

- Extend the account list item content data and `GetAllAccountsListItemDataListUseCase` to expose the formatted timestamp or the localized empty state.
- Add a menu action and event in the existing Accounts screen event flow. Wire the account ID to the ViewModel and the new use case.
- Observe the existing account flow for the updated value. Handle in-progress and failure states without showing a successful timestamp before persistence succeeds.
- Register new dependencies with the existing Koin conventions.

### 3. Verification

- Unit test the use case with a fixed clock, including repeated updates and a missing account.
- Test mapping and backup/restore round trips with both a timestamp and an older payload without the field.
- Test the migration with a version 1 database containing accounts and transactions. Verify existing data is preserved and the new column is null.
- Test the DAO update affects only the requested account's timestamp and preserves its other fields.
- Test the Accounts ViewModel and UI for the selected account, menu dismissal, refreshed timestamp, failure feedback and duplicate taps.
- Verify new, existing and archived accounts, local time formatting, and that editing an account preserves the saved timestamp.
- Run the Finance Manager unit and instrumented tests, app debug assembly, Detekt and lint.

## Acceptance criteria

- Every account displays either its last manually recorded tally time or “Never tallied.”
- Selecting **Mark as tallied** persists the current timestamp for the selected account only and updates the displayed value.
- The value survives app restarts and backup/restore, and existing installations upgrade without losing data.
- Creating or editing accounts and changing balances do not mark accounts as tallied automatically.
