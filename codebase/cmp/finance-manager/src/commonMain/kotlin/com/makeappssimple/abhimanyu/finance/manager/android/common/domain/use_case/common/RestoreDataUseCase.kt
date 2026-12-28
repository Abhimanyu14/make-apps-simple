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

package com.makeappssimple.abhimanyu.finance.manager.android.common.domain.use_case.common

import com.makeappssimple.abhimanyu.finance.manager.android.common.data.document.JsonDocumentStore
import com.makeappssimple.abhimanyu.core.kotlin.extensions.isNull
import com.makeappssimple.abhimanyu.core.kotlin.extensions.map
import com.makeappssimple.abhimanyu.core.log.kit.LogKit
import com.makeappssimple.abhimanyu.finance.manager.android.common.data.database.model.AccountEntity
import com.makeappssimple.abhimanyu.finance.manager.android.common.data.database.model.TransactionEntity
import com.makeappssimple.abhimanyu.finance.manager.android.common.data.database.model.asExternalModel
import com.makeappssimple.abhimanyu.finance.manager.android.common.data.database.util.sanitizeAccounts
import com.makeappssimple.abhimanyu.finance.manager.android.common.data.database.util.sanitizeTransactions
import com.makeappssimple.abhimanyu.finance.manager.android.common.data.model.BackupData
import com.makeappssimple.abhimanyu.finance.manager.android.common.data.model.DatabaseData
import com.makeappssimple.abhimanyu.finance.manager.android.common.data.model.DatastoreData
import com.makeappssimple.abhimanyu.finance.manager.android.common.data.model.asEntity
import com.makeappssimple.abhimanyu.finance.manager.android.common.domain.model.Account
import com.makeappssimple.abhimanyu.finance.manager.android.common.domain.model.Transaction
import com.makeappssimple.abhimanyu.finance.manager.android.common.domain.repository.preferences.FinanceManagerPreferencesRepository
import com.makeappssimple.abhimanyu.finance.manager.android.common.domain.repository.transaction.TransactionRepository
import kotlinx.collections.immutable.toImmutableList
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import kotlinx.serialization.json.Json
import org.koin.core.annotation.Single

@Single
internal class RestoreDataUseCase(
    private val financeManagerPreferencesRepository: FinanceManagerPreferencesRepository,
    private val jsonDocumentStore: JsonDocumentStore,
    private val logKit: LogKit,
    private val transactionRepository: TransactionRepository,
) {
    suspend operator fun invoke(
        uri: String,
    ): Boolean {
        val jsonString = jsonDocumentStore.readJsonFromFile(
            uri = uri,
        )
        if (jsonString.isNull()) {
            logKit.logError(
                message = "Restore Data: Error reading file",
            )
            return false
        }

        val backupData = Json.decodeFromString<BackupData>(
            string = jsonString,
        )
        if (backupData.databaseData.isNull()) {
            logKit.logError(
                message = "Restore Data: Error in file database data",
            )
            return false
        }
        if (backupData.datastoreData.isNull()) {
            logKit.logError(
                message = "Restore Data: Error in file datastore data",
            )
            return false
        }

        return restoreDatabaseData(
            databaseData = backupData.databaseData,
        ) && restoreDatastoreData(
            datastoreData = backupData.datastoreData,
        )
    }

    private suspend fun restoreDatabaseData(
        databaseData: DatabaseData,
    ): Boolean {
        val accounts = sanitizeAccounts(
            accounts = databaseData.accounts.map(
                transform = Account::asEntity,
            ),
        ).map(
            transform = AccountEntity::asExternalModel,
        )
        val transactions = sanitizeTransactions(
            transactions = databaseData.transactions.map(
                transform = Transaction::asEntity,
            ),
        ).map(
            transform = TransactionEntity::asExternalModel,
        )
        transactionRepository.restoreData(
            categories = databaseData.categories.toImmutableList(),
            accounts = accounts,
            transactions = transactions,
            transactionForValues = databaseData.transactionForValues.toImmutableList(),
        )
        // TODO(Abhi): Add return value for database methods and propagate them to the usages.
        return true
    }

    private suspend fun restoreDatastoreData(
        datastoreData: DatastoreData,
    ): Boolean {
        return coroutineScope {
            with(
                receiver = financeManagerPreferencesRepository,
            ) {
                awaitAll(
                    async {
                        updateCategoryDataVersionNumber(
                            categoryDataVersionNumber = datastoreData.initialDataVersionNumber.category,
                        )
                    },
                    async {
                        updateDefaultExpenseCategoryId(
                            defaultExpenseCategoryId = datastoreData.defaultDataId.expenseCategory,
                        )
                    },
                    async {
                        updateDefaultIncomeCategoryId(
                            defaultIncomeCategoryId = datastoreData.defaultDataId.incomeCategory,
                        )
                    },
                    async {
                        updateDefaultInvestmentCategoryId(
                            defaultInvestmentCategoryId = datastoreData.defaultDataId.investmentCategory,
                        )
                    },
                    async {
                        updateDefaultAccountId(
                            accountId = datastoreData.defaultDataId.account,
                        )
                    },
                    async {
                        updateIsReminderEnabled(
                            isReminderEnabled = datastoreData.reminder.isEnabled,
                        )
                    },
                    async {
                        updateTransactionsDataVersionNumber(
                            transactionsDataVersionNumber = datastoreData.initialDataVersionNumber.transaction,
                        )
                    },
                    async {
                        updateLastDataChangeTimestamp()
                    },
                    async {
                        updateLastDataBackupTimestamp()
                    },
                )
            }.all { it }
        }
    }
}
