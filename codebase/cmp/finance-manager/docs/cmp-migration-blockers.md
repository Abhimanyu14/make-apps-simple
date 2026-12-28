# Finance Manager CMP Migration Blockers

Assessment of major blockers to convert `:finance-manager` from an Android-only library module (`plugin.android.library` + `plugin.kotlin.android`) to a Kotlin Multiplatform / Compose Multiplatform module (`commonMain` + platform source sets).

## 1. Android-Only Dependencies

- **Firebase Remote Config (`libs.firebase.config`, `libs.firebase.bom`)**: The official Firebase Android SDK is Android-only. It must be abstracted behind a common interface (with `androidMain` implementation and no-op/platform implementations for other targets) or replaced with a KMP-compatible SDK.
- **WorkManager (`libs.androidx.work.runtime`)**: Background scheduling/notifications rely on Android `WorkManager` (`androidx.work.*`). Needs a common scheduling/notification interface with `androidMain` implementation.
- **Emoji Picker (`libs.compose.emoji.picker`)**: Verify whether the current artifact supports all target KMP platforms or needs a KMP-compatible alternative / `expect`-`actual` wrapper.

## 2. Direct Android Framework Usages in Shared Code

Several presentation, data, and platform files in `finance-manager/src/main/` import Android-only APIs directly:

- **`android.content.Context`** (13 occurrences) — used for resources, database/datastore initialization, notifications, and intents.
- **`android.net.Uri` & `android.content.Intent`** (8 occurrences each) — used for backup/restore file picking, sharing, and deep links.
- **`androidx.activity.compose`** (7 occurrences, e.g., `rememberLauncherForActivityResult`) — needs KMP file-picker/launcher abstractions (e.g., FileKit or `expect`/`actual`).
- **`android.database.sqlite`** (9 occurrences) — direct Android SQLite references need to be replaced with `androidx.sqlite` KMP abstractions.

## 3. String Resources & Formatting

- **`finance_manager_strings.xml` & `R.string.*` / `@StringRes`**: `FinanceManagerStrings.fromResourceId` and direct `R.string.*` references (e.g., `NotificationKitImpl`, `SettingsScreenUI`, `TransactionsFilterBottomSheetUI`) depend on Android `R` class generation.
- **`String.format` in `FinanceManagerStrings.get(...)`**: `String.format` is JVM-only and not available in `commonMain`.
- **Resolution**: Migrate strings to `commonMain/composeResources/values/strings.xml` and use `CosmosStringResource.Id(Res.string.*)` (supported by `cosmos-design-system`).

## 4. KMP Setup Required for Room & DataStore

- **Room (`libs.bundles.room`, `androidx.room3.compiler`)**: Room supports KMP, but requires migrating database builder creation to `expect`/`actual` per target and configuring `BundledSQLiteDriver` for non-Android targets.
- **DataStore (`libs.androidx.datastore.preferences`)**: DataStore supports KMP, but `DataStore` creation and file path resolution must be moved to platform-specific `actual` implementations.

## 5. Module & Gradle Configuration

- `:finance-manager/build.gradle.kts` currently applies `plugin.android.library` and `plugin.kotlin.android` with `android { ... }` at the top level. It must be converted to `kotlin("multiplatform")` + `com.android.kotlin.multiplatform.library` (or equivalent KMP plugin setup used by `:cosmos-design-system`) with `commonMain` and `androidMain` source sets.
