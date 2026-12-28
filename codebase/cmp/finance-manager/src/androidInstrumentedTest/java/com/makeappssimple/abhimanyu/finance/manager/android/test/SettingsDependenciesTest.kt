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

package com.makeappssimple.abhimanyu.finance.manager.android.test

import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.makeappssimple.abhimanyu.core.app.version.AppVersionKit
import com.makeappssimple.abhimanyu.core.build_config.BuildConfigKit
import com.makeappssimple.abhimanyu.finance.manager.android.common.di.FinanceManagerApp
import org.junit.Test
import org.junit.runner.RunWith
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.stopKoin
import org.koin.plugin.module.dsl.startKoin
import kotlin.test.assertNotNull

@RunWith(AndroidJUnit4::class)
class SettingsDependenciesTest {
    @Test
    fun appVersionDependenciesAreRegistered() {
        val application = startKoin<FinanceManagerApp> {
            androidContext(ApplicationProvider.getApplicationContext())
        }
        try {
            assertNotNull(application.koin.get<BuildConfigKit>())
            assertNotNull(application.koin.get<AppVersionKit>())
        } finally {
            stopKoin()
        }
    }
}
