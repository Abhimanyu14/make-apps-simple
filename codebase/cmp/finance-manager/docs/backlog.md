# Finance-Manager Backlog

## Features

### UI / UX

1. Update Transactions Filters Bottom Sheet to include icons as applicable.

### Accessibility

1. Improve accessibility across the app.

---

## Tech

### Refactor ViewModels

1. Extract validation logic into a domain `AddAccountValidationUseCase`.
2. Introduce a `NavigationHandler` interface (domain) and inject the concrete `NavigationKit`.
3. Split responsibilities: ViewModel only exposes UI state & handles UI events.
4. Add a shared `BaseViewModel` for logging/loading helpers.

### Improve Dependency Injection

1. Define feature‑scoped Koin modules (e.g., `accountsModule`).
2. Bind domain interfaces to implementations in a dedicated `dataModule`.
3. Provide a `ViewModelFactory` that injects only required use‑cases.

### Strengthen Testing Strategy

1. Unit‑test use‑cases with a fake `AccountRepository`.
2. Instrumented tests for `AccountRepositoryImpl` using an in‑memory Room DB.
3. ViewModel tests using `kotlinx.coroutines.test` and mocked use‑cases.
4. Keep existing Compose UI tests; add screen‑level tests that mock the ViewModel.
5. Add an end‑to‑end test covering the full add‑account flow.

### Documentation & Conventions

1. Add a `README-architecture.md` summarising layer diagram and rules.
2. Enforce a Detekt rule (`ForbiddenImport`) to prevent illegal imports.
3. Standardise naming: `*UseCase`, `*Repository`, `*RepositoryImpl`.
4. Naming: Change "TransactionsFilter" to "TransactionFilter"

### Refactoring

1. Migrate from Java DateTime to Kotlinx date-time.

### Architectural Violations & Improvements

1. **Decouple Domain from Presentation**: `AddAccountScreenDataValidationUseCase` currently depends
   on `AddAccountScreenDataValidationState` (Presentation).
    - **Fix**: Create a domain-specific result class (e.g., `AccountValidationResult`) or return
      standard Kotlin types. Map this to UI state in the ViewModel.
2. **Rename Use Cases**: `AddAccountScreenDataValidationUseCase` is named after a screen.
    - **Fix**: Rename to `ValidateAccountUseCase` to reflect business logic, not UI.
3. **Pure Domain Logic**: Ensure Use Cases only contain business rules.
    - **Fix**: Move UI-specific validation (like "is CTA enabled") to the ViewModel or a UI Mapper.
4. **Module Separation**: The current monolithic structure allows easy layer violations.
    - **Fix**: Enforce strict package boundaries.
