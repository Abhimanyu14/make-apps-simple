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

package com.makeappssimple.abhimanyu.finance.manager.android.common.presentation.feature.accounts.accounts.use_case

import com.makeappssimple.abhimanyu.core.date.time.DateTimeKit
import com.makeappssimple.abhimanyu.core.kotlin.extensions.isNotNull
import com.makeappssimple.abhimanyu.core.kotlin.extensions.isNull
import com.makeappssimple.abhimanyu.core.kotlin.extensions.orEmpty
import com.makeappssimple.abhimanyu.finance.manager.android.common.domain.model.Account
import com.makeappssimple.abhimanyu.finance.manager.android.common.domain.model.AccountType
import com.makeappssimple.abhimanyu.finance.manager.android.common.domain.model.orEmpty
import com.makeappssimple.abhimanyu.finance.manager.android.common.domain.model.sortOrder
import com.makeappssimple.abhimanyu.finance.manager.android.common.domain.use_case.transaction.CheckIfAccountIsUsedInTransactionsUseCase
import com.makeappssimple.abhimanyu.finance.manager.android.common.presentation.model.toDefaultString
import com.makeappssimple.abhimanyu.finance.manager.android.common.presentation.ui.util.isDefaultAccount
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.component.listitem.accounts.AccountsListItemContentData
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.component.listitem.accounts.AccountsListItemData
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.component.listitem.accounts.AccountsListItemHeaderData
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.extensions.iconResource
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.toImmutableList
import org.koin.core.annotation.Single

@Single
internal class GetAllAccountsListItemDataListUseCase(
    private val checkIfAccountIsUsedInTransactionsUseCase: CheckIfAccountIsUsedInTransactionsUseCase,
    private val dateTimeKit: DateTimeKit,
) {
    suspend operator fun invoke(
        allAccounts: ImmutableList<Account>,
        defaultAccountId: Int?,
    ): ImmutableList<AccountsListItemData> {
        val updatedAccountsListItemDataList =
            mutableListOf<AccountsListItemData>()
        val (archivedAccounts, activeAccounts) = allAccounts.partition {
            it.isArchived
        }
        val allAccountTypes = AccountType.entries.sortedBy {
            it.sortOrder
        }
        val allAccountsGroupedByType = activeAccounts.groupBy {
            it.type
        }
        allAccountTypes.forEach { accountType ->
            if (allAccountsGroupedByType[accountType].isNotNull()) {
                updatedAccountsListItemDataList.add(
                    AccountsListItemHeaderData(
                        isHeading = true,
                        balance = "",
                        name = accountType.title,
                    )
                )
                updatedAccountsListItemDataList.addAll(
                    allAccountsGroupedByType[accountType]
                        ?.sortedByDescending { account ->
                            account.balanceAmount.value
                        }
                        ?.map { account ->
                            val isDeleteEnabled =
                                !checkIfAccountIsUsedInTransactionsUseCase(
                                    accountId = account.id,
                                )
                            val isDefault = if (defaultAccountId.isNull()) {
                                isDefaultAccount(
                                    account = account.name,
                                )
                            } else {
                                defaultAccountId == account.id
                            }
                            AccountsListItemContentData(
                                isArchiveEnabled = !isDefault && !account.isArchived && account.balanceAmount.value == 0L,
                                isArchived = account.isArchived,
                                isDefault = isDefault,
                                isDeleteEnabled = !isDefaultAccount(
                                    account = account.name,
                                ) && isDeleteEnabled,
                                isLowBalance = account.balanceAmount < account.minimumAccountBalanceAmount.orEmpty(),
                                isMarkTalliedEnabled = !account.isArchived,
                                isMoreOptionsIconButtonVisible = true,
                                iconResource = account.type.iconResource,
                                accountId = account.id,
                                balance = account.balanceAmount.toDefaultString(),
                                name = account.name,
                                lastTalliedTimestamp = account.lastTalliedTimestamp?.let {
                                    dateTimeKit.getReadableDateAndTime(
                                        timestamp = it,
                                    )
                                },
                            )
                        }
                        .orEmpty()
                )
            }
        }
        if (archivedAccounts.isNotEmpty()) {
            updatedAccountsListItemDataList.add(
                AccountsListItemHeaderData(
                    isHeading = true,
                    balance = "",
                    name = "Archived",
                )
            )
            updatedAccountsListItemDataList.addAll(
                archivedAccounts
                    .sortedBy { account ->
                        account.name
                    }
                    .map { account ->
                        val isDeleteEnabled =
                            !checkIfAccountIsUsedInTransactionsUseCase(
                                accountId = account.id,
                            )
                        AccountsListItemContentData(
                            isArchiveEnabled = false,
                            isArchived = true,
                            isDefault = false,
                            isDeleteEnabled = !isDefaultAccount(
                                account = account.name,
                            ) && isDeleteEnabled,
                            isLowBalance = false,
                            isMoreOptionsIconButtonVisible = true,
                            iconResource = account.type.iconResource,
                            accountId = account.id,
                            balance = account.balanceAmount.toDefaultString(),
                            name = account.name,
                            lastTalliedTimestamp = account.lastTalliedTimestamp?.let {
                                dateTimeKit.getReadableDateAndTime(
                                    timestamp = it,
                                )
                            },
                        )
                    }
            )
        }
        return updatedAccountsListItemDataList.toImmutableList()
    }
}
