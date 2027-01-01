/*
 * Copyright 2025-2027 Abhimanyu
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

@file:Suppress(
    "MagicNumber",
    "LongMethod",
    "StringLiteralDuplication"
)

package com.makeappssimple.abhimanyu.finance.manager.android.common.data.database.migrations

import androidx.room3.migration.Migration
import androidx.sqlite.SQLiteConnection
import androidx.sqlite.execSQL

internal val manualDatabaseMigrations = arrayOf(
    ManualDatabaseMigration.MIGRATION_1_2,
)

private object ManualDatabaseMigration {
    /**
     * New column added
     *
     * 1. In account_table,
     *    Added last_tallied_timestamp column of INTEGER datatype.
     */
    val MIGRATION_1_2 = object : Migration(
        startVersion = 1,
        endVersion = 2,
    ) {
        override suspend fun migrate(
            connection: SQLiteConnection,
        ) {
            connection.execSQL(
                sql = """
                    ALTER TABLE account_table 
                    ADD COLUMN last_tallied_timestamp INTEGER
                """.trimIndent(),
            )
        }
    }
}
