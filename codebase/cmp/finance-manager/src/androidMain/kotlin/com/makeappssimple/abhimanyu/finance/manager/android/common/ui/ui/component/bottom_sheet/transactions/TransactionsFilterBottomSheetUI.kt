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

package com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.component.bottom_sheet.transactions

import com.makeappssimple.abhimanyu.library.finance.manager.resources.finance_manager_bottom_sheet_transactions_filter_from_date
import com.makeappssimple.abhimanyu.library.finance.manager.resources.finance_manager_bottom_sheet_transactions_filter_to_date

import com.makeappssimple.abhimanyu.library.finance.manager.resources.Res
import org.jetbrains.compose.resources.stringResource
import com.makeappssimple.abhimanyu.library.finance.manager.resources.finance_manager_bottom_sheet_transactions_filter_accounts
import com.makeappssimple.abhimanyu.library.finance.manager.resources.finance_manager_bottom_sheet_transactions_filter_apply
import com.makeappssimple.abhimanyu.library.finance.manager.resources.finance_manager_bottom_sheet_transactions_filter_clear
import com.makeappssimple.abhimanyu.library.finance.manager.resources.finance_manager_bottom_sheet_transactions_filter_collapse_group
import com.makeappssimple.abhimanyu.library.finance.manager.resources.finance_manager_bottom_sheet_transactions_filter_expand_group
import com.makeappssimple.abhimanyu.library.finance.manager.resources.finance_manager_bottom_sheet_transactions_filter_expense_categories
import com.makeappssimple.abhimanyu.library.finance.manager.resources.finance_manager_bottom_sheet_transactions_filter_income_categories
import com.makeappssimple.abhimanyu.library.finance.manager.resources.finance_manager_bottom_sheet_transactions_filter_investment_categories
import com.makeappssimple.abhimanyu.library.finance.manager.resources.finance_manager_bottom_sheet_transactions_filter_reset
import com.makeappssimple.abhimanyu.library.finance.manager.resources.finance_manager_bottom_sheet_transactions_filter_transaction_date
import com.makeappssimple.abhimanyu.library.finance.manager.resources.finance_manager_bottom_sheet_transactions_filter_transaction_for_values
import com.makeappssimple.abhimanyu.library.finance.manager.resources.finance_manager_bottom_sheet_transactions_filter_transaction_types
import org.jetbrains.compose.resources.StringResource
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.makeappssimple.abhimanyu.core.date.time.models.MyLocalDate
import com.makeappssimple.abhimanyu.core.kotlin.extensions.addIfDoesNotContainItemElseRemove
import com.makeappssimple.abhimanyu.core.kotlin.extensions.isNotNull
import com.makeappssimple.abhimanyu.core.kotlin.extensions.map
import com.makeappssimple.abhimanyu.cosmos.design.system.components.button.CosmosIconButton
import com.makeappssimple.abhimanyu.cosmos.design.system.components.button.CosmosTextButton
import com.makeappssimple.abhimanyu.cosmos.design.system.components.chip.ChipUIData
import com.makeappssimple.abhimanyu.cosmos.design.system.components.date_picker.CosmosDatePicker
import com.makeappssimple.abhimanyu.cosmos.design.system.components.date_picker.CosmosDatePickerData
import com.makeappssimple.abhimanyu.cosmos.design.system.components.date_picker.CosmosDatePickerEvent
import com.makeappssimple.abhimanyu.cosmos.design.system.components.icon.CosmosIcon
import com.makeappssimple.abhimanyu.cosmos.design.system.components.spacer.CosmosNavigationBarsAndImeSpacer
import com.makeappssimple.abhimanyu.cosmos.design.system.components.spacer.cosmosStatusBarSpacer
import com.makeappssimple.abhimanyu.cosmos.design.system.components.text.CosmosText
import com.makeappssimple.abhimanyu.cosmos.design.system.components.text_field.CosmosReadOnlyTextFieldData
import com.makeappssimple.abhimanyu.cosmos.design.system.components.text_field.CosmosReadOnlyTextFieldEvent
import com.makeappssimple.abhimanyu.cosmos.design.system.components.text_field.MyReadOnlyTextField
import com.makeappssimple.abhimanyu.cosmos.design.system.icons.CosmosIcons
import com.makeappssimple.abhimanyu.cosmos.design.system.resource.CosmosStringResource
import com.makeappssimple.abhimanyu.cosmos.design.system.theme.CosmosAppTheme
import com.makeappssimple.abhimanyu.finance.manager.android.common.domain.model.Account
import com.makeappssimple.abhimanyu.finance.manager.android.common.domain.model.Category
import com.makeappssimple.abhimanyu.finance.manager.android.common.domain.model.TransactionFilter
import com.makeappssimple.abhimanyu.finance.manager.android.common.domain.model.TransactionFor
import com.makeappssimple.abhimanyu.finance.manager.android.common.domain.model.TransactionType
import com.makeappssimple.abhimanyu.finance.manager.android.common.presentation.ui.util.minimumBottomSheetHeight
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.component.selection_group.MySelectionGroup
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.component.selection_group.MySelectionGroupData
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.component.selection_group.MySelectionGroupEvent
import com.makeappssimple.abhimanyu.library.finance.manager.android.R
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.toImmutableList

