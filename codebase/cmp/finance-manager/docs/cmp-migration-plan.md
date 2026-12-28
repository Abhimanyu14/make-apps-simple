# Finance Manager: Android-to-CMP Migration Plan

This plan outlines the step-by-step conversion of `:finance-manager` from an Android-only library (`plugin.android.library` + `plugin.kotlin.android`) to a Kotlin Multiplatform / Compose Multiplatform module (`commonMain` + `androidMain`), keeping the Android app functional at every step and using no-op/placeholder implementations for non-Android targets where needed.

---

## Phase 1: Convert `:finance-manager` to a KMP Module

1. **Update `finance-manager/build.gradle.kts`**
   - Replace `alias(libs.plugins.plugin.android.library)` and `alias(libs.plugins.plugin.kotlin.android)` with the KMP + Android KMP library plugins used in `:cosmos-design-system` (e.g., `kotlin("multiplatform")` and `com.android.kotlin.multiplatform.library` / `libs.plugins.plugin.jetbrains.compose`).
   - Move `android { ... }` configuration into `kotlin { androidLibrary { ... } }`.
   - Define `commonMain` and `androidMain` source sets (and any additional target source sets with no-op stubs if required by `:app-finance-manager` or other consumers).
   - Add `libs.compose.components.resources` to `commonMain.dependencies`.
   - Move Android-only dependencies (`libs.firebase.config`, `libs.firebase.bom`, `libs.androidx.work.runtime`, `libs.androidx.core.ktx`, etc.) into `androidMain.dependencies`.

2. **Restructure Source Directories**
   - Move `finance-manager/src/main/java/...` → `finance-manager/src/androidMain/kotlin/...` initially so the Android build stays green immediately.
   - Move `finance-manager/src/test/...` → `finance-manager/src/androidUnitTest/kotlin/...` (or `commonTest` for pure Kotlin tests).
   - Move `finance-manager/src/androidTest/...` → `finance-manager/src/androidInstrumentedTest/kotlin/...`.
   - **Verification**: Run `./gradlew :app-finance-manager:assembleDebug` and unit tests to confirm zero regressions.

---

## Phase 2: Migrate String Resources to Compose Multiplatform

1. **Move XML Strings to `commonMain`**
   - Move `finance-manager/src/main/res/values/finance_manager_strings.xml` entries into `finance-manager/src/commonMain/composeResources/values/strings.xml`.
   - Keep only Android-manifest/notification strings in `androidMain/res/values/` if needed by non-suspend Android components.

2. **Replace `FinanceManagerStrings` and `R.string.*`**
   - Replace `CosmosStringResource.Text(value = FinanceManagerStrings.get(...))` and `CosmosStringResource.Text(value = FinanceManagerStrings.fromResourceId(...))` with `CosmosStringResource.Id(resource = Res.string.*, args = ...)`.
   - Replace direct `R.string.*` usages in UI/presentation with `Res.string.*`.
   - Remove `FinanceManagerStrings.kt` once all references are migrated (eliminating `@StringRes` and JVM-only `String.format`).

---

## Phase 3: Abstract Platform-Specific APIs (`androidMain` + No-Op Stubs)

Create interfaces or `expect`/`actual` declarations in `commonMain`, keep the real implementations in `androidMain`, and provide no-op/placeholder implementations for other targets if needed:

1. **File Picker / Backup & Restore (`Uri`, `Intent`, `rememberLauncherForActivityResult`)**
   - Abstract document creation/opening (used in backup/restore) behind a common launcher/platform kit interface.
2. **Notifications & Background Work (`WorkManager`, `Context`)**
   - Keep `NotificationKitImpl` and `WorkManager` workers in `androidMain` behind common interfaces.
3. **Firebase Remote Config (`libs.firebase.config`)**
   - Keep Firebase Remote Config implementation in `androidMain` behind a common `RemoteConfig` / feature-flag interface.
4. **Room & DataStore Builders**
   - Move `RoomDatabase.Builder` and `DataStore` path/factory creation behind `expect`/`actual` (or Koin platform modules) in `androidMain`.
   - Replace `android.database.sqlite` references with `androidx.sqlite` KMP abstractions where shared.

---

## Phase 4: Move Shared Code to `commonMain`

1. **Domain & Data Layers**
   - Move pure Kotlin domain models, use cases, repositories, and Room DAOs/entities (using `androidx.room3.*`) from `androidMain` to `commonMain`.
2. **Presentation & UI Layers**
   - Move ViewModels (`androidx.lifecycle.ViewModel`), navigation (`navigation-compose`), and Compose UI screens/components (using `cosmos-design-system` and `CosmosStringResource.Id`) from `androidMain` to `commonMain`.
3. **Koin DI**
   - Split Koin modules into `commonMain` (shared ViewModels, use cases, repositories) and `androidMain` (platform-specific kits, Room/DataStore builders, Firebase, WorkManager).

---

## Phase 5: Final Verification

- Run `./gradlew :finance-manager:check` and `./gradlew :app-finance-manager:assembleDebug`.
- Run existing unit tests and instrumented tests on Android.
- Verify detekt/lint checks pass (`./gradlew detekt` / `./gradlew lint`).
