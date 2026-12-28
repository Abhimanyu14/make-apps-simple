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

package com.makeappssimple.abhimanyu.finance.manager.android.common.di

import android.content.Context
import com.makeappssimple.abhimanyu.core.coroutines.CoroutineDispatcherProvider
import com.makeappssimple.abhimanyu.finance.manager.android.common.data.database.local.database.AndroidFinanceManagerDatabaseFactory
import com.makeappssimple.abhimanyu.finance.manager.android.common.data.database.local.database.FinanceManagerRoomDatabase
import com.makeappssimple.abhimanyu.finance.manager.android.common.data.database.local.database.InitialDatabasePopulator
import org.koin.core.annotation.Configuration
import org.koin.core.annotation.Module
import org.koin.core.annotation.Provided
import org.koin.core.annotation.Single

@Module
@Configuration
internal class RoomModule {
    @Single
    internal fun providesMyRoomDatabase(
        @Provided
        context: Context,
        initialDatabasePopulator: InitialDatabasePopulator,
        coroutineDispatcherProvider: CoroutineDispatcherProvider,
    ): FinanceManagerRoomDatabase {
        return AndroidFinanceManagerDatabaseFactory.getDatabase(
            context = context,
            coroutineDispatcherProvider = coroutineDispatcherProvider,
            initialDatabasePopulator = initialDatabasePopulator,
        )
    }
}
