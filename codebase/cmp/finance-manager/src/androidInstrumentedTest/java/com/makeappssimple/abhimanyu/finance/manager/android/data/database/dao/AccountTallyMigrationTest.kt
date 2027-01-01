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

package com.makeappssimple.abhimanyu.finance.manager.android.data.database.dao

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import androidx.room3.Room
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.makeappssimple.abhimanyu.finance.manager.android.common.data.database.local.database.FinanceManagerRoomDatabase
import com.makeappssimple.abhimanyu.finance.manager.android.common.data.database.migrations.manualDatabaseMigrations
import kotlinx.coroutines.test.runTest
import org.junit.Test
import org.junit.runner.RunWith
import kotlin.test.assertEquals
import kotlin.test.assertNull

@RunWith(AndroidJUnit4::class)
internal class AccountTallyMigrationTest {
    @Test
    fun versionOneAccountsAndTransactionsSurviveMigration() = runTest {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val name = "account-tally-migration-test.db"
        context.deleteDatabase(
            name,
        )
        val file = context.getDatabasePath(
            name,
        )
        file.parentFile?.mkdirs()
        try {
            SQLiteDatabase.openOrCreateDatabase(
                file,
                null,
            ).use {
                with(
                    receiver = it,
                ) {
                    execSQL(
                        """CREATE TABLE IF NOT EXISTS `account_table` (`balance_amount` TEXT NOT NULL, `is_archived` INTEGER NOT NULL DEFAULT 0, `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `type` TEXT NOT NULL, `minimum_account_balance_amount` TEXT, `name` TEXT NOT NULL)""",
                    )
                    execSQL(
                        """CREATE TABLE IF NOT EXISTS `category_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `parent_category` INTEGER, `sub_categories` TEXT, `description` TEXT NOT NULL, `emoji` TEXT NOT NULL, `title` TEXT NOT NULL, `transaction_type` TEXT NOT NULL)""",
                    )
                    execSQL(
                        """CREATE TABLE IF NOT EXISTS `transaction_table` (`amount` TEXT NOT NULL, `category_id` INTEGER, `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `original_transaction_id` INTEGER, `account_from_id` INTEGER, `account_to_id` INTEGER, `transaction_for_id` INTEGER NOT NULL, `refund_transaction_ids` TEXT, `creation_timestamp` INTEGER NOT NULL, `transaction_timestamp` INTEGER NOT NULL, `description` TEXT NOT NULL, `title` TEXT NOT NULL, `transaction_type` TEXT NOT NULL)""",
                    )
                    execSQL(
                        """CREATE TABLE IF NOT EXISTS `transaction_for_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `title` TEXT NOT NULL)""",
                    )
                    execSQL(
                        """CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)""",
                    )
                    execSQL(
                        """INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '486497b816dba6d76658a5a396a8ced7')""",
                    )
                    execSQL(
                        """INSERT INTO account_table (id, balance_amount, type, name) VALUES (1, '{"currency":"INR","value":100}', 'Cash', 'Wallet')""",
                    )
                    execSQL(
                        """INSERT INTO transaction_for_table (id, title) VALUES (1, 'Personal')""",
                    )
                    execSQL(
                        """INSERT INTO transaction_table (id, amount, account_from_id, transaction_for_id, creation_timestamp, transaction_timestamp, description, title, transaction_type) VALUES (1, '{"currency":"INR","value":100}', 1, 1, 10, 10, '', 'Purchase', 'Expense')""",
                    )
                    version = 1
                }
            }
            val database = Room.databaseBuilder<FinanceManagerRoomDatabase>(
                context = context,
                name = name,
            ).addMigrations(
                migrations = manualDatabaseMigrations,
            )
                .setDriver(
                    driver = BundledSQLiteDriver(),
                )
                .build()
            try {
                val account = database.accountDao().getAccountById(
                    id = 1,
                )
                assertEquals(
                    expected = "Wallet",
                    actual = account?.name,
                )
                assertNull(
                    actual = account?.lastTalliedTimestamp,
                )
                assertEquals(
                    expected = 1,
                    actual = database.transactionDao().getAllTransactions().single().id,
                )
            } finally {
                database.close()
            }
        } finally {
            context.deleteDatabase(
                name,
            )
        }
    }
}