@Composable
internal fun TransactionsFiltersBottomSheetUI(
    modifier: Modifier = Modifier,
    expenseCategories: ImmutableList<Category>,
    incomeCategories: ImmutableList<Category>,
    investmentCategories: ImmutableList<Category>,
    accounts: ImmutableList<Account>,
    transactionForValues: ImmutableList<TransactionFor>,
    transactionTypes: ImmutableList<TransactionType>,
    defaultMinDate: MyLocalDate,
    defaultMaxDate: MyLocalDate,
    selectedTransactionFilter: TransactionFilter,
    onPositiveButtonClick: (updatedTransactionFilter: TransactionFilter) -> Unit,
    onNegativeButtonClick: () -> Unit,
) {
    val expandedItemsIndices = remember {
        mutableStateListOf(
            selectedTransactionFilter.selectedExpenseCategoryIds.isNotEmpty(),
            selectedTransactionFilter.selectedIncomeCategoryIds.isNotEmpty(),
            selectedTransactionFilter.selectedInvestmentCategoryIds.isNotEmpty(),
            selectedTransactionFilter.selectedAccountIds.isNotEmpty(),
            selectedTransactionFilter.selectedTransactionForIds.isNotEmpty(),
            selectedTransactionFilter.selectedTransactionTypes.isNotEmpty(),
            selectedTransactionFilter.toTimestamp.isNotNull(),
        )
    }

    val selectedExpenseCategoryIndices = remember {
        mutableStateListOf(
            elements = selectedTransactionFilter.selectedExpenseCategoryIds.map { selectedExpenseCategoryId ->
                expenseCategories.indexOfFirst { expenseCategory ->
                    expenseCategory.id == selectedExpenseCategoryId
                }
            }.toTypedArray(),
        )
    }
    val selectedIncomeCategoryIndices = remember {
        mutableStateListOf(
            elements = selectedTransactionFilter.selectedIncomeCategoryIds.map { selectedIncomeCategoryId ->
                incomeCategories.indexOfFirst { incomeCategory ->
                    incomeCategory.id == selectedIncomeCategoryId
                }
            }.toTypedArray(),
        )
    }
    val selectedInvestmentCategoryIndices = remember {
        mutableStateListOf(
            elements = selectedTransactionFilter.selectedInvestmentCategoryIds.map { selectedInvestmentCategoryId ->
                investmentCategories.indexOfFirst { investmentCategory ->
                    investmentCategory.id == selectedInvestmentCategoryId
                }
            }.toTypedArray(),
        )
    }
    val selectedAccountIndicesValue = remember {
        mutableStateListOf(
            elements = selectedTransactionFilter.selectedAccountIds.map { selectedAccountsId ->
                accounts.indexOfFirst { account ->
                    account.id == selectedAccountsId
                }
            }.toTypedArray(),
        )
    }
    val selectedTransactionForValuesIndicesValue = remember {
        mutableStateListOf(
            elements = selectedTransactionFilter.selectedTransactionForIds.map { selectedTransactionForValuesId ->
                transactionForValues.indexOfFirst { transactionFor ->
                    transactionFor.id == selectedTransactionForValuesId
                }
            }.toTypedArray(),
        )
    }
    val selectedTransactionTypeIndicesValue = remember {
        mutableStateListOf(
            elements = selectedTransactionFilter.selectedTransactionTypes.map { selectedTransactionType ->
                transactionTypes.indexOfFirst { transactionType ->
                    transactionType == selectedTransactionType
                }
            }.toTypedArray(),
        )
    }
    var fromDate by remember {
        mutableStateOf(
            value = selectedTransactionFilter.fromTimestamp?.let { fromTimestamp ->
                MyLocalDate(
                    timestamp = fromTimestamp,
                )
            } ?: defaultMinDate,
        )
    }
    var toDate by remember {
        mutableStateOf(
            value = selectedTransactionFilter.toTimestamp?.let { toTimestamp ->
                MyLocalDate(
                    timestamp = toTimestamp,
                )
            } ?: defaultMaxDate,
        )
    }
    val filters = remember {
        buildList {
            if (expenseCategories.isNotEmpty() && expenseCategories.size > 1) {
                add(
                    TransactionsFiltersBottomSheetData(
                        data = TransactionFilterBottomSheetFilterGroupData(
                            headingTextStringResourceId = Res.string.finance_manager_bottom_sheet_transactions_filter_expense_categories,
                            items = expenseCategories.map { category ->
                                ChipUIData(
                                    stringResource = CosmosStringResource.Text(
                                        value = category.title,
                                    ),
                                )
                            },
                            selectedItemsIndices = selectedExpenseCategoryIndices,
                        ),
                        handleEvent = { event ->
                            when (event) {
                                is TransactionFilterBottomSheetFilterGroupEvent.OnClearButtonClick -> {
                                    selectedExpenseCategoryIndices.clear()
                                }
                            }
                        },
                    )
                )
            }
            if (incomeCategories.isNotEmpty() && incomeCategories.size > 1) {
                add(
                    TransactionsFiltersBottomSheetData(
                        data = TransactionFilterBottomSheetFilterGroupData(
                            headingTextStringResourceId = Res.string.finance_manager_bottom_sheet_transactions_filter_income_categories,
                            items = incomeCategories.map { category ->
                                ChipUIData(
                                    stringResource = CosmosStringResource.Text(
                                        value = category.title,
                                    ),
                                )
                            },
                            selectedItemsIndices = selectedIncomeCategoryIndices,
                        ),
                        handleEvent = { event ->
                            when (event) {
                                is TransactionFilterBottomSheetFilterGroupEvent.OnClearButtonClick -> {
                                    selectedIncomeCategoryIndices.clear()
                                }
                            }
                        },
                    )
                )
            }
            if (investmentCategories.isNotEmpty() && investmentCategories.size > 1) {
                add(
                    TransactionsFiltersBottomSheetData(
                        data = TransactionFilterBottomSheetFilterGroupData(
                            headingTextStringResourceId = Res.string.finance_manager_bottom_sheet_transactions_filter_investment_categories,
                            items = investmentCategories.map { category ->
                                ChipUIData(
                                    stringResource = CosmosStringResource.Text(
                                        value = category.title,
                                    ),
                                )
                            },
                            selectedItemsIndices = selectedInvestmentCategoryIndices,
                        ),
                        handleEvent = { event ->
                            when (event) {
                                is TransactionFilterBottomSheetFilterGroupEvent.OnClearButtonClick -> {
                                    selectedInvestmentCategoryIndices.clear()
                                }
                            }
                        },
                    )
                )
            }
            if (accounts.isNotEmpty() && accounts.size > 1) {
                add(
                    TransactionsFiltersBottomSheetData(
                        data = TransactionFilterBottomSheetFilterGroupData(
                            headingTextStringResourceId = Res.string.finance_manager_bottom_sheet_transactions_filter_accounts,
                            items = accounts.map { account ->
                                ChipUIData(
                                    stringResource = CosmosStringResource.Text(
                                        value = account.name,
                                    ),
                                )
                            },
                            selectedItemsIndices = selectedAccountIndicesValue,
                        ),
                        handleEvent = { event ->
                            when (event) {
                                is TransactionFilterBottomSheetFilterGroupEvent.OnClearButtonClick -> {
                                    selectedAccountIndicesValue.clear()
                                }
                            }
                        },
                    )
                )
            }
            if (transactionForValues.isNotEmpty() && transactionForValues.size > 1) {
                add(
                    TransactionsFiltersBottomSheetData(
                        data = TransactionFilterBottomSheetFilterGroupData(
                            headingTextStringResourceId = Res.string.finance_manager_bottom_sheet_transactions_filter_transaction_for_values,
                            items = transactionForValues.map { transactionFor ->
                                ChipUIData(
                                    stringResource = CosmosStringResource.Text(
                                        value = transactionFor.title,
                                    ),
                                )
                            },
                            selectedItemsIndices = selectedTransactionForValuesIndicesValue,
                        ),
                        handleEvent = { event ->
                            when (event) {
                                is TransactionFilterBottomSheetFilterGroupEvent.OnClearButtonClick -> {
                                    selectedTransactionForValuesIndicesValue.clear()
                                }
                            }
                        },
                    )
                )
            }
            if (transactionTypes.isNotEmpty() && transactionTypes.size > 1) {
                add(
                    TransactionsFiltersBottomSheetData(
                        data = TransactionFilterBottomSheetFilterGroupData(
                            headingTextStringResourceId = Res.string.finance_manager_bottom_sheet_transactions_filter_transaction_types,
                            items = transactionTypes.map { transactionType ->
                                ChipUIData(
                                    stringResource = CosmosStringResource.Text(
                                        value = transactionType.title,
                                    ),
                                )
                            },
                            selectedItemsIndices = selectedTransactionTypeIndicesValue,
                        ),
                        handleEvent = { event ->
                            when (event) {
                                is TransactionFilterBottomSheetFilterGroupEvent.OnClearButtonClick -> {
                                    selectedTransactionTypeIndicesValue.clear()
                                }
                            }
                        },
                    )
                )
            }
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .cosmosStatusBarSpacer()
            .defaultMinSize(
                minHeight = minimumBottomSheetHeight,
            ),
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(
                    weight = 1F,
                ),
            contentPadding = PaddingValues(
                top = 16.dp,
            ),
        ) {
            itemsIndexed(
                items = filters,
                key = { _, listItem ->
                    listItem.data.headingTextStringResourceId.hashCode()
                },
            ) { index, listItem ->
                TransactionFilterBottomSheetFilterGroup(
                    isExpanded = expandedItemsIndices[index],
                    headingTextStringResourceId = listItem.data.headingTextStringResourceId,
                    items = listItem.data.items,
                    selectedItemsIndices = listItem.data.selectedItemsIndices.toImmutableList(),
                    onClearButtonClick = {
                        listItem.handleEvent(
                            TransactionFilterBottomSheetFilterGroupEvent.OnClearButtonClick
                        )
                    },
                    onExpandButtonClick = {
                        expandedItemsIndices[index] =
                            !expandedItemsIndices[index]
                    },
                    onItemClick = { clickedItemIndex ->
                        listItem.data.selectedItemsIndices.addIfDoesNotContainItemElseRemove(
                            item = clickedItemIndex,
                        )
                    },
                )
            }
            item {
                TransactionFilterBottomSheetDateFilter(
                    isExpanded = expandedItemsIndices[filters.lastIndex + 1],
                    headingTextStringResourceId = Res.string.finance_manager_bottom_sheet_transactions_filter_transaction_date,
                    onClearButtonClick = {
                        fromDate = defaultMinDate
                        toDate = defaultMaxDate
                    },
                    onExpandButtonClick = {
                        expandedItemsIndices[filters.lastIndex + 1] =
                            !expandedItemsIndices[filters.lastIndex + 1]
                    },
                    minDate = defaultMinDate,
                    maxDate = defaultMaxDate,
                    fromDate = fromDate,
                    toDate = toDate,
                    updateFromDate = {
                        fromDate = it
                    },
                ) {
                    toDate = it
                }
            }
        }
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            OutlinedButton(
                modifier = Modifier
                    .padding(
                        all = 16.dp,
                    )
                    .weight(
                        weight = 1F,
                    ),
                onClick = {
                    selectedExpenseCategoryIndices.clear()
                    selectedIncomeCategoryIndices.clear()
                    selectedInvestmentCategoryIndices.clear()
                    selectedAccountIndicesValue.clear()
                    selectedTransactionForValuesIndicesValue.clear()
                    selectedTransactionTypeIndicesValue.clear()
                    fromDate = defaultMinDate
                    toDate = defaultMaxDate
                    onNegativeButtonClick()
                },
            ) {
                CosmosText(
                    stringResource = CosmosStringResource.Id(
            resource = Res.string.finance_manager_bottom_sheet_transactions_filter_reset,
        ),
                    style = CosmosAppTheme.typography.labelLarge,
                )
            }
            Button(
                modifier = Modifier
                    .padding(
                        all = 16.dp,
                    )
                    .weight(
                        weight = 1F,
                    ),
                onClick = {
                    val isFromDateSameAsOldestTransactionDate =
                        fromDate == defaultMinDate
                    val isToDateSameAsCurrentDayDate = toDate == defaultMaxDate
                    val isDateFilterCleared =
                        isFromDateSameAsOldestTransactionDate &&
                                isToDateSameAsCurrentDayDate
                    val selectedExpenseCategoryIds =
                        selectedExpenseCategoryIndices.map { selectedExpenseCategoryIndex ->
                            expenseCategories[selectedExpenseCategoryIndex].id
                        }.toImmutableList()
                    val selectedIncomeCategoryIds =
                        selectedIncomeCategoryIndices.map { selectedIncomeCategoryIndex ->
                            incomeCategories[selectedIncomeCategoryIndex].id
                        }.toImmutableList()
                    val selectedInvestmentCategoryIds =
                        selectedInvestmentCategoryIndices.map { selectedInvestmentCategoryIndex ->
                            investmentCategories[selectedInvestmentCategoryIndex].id
                        }.toImmutableList()
                    val selectedAccountsIds =
                        selectedAccountIndicesValue.map { selectedAccountIndex ->
                            accounts[selectedAccountIndex].id
                        }.toImmutableList()
                    val selectedTransactionForValuesIds =
                        selectedTransactionForValuesIndicesValue.map { selectedTransactionForValuesIndex ->
                            transactionForValues[selectedTransactionForValuesIndex].id
                        }.toImmutableList()
                    val selectedTransactionTypes =
                        selectedTransactionTypeIndicesValue.map { selectedTransactionTypeIndex ->
                            transactionTypes[selectedTransactionTypeIndex]
                        }.toImmutableList()
                    onPositiveButtonClick(
                        TransactionFilter(
                            selectedExpenseCategoryIds = selectedExpenseCategoryIds,
                            selectedIncomeCategoryIds = selectedIncomeCategoryIds,
                            selectedInvestmentCategoryIds = selectedInvestmentCategoryIds,
                            selectedAccountIds = selectedAccountsIds,
                            selectedTransactionForIds = selectedTransactionForValuesIds,
                            selectedTransactionTypes = selectedTransactionTypes,
                            fromTimestamp = fromDate.toStartOfLocalDayEpochMilli(),
                            toTimestamp = if (isDateFilterCleared) {
                                null
                            } else {
                                toDate.toStartOfLocalDayEpochMilli()
                            },
                        )
                    )
                },
            ) {
                CosmosText(
                    stringResource = CosmosStringResource.Id(
            resource = Res.string.finance_manager_bottom_sheet_transactions_filter_apply,
        ),
                    style = CosmosAppTheme.typography.labelLarge,
                )
            }
        }
        CosmosNavigationBarsAndImeSpacer()
    }
}

