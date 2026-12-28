# Feature Plan: Archiving Account

## 1. Overview
Add the ability to **archive** (and **unarchive**) an account from the **Accounts** screen, and document all side effects across the Finance Manager codebase.

> [!NOTE]
> No code changes are included in this step. This document is the implementation plan and side-effect analysis.

---

## 2. Current State in Codebase
- **Database (`AccountEntity`)**: `isArchived: Boolean = false` (`is_archived` column, default `0`) already exists in [AccountEntity.kt](file:///Users/abhimanyu/Documents/projects/make-apps-simple/codebase/cmp/finance-manager/src/main/java/com/makeappssimple/abhimanyu/finance/manager/android/common/data/database/model/AccountEntity.kt) and is already handled in [ManualDatabaseMigration.kt](file:///Users/abhimanyu/Documents/projects/make-apps-simple/codebase/cmp/finance-manager/src/main/java/com/makeappssimple/abhimanyu/finance/manager/android/common/data/database/migrations/ManualDatabaseMigration.kt).
- **Domain Model (`Account`)**: [Account.kt](file:///Users/abhimanyu/Documents/projects/make-apps-simple/codebase/cmp/finance-manager/src/main/java/com/makeappssimple/abhimanyu/finance/manager/android/common/domain/model/Account.kt) does **not** yet expose `isArchived`, and `AccountEntity.asExternalModel()` / `Account.asEntity()` do not map it.
- **Accounts Screen**: Currently supports **Edit**, **Set as Default**, and **Delete** (only when not default and not used in transactions) via `AccountsMenuBottomSheet`.

---

## 3. Implementation Plan

### 3.1. Domain & Data Layer
1. **Update `Account` domain model** ([Account.kt](file:///Users/abhimanyu/Documents/projects/make-apps-simple/codebase/cmp/finance-manager/src/main/java/com/makeappssimple/abhimanyu/finance/manager/android/common/domain/model/Account.kt)):
   - Add `val isArchived: Boolean = false` (with `@EncodeDefault` and `@SerialName("is_archived")`).
2. **Update mappers**:
   - Map `isArchived` in `AccountEntity.asExternalModel()` ([AccountEntity.kt](file:///Users/abhimanyu/Documents/projects/make-apps-simple/codebase/cmp/finance-manager/src/main/java/com/makeappssimple/abhimanyu/finance/manager/android/common/data/database/model/AccountEntity.kt)).
   - Map `isArchived` in `Account.asEntity()` (used by [AccountRepositoryImpl.kt](file:///Users/abhimanyu/Documents/projects/make-apps-simple/codebase/cmp/finance-manager/src/main/java/com/makeappssimple/abhimanyu/finance/manager/android/common/data/repository/account/AccountRepositoryImpl.kt)).
3. **Add Archive/Unarchive Use Case** (or reuse `UpdateAccountsUseCase`):
   - Create `ArchiveAccountUseCase` / `UnarchiveAccountUseCase` (or `UpdateAccountArchivedStateUseCase(id: Int, isArchived: Boolean)`) that fetches the account by ID, copies it with `isArchived`, and updates it via `AccountRepository.updateAccounts(...)`.

### 3.2. Accounts Screen Presentation & UI
1. **Bottom Sheet & Menu** ([AccountsScreenBottomSheetType.kt](file:///Users/abhimanyu/Documents/projects/make-apps-simple/codebase/cmp/finance-manager/src/main/java/com/makeappssimple/abhimanyu/finance/manager/android/common/presentation/feature/accounts/accounts/bottom_sheet/AccountsScreenBottomSheetType.kt)):
   - Update `AccountsScreenBottomSheetType.Menu` to include `isArchiveVisible: Boolean` and `isUnarchiveVisible: Boolean` (or `isArchived: Boolean`).
   - Optionally add `ArchiveConfirmation` (similar to `DeleteConfirmation` / `SetAsDefaultConfirmation`) if confirmation is desired before archiving.
2. **UI Events & Handler** ([AccountsScreenUIEvent.kt](file:///Users/abhimanyu/Documents/projects/make-apps-simple/codebase/cmp/finance-manager/src/main/java/com/makeappssimple/abhimanyu/finance/manager/android/common/presentation/feature/accounts/accounts/event/AccountsScreenUIEvent.kt), [AccountsScreenUIEventHandler.kt](file:///Users/abhimanyu/Documents/projects/make-apps-simple/codebase/cmp/finance-manager/src/main/java/com/makeappssimple/abhimanyu/finance/manager/android/common/presentation/feature/accounts/accounts/event/AccountsScreenUIEventHandler.kt)):
   - Add `OnAccountsMenuBottomSheet.ArchiveButtonClick(accountId: Int)` and `UnarchiveButtonClick(accountId: Int)` (plus confirmation events if a confirmation sheet is used).
   - Pass `isArchived` from `OnAccountsListItemContent.Click` to configure `Menu`.
3. **ViewModel & State** ([AccountsScreenViewModel.kt](file:///Users/abhimanyu/Documents/projects/make-apps-simple/codebase/cmp/finance-manager/src/main/java/com/makeappssimple/abhimanyu/finance/manager/android/common/presentation/feature/accounts/accounts/view_model/AccountsScreenViewModel.kt), `AccountsScreenUIStateEvents.kt`):
   - Add `archiveAccount()` / `unarchiveAccount()` state events using `clickedItemId`.
4. **List Display** ([GetAllAccountsListItemDataListUseCase.kt](file:///Users/abhimanyu/Documents/projects/make-apps-simple/codebase/cmp/finance-manager/src/main/java/com/makeappssimple/abhimanyu/finance/manager/android/common/presentation/feature/accounts/accounts/use_case/GetAllAccountsListItemDataListUseCase.kt), [AccountsScreenUI.kt](file:///Users/abhimanyu/Documents/projects/make-apps-simple/codebase/cmp/finance-manager/src/main/java/com/makeappssimple/abhimanyu/finance/manager/android/common/ui/feature/accounts/accounts/screen/AccountsScreenUI.kt)):
   - Group or section archived accounts separately (e.g., an "Archived" section at the bottom, or a filter/toggle) so users can still see and unarchive them.
   - Add string resources for "Archive", "Unarchive", and any confirmation dialog text.

---

## 4. Side Effects Across the Codebase

Archiving an account affects every feature that reads `Account` via `AccountRepository` / `AccountDao`:

| Area / File | Current Behavior | Side Effect & Recommended Handling |
| :--- | :--- | :--- |
| **Default Account & Zero Balance** ([AccountsScreenViewModel.kt](file:///Users/abhimanyu/Documents/projects/make-apps-simple/codebase/cmp/finance-manager/src/main/java/com/makeappssimple/abhimanyu/finance/manager/android/common/presentation/feature/accounts/accounts/view_model/AccountsScreenViewModel.kt), [GetAllAccountsListItemDataListUseCase.kt](file:///Users/abhimanyu/Documents/projects/make-apps-simple/codebase/cmp/finance-manager/src/main/java/com/makeappssimple/abhimanyu/finance/manager/android/common/presentation/feature/accounts/accounts/use_case/GetAllAccountsListItemDataListUseCase.kt)) | Default account cannot be deleted (`!isDefaultAccount(account.name)`). | **Side effect**: Archiving the default account would leave `defaultAccountId` pointing to an archived account; archiving a non-zero balance account would hide active funds.<br>**Handling**: Disallow archiving the default account and non-zero balance accounts (`!isDefault && !isArchived && account.balanceAmount.value == 0L`), and disallow setting an archived account as default (`isSetAsDefaultVisible = !isDefault && !isArchived`). |
| **Home Screen Totals** ([HomeScreenViewModel.kt](file:///Users/abhimanyu/Documents/projects/make-apps-simple/codebase/cmp/finance-manager/src/main/java/com/makeappssimple/abhimanyu/finance/manager/android/common/presentation/feature/home/home/view_model/HomeScreenViewModel.kt), [GetAllAccountsTotalBalanceAmountValueUseCase.kt](file:///Users/abhimanyu/Documents/projects/make-apps-simple/codebase/cmp/finance-manager/src/main/java/com/makeappssimple/abhimanyu/finance/manager/android/common/domain/use_case/account/GetAllAccountsTotalBalanceAmountValueUseCase.kt), [GetAllAccountsTotalMinimumBalanceAmountValueUseCase.kt](file:///Users/abhimanyu/Documents/projects/make-apps-simple/codebase/cmp/finance-manager/src/main/java/com/makeappssimple/abhimanyu/finance/manager/android/common/domain/use_case/account/GetAllAccountsTotalMinimumBalanceAmountValueUseCase.kt)) | Sums `balanceAmount` and `minimumAccountBalanceAmount` across all accounts from `getAllAccountsFlow()`. | **Side effect**: Archived accounts' balances will still be included in Home & Accounts total balance unless filtered.<br>**Handling**: Filter out `account.isArchived` in `GetAllAccountsTotalBalanceAmountValueUseCase` and `GetAllAccountsTotalMinimumBalanceAmountValueUseCase` (or make it configurable). |
| **Add Transaction** ([AddTransactionScreenViewModel.kt](file:///Users/abhimanyu/Documents/projects/make-apps-simple/codebase/cmp/finance-manager/src/main/java/com/makeappssimple/abhimanyu/finance/manager/android/common/presentation/feature/transactions/add_transaction/view_model/AddTransactionScreenViewModel.kt)) | Fetches `getAllAccountsUseCase()` for the account selector. | **Side effect**: Archived accounts would appear in the account picker for new transactions.<br>**Handling**: Filter out `isArchived` accounts in `AddTransactionScreenViewModel` (or via a `GetAllActiveAccountsUseCase`). |
| **Edit Transaction** ([EditTransactionScreenViewModel.kt](file:///Users/abhimanyu/Documents/projects/make-apps-simple/codebase/cmp/finance-manager/src/main/java/com/makeappssimple/abhimanyu/finance/manager/android/common/presentation/feature/transactions/edit_transaction/view_model/EditTransactionScreenViewModel.kt)) | Fetches `getAllAccountsUseCase()` for the account selector. | **Side effect**: If an existing transaction belongs to a now-archived account, filtering out all archived accounts would break displaying/editing that transaction.<br>**Handling**: Exclude archived accounts from the picker *except* the account(s) currently selected on the transaction being edited. |
| **Transactions Screen** ([TransactionsScreenViewModel.kt](file:///Users/abhimanyu/Documents/projects/make-apps-simple/codebase/cmp/finance-manager/src/main/java/com/makeappssimple/abhimanyu/finance/manager/android/common/presentation/feature/transactions/transactions/view_model/TransactionsScreenViewModel.kt)) | Uses `GetAccountsInTransactionsFlowUseCase` for filtering. | **Side effect**: Past transactions on archived accounts still exist.<br>**Handling**: Keep `GetAccountsInTransactionsFlowUseCase` returning all accounts referenced in transactions so historical filtering continues to work. |
| **Account Name Validation** ([AddAccountScreenDataValidationUseCase.kt](file:///Users/abhimanyu/Documents/projects/make-apps-simple/codebase/cmp/finance-manager/src/main/java/com/makeappssimple/abhimanyu/finance/manager/android/common/domain/use_case/account/AddAccountScreenDataValidationUseCase.kt), [EditAccountScreenDataValidationUseCase.kt](file:///Users/abhimanyu/Documents/projects/make-apps-simple/codebase/cmp/finance-manager/src/main/java/com/makeappssimple/abhimanyu/finance/manager/android/common/domain/use_case/account/EditAccountScreenDataValidationUseCase.kt)) | Checks name uniqueness against `getAllAccountsUseCase()`. | **Side effect**: Archived accounts still count toward name uniqueness.<br>**Handling**: Keep checking all accounts (including archived) to avoid duplicate names if an account is later unarchived. |
| **Recalculate Total & Backup** ([RecalculateTotalUseCase.kt](file:///Users/abhimanyu/Documents/projects/make-apps-simple/codebase/cmp/finance-manager/src/main/java/com/makeappssimple/abhimanyu/finance/manager/android/common/domain/use_case/common/RecalculateTotalUseCase.kt), [BackupDataUseCase.kt](file:///Users/abhimanyu/Documents/projects/make-apps-simple/codebase/cmp/finance-manager/src/main/java/com/makeappssimple/abhimanyu/finance/manager/android/common/domain/use_case/common/BackupDataUseCase.kt)) | Both use `getAllAccountsUseCase()`. | **Side effect**: `BackupDataUseCase` exports all accounts; `RecalculateTotalUseCase` recalculates balances.<br>**Handling**: Both should continue to include archived accounts. |

---

## 5. Verification Plan
- Unit tests in `AccountsScreenViewModelTest` for archiving/unarchiving an account and verifying menu visibility (e.g., default account cannot be archived).
- Unit tests for `GetAllAccountsTotalBalanceAmountValueUseCase` and `GetAllAccountsTotalMinimumBalanceAmountValueUseCase` to verify archived accounts are excluded from totals.
- Run `./gradlew :finance-manager:testDebugUnitTest` and lint checks after implementation.
