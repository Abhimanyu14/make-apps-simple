/*
 * Copyright 2025-2026 Abhimanyu
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *    https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

@file:Suppress("UnstableApiUsage")

import io.gitlab.arturbosch.detekt.Detekt
import io.gitlab.arturbosch.detekt.DetektCreateBaselineTask
import io.gitlab.arturbosch.detekt.extensions.DetektExtension
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.plugin.android.lint)
    alias(libs.plugins.plugin.about.libraries)
    alias(libs.plugins.plugin.compose)
    alias(libs.plugins.plugin.koin.compiler)
    alias(libs.plugins.plugin.kotlin.compose)
    alias(libs.plugins.plugin.kotlin.multiplatform)
    alias(libs.plugins.plugin.kotlin.multiplatform.library)
    alias(libs.plugins.plugin.kotlin.serialization)
    alias(libs.plugins.plugin.ksp)
    alias(libs.plugins.plugin.room3)
}

koinCompiler {
    compileSafety = true
    strictSafety = false
    userLogs = true
}

compose.resources {
    publicResClass = false
    packageOfResClass =
        "com.makeappssimple.abhimanyu.library.finance.manager.resources"
}

kotlin {
    explicitApi()

    android {
        namespace =
            "com.makeappssimple.abhimanyu.library.finance.manager.android"
        compileSdk {
            version = release(libs.versions.android.compile.sdk.get().toInt()) {
                minorApiLevel = 1
            }
        }
        minSdk = libs.versions.android.min.sdk.get().toInt()

        androidResources {
            enable = true
        }

        compilerOptions {
            jvmTarget.set(JvmTarget.JVM_17)
        }

        lint {
            abortOnError = true
            checkAllWarnings = true
            warningsAsErrors = true
            baseline = file("lint-baseline.xml")
            lintConfig = file("lint.xml")
            disable += "AndroidGradlePluginVersion"
        }

        withHostTestBuilder {}
        withDeviceTestBuilder {
            sourceSetTreeName = "test"
        }.configure {
            instrumentationRunner =
                "com.makeappssimple.abhimanyu.finance.manager.android.test.InstrumentationTestRunner"
        }
    }

    sourceSets {
        commonMain {
            dependencies {
                implementation(project(":core:app-version"))
                implementation(project(":core:coroutines"))
                implementation(project(":core:date-time"))
                implementation(project(":core:kotlin"))
                implementation(project(":core:log-kit"))
                implementation(project(":cosmos-design-system"))

                implementation(libs.compose.components.resources)
                implementation(libs.compose.foundation)
                implementation(libs.compose.material3)
                implementation(libs.compose.runtime)
                implementation(libs.compose.ui)
                implementation(libs.compose.ui.backhandler)
                implementation(libs.coil.compose)
                implementation(libs.coil.svg)
                implementation(libs.bundles.koin.common)
                implementation(libs.bundles.lifecycle)
                implementation(libs.navigation.compose)
                implementation(libs.androidx.room3.runtime)
                implementation(libs.androidx.sqlite)
                implementation(libs.androidx.datastore.preferences)
                implementation(project.dependencies.platform(libs.koin.bom))
                implementation(libs.kotlinx.collections.immutable)
                implementation(libs.kotlinx.coroutines.core)
                implementation(libs.kotlinx.datetime)
                implementation(libs.kotlinx.serialization.core)
                implementation(libs.kotlinx.serialization.json)
            }
        }

        androidMain {
            dependencies {
                implementation(project(":core:build-config"))
                implementation(project(":core:json"))
                implementation(project(":core:uri"))
                implementation(libs.compose.ui.tooling.preview)
                implementation(libs.androidx.core.ktx)
                implementation(libs.androidx.work.runtime)
                implementation(libs.coil.network.okhttp)
                implementation(libs.androidx.activity.compose)
                implementation(libs.koin.android)
                implementation(libs.koin.androidx.workmanager)
                implementation(libs.androidx.sqlite.bundled)
                implementation(libs.compose.emoji.picker)
                implementation(libs.about.libraries.compose)
                implementation(libs.about.libraries.compose.core)
                implementation(libs.firebase.config)
                implementation(project.dependencies.platform(libs.firebase.bom))
                implementation(project.dependencies.platform(libs.koin.bom))
            }
        }

        getByName("androidHostTest") {
            kotlin.srcDir("src/androidUnitTest/java")
            dependencies {
                implementation(project(":cosmos-design-system"))
                implementation(kotlin("test-junit"))
                implementation(libs.test.coroutines)
                implementation(libs.test.kotest.assertions.core)
                implementation(libs.test.turbine)
            }
        }

        getByName("androidDeviceTest") {
            kotlin.srcDir("src/androidInstrumentedTest/java")
            dependencies {
                implementation(kotlin("test-junit"))
                implementation(project(":core:app-version"))
                implementation(project(":core:build-config"))
                implementation(libs.koin.android)
                implementation(libs.koin.core)
                implementation(libs.androidx.sqlite.bundled)
                implementation(libs.test.androidx.core)
                implementation(libs.test.androidx.ext.junit)
                implementation(libs.test.androidx.runner)
                implementation(libs.test.coroutines)
                implementation(libs.test.kotest.assertions.core)
                implementation(libs.test.compose.ui.junit4)
            }
        }
    }
}

dependencies {
    add(
        "kspAndroid",
        libs.androidx.room3.compiler
    )
    add(
        "detektPlugins",
        libs.detekt.compose.rules
    )
}

configurations.all {
    exclude(
        group = "com.intellij",
        module = "annotations"
    )
}

room3 {
    schemaDirectory(
        path = "$projectDir/schemas",
    )
}

tasks.named<Detekt>("detekt") {
    setSource(
        files(
            "src/commonMain/kotlin",
            "src/androidMain/kotlin"
        )
    )
    basePath = rootDir.absolutePath
}

extensions.configure<DetektExtension> {
    baseline = file("detekt-baseline.xml")
}

tasks.named<DetektCreateBaselineTask>("detektBaseline") {
    setSource(
        files(
            "src/commonMain/kotlin",
            "src/androidMain/kotlin"
        )
    )
    basePath = rootDir.absolutePath
}