@Composable
internal fun TransactionFilterBottomSheetDateFilter(
    modifier: Modifier = Modifier,
    isExpanded: Boolean,
    headingTextStringResourceId: StringResource,
    onClearButtonClick: () -> Unit,
    onExpandButtonClick: () -> Unit,
    minDate: MyLocalDate,
    maxDate: MyLocalDate,
    fromDate: MyLocalDate,
    toDate: MyLocalDate,
    updateFromDate: (updatedFromDate: MyLocalDate) -> Unit,
    updateToDate: (updatedToDate: MyLocalDate) -> Unit,
) {
    val chevronDegrees: Float by animateFloatAsState(
        targetValue = if (isExpanded) {
            90F
        } else {
            0F
        },
        label = "chevron_degrees",
    )
    var isFromDatePickerDialogVisible by remember {
        mutableStateOf(false)
    }
    var isToDatePickerDialogVisible by remember {
        mutableStateOf(false)
    }

    CosmosDatePicker(
        data = CosmosDatePickerData(
            isVisible = isFromDatePickerDialogVisible,
            endLocalDate = toDate,
            selectedLocalDate = fromDate,
            startLocalDate = minDate,
        ),
        handleEvent = { event ->
            when (event) {
                is CosmosDatePickerEvent.OnNegativeButtonClick -> {
                    isFromDatePickerDialogVisible = false
                }

                is CosmosDatePickerEvent.OnPositiveButtonClick -> {
                    updateFromDate(event.selectedDate)
                    isFromDatePickerDialogVisible = false
                }
            }
        },
    )
    CosmosDatePicker(
        data = CosmosDatePickerData(
            isVisible = isToDatePickerDialogVisible,
            endLocalDate = maxDate,
            selectedLocalDate = toDate,
            startLocalDate = fromDate,
        ),
        handleEvent = { event ->
            when (event) {
                is CosmosDatePickerEvent.OnNegativeButtonClick -> {
                    isToDatePickerDialogVisible = false
                }

                is CosmosDatePickerEvent.OnPositiveButtonClick -> {
                    updateToDate(event.selectedDate)
                    isToDatePickerDialogVisible = false
                }
            }
        },
    )
    Column(
        modifier = modifier
            .fillMaxWidth()
            .animateContentSize(),
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth(),
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .clip(
                        shape = CircleShape,
                    )
                    .clickable {
                        onExpandButtonClick()
                    }
                    .weight(
                        weight = 1F,
                    ),
            ) {
                CosmosIconButton(
                    onClickLabelStringResource = CosmosStringResource.Id(
                        resource = if (isExpanded) {
                            Res.string.finance_manager_bottom_sheet_transactions_filter_collapse_group
                        } else {
                            Res.string.finance_manager_bottom_sheet_transactions_filter_expand_group
                        },
                    ),
                    onClick = onExpandButtonClick,
                    modifier = Modifier
                        .graphicsLayer {
                            rotationZ = chevronDegrees
                        },
                ) {
                    CosmosIcon(
                        iconResource = CosmosIcons.ChevronRight,
                        tint = CosmosAppTheme.colorScheme.onBackground,
                    )
                }
                CosmosText(
                    modifier = Modifier
                        .weight(
                            weight = 1F,
                        ),
                    stringResource = CosmosStringResource.Id(
            resource = headingTextStringResourceId,
        ),
                    style = CosmosAppTheme.typography.headlineLarge
                        .copy(
                            color = CosmosAppTheme.colorScheme.onBackground,
                            textAlign = TextAlign.Start,
                        ),
                )
            }
            CosmosTextButton(
                onClick = onClearButtonClick,
                modifier = Modifier
                    .padding(
                        start = 8.dp,
                        end = 16.dp,
                    ),
            ) {
                CosmosText(
                    stringResource = CosmosStringResource.Id(
            resource = Res.string.finance_manager_bottom_sheet_transactions_filter_clear,
        ),
                    style = CosmosAppTheme.typography.labelLarge,
                )
            }
        }
        if (isExpanded) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        horizontal = 16.dp,
                        vertical = 4.dp,
                    ),
            ) {
                MyReadOnlyTextField(
                    modifier = Modifier
                        .weight(
                            weight = 1F,
                        )
                        .padding(
                            horizontal = 8.dp,
                        ),
                    data = CosmosReadOnlyTextFieldData(
                        value = fromDate.formattedDate(),
                        labelStringResource = CosmosStringResource.Text(
                            value = stringResource(resource = Res.string.finance_manager_bottom_sheet_transactions_filter_from_date),
                        ),
                    ),
                    handleEvent = { event ->
                        when (event) {
                            is CosmosReadOnlyTextFieldEvent.OnClick -> {
                                isFromDatePickerDialogVisible = true
                            }
                        }
                    },
                )
                MyReadOnlyTextField(
                    modifier = Modifier
                        .weight(
                            weight = 1F,
                        )
                        .padding(
                            horizontal = 8.dp,
                        ),
                    data = CosmosReadOnlyTextFieldData(
                        value = toDate.formattedDate(),
                        labelStringResource = CosmosStringResource.Text(
                            value = stringResource(resource = Res.string.finance_manager_bottom_sheet_transactions_filter_to_date),
                        ),
                    ),
                    handleEvent = { event ->
                        when (event) {
                            is CosmosReadOnlyTextFieldEvent.OnClick -> {
                                isToDatePickerDialogVisible = true
                            }
                        }
                    },
                )
            }
        }
    }
}

@Composable
private fun TransactionFilterBottomSheetFilterGroup(
    isExpanded: Boolean,
    headingTextStringResourceId: StringResource,
    items: ImmutableList<ChipUIData>,
    selectedItemsIndices: ImmutableList<Int>,
    onClearButtonClick: () -> Unit,
    onExpandButtonClick: () -> Unit,
    onItemClick: (index: Int) -> Unit,
) {
    val chevronDegrees: Float by animateFloatAsState(
        targetValue = if (isExpanded) {
            90F
        } else {
            0F
        },
        label = "chevron_degrees",
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .animateContentSize(),
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth(),
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .clip(
                        shape = CircleShape,
                    )
                    .clickable {
                        onExpandButtonClick()
                    }
                    .weight(
                        weight = 1F,
                    ),
            ) {
                CosmosIconButton(
                    onClickLabelStringResource = CosmosStringResource.Id(
                        resource = if (isExpanded) {
                            Res.string.finance_manager_bottom_sheet_transactions_filter_collapse_group
                        } else {
                            Res.string.finance_manager_bottom_sheet_transactions_filter_expand_group
                        },
                    ),
                    onClick = onExpandButtonClick,
                    modifier = Modifier
                        .graphicsLayer {
                            rotationZ = chevronDegrees
                        },
                ) {
                    CosmosIcon(
                        iconResource = CosmosIcons.ChevronRight,
                        tint = CosmosAppTheme.colorScheme.onBackground,
                    )
                }
                CosmosText(
                    modifier = Modifier
                        .weight(
                            weight = 1F,
                        ),
                    stringResource = CosmosStringResource.Id(
            resource = headingTextStringResourceId,
        ),
                    style = CosmosAppTheme.typography.headlineLarge
                        .copy(
                            color = CosmosAppTheme.colorScheme.onBackground,
                            textAlign = TextAlign.Start,
                        ),
                )
            }
            CosmosTextButton(
                onClick = onClearButtonClick,
                modifier = Modifier
                    .padding(
                        start = 8.dp,
                        end = 16.dp,
                    ),
            ) {
                CosmosText(
                    stringResource = CosmosStringResource.Id(
            resource = Res.string.finance_manager_bottom_sheet_transactions_filter_clear,
        ),
                    style = CosmosAppTheme.typography.labelLarge,
                )
            }
        }
        if (isExpanded) {
            MySelectionGroup(
                modifier = Modifier
                    .padding(
                        horizontal = 16.dp,
                        vertical = 4.dp,
                    ),
                data = MySelectionGroupData(
                    items = items,
                    selectedItemsIndices = selectedItemsIndices,
                ),
                handleEvent = { event ->
                    when (event) {
                        is MySelectionGroupEvent.OnSelectionChange -> {
                            onItemClick(event.index)
                        }
                    }
                },
            )
        }
    }
}
