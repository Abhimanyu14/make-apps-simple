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

@file:OptIn(ExperimentalMaterial3Api::class)

package com.makeappssimple.abhimanyu.finance.manager.android.common.ui.feature.transactions.transactions.screen

import com.makeappssimple.abhimanyu.library.finance.manager.resources.finance_manager_screen_transactions_filter_button_content_description
import com.makeappssimple.abhimanyu.library.finance.manager.resources.finance_manager_screen_transactions_go_to_date_button_content_description
import com.makeappssimple.abhimanyu.library.finance.manager.resources.finance_manager_screen_transactions_sort_button_content_description
import org.jetbrains.compose.resources.stringResource
import com.makeappssimple.abhimanyu.library.finance.manager.resources.Res
import com.makeappssimple.abhimanyu.library.finance.manager.resources.finance_manager_screen_transactions_appbar_title
import com.makeappssimple.abhimanyu.library.finance.manager.resources.finance_manager_screen_transactions_duplicate_transaction_successful
import com.makeappssimple.abhimanyu.library.finance.manager.resources.finance_manager_screen_transactions_floating_action_button_content_description
import com.makeappssimple.abhimanyu.library.finance.manager.resources.finance_manager_screen_transactions_searchbar_placeholder
import com.makeappssimple.abhimanyu.library.finance.manager.resources.finance_manager_screen_transactions_selection_mode_appbar_menu_more_options
import com.makeappssimple.abhimanyu.library.finance.manager.resources.finance_manager_screen_transactions_selection_mode_appbar_title
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.SnackbarResult
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.makeappssimple.abhimanyu.core.date.time.models.MyLocalDate
import com.makeappssimple.abhimanyu.cosmos.design.system.components.action_button.CosmosActionButton
import com.makeappssimple.abhimanyu.cosmos.design.system.components.action_button.CosmosActionButtonData
import com.makeappssimple.abhimanyu.cosmos.design.system.components.action_button.CosmosActionButtonEvent
import com.makeappssimple.abhimanyu.cosmos.design.system.components.button.CosmosCircularFloatingActionButton
import com.makeappssimple.abhimanyu.cosmos.design.system.components.button.CosmosIconButton
import com.makeappssimple.abhimanyu.cosmos.design.system.components.date_picker.CosmosDatePicker
import com.makeappssimple.abhimanyu.cosmos.design.system.components.date_picker.CosmosDatePickerData
import com.makeappssimple.abhimanyu.cosmos.design.system.components.date_picker.CosmosDatePickerEvent
import com.makeappssimple.abhimanyu.cosmos.design.system.components.icon.CosmosIcon
import com.makeappssimple.abhimanyu.cosmos.design.system.components.spacer.CosmosNavigationBarsAndImeSpacer
import com.makeappssimple.abhimanyu.cosmos.design.system.components.spacer.CosmosVerticalSpacer
import com.makeappssimple.abhimanyu.cosmos.design.system.components.spacer.cosmosNavigationBarLandscapeSpacer
import com.makeappssimple.abhimanyu.cosmos.design.system.components.spacer.cosmosNavigationBarsSpacer
import com.makeappssimple.abhimanyu.cosmos.design.system.components.text.CosmosText
import com.makeappssimple.abhimanyu.cosmos.design.system.components.text_field.search_bar.CosmosSearchBarDataV2
import com.makeappssimple.abhimanyu.cosmos.design.system.components.text_field.search_bar.CosmosSearchBarEventV2
import com.makeappssimple.abhimanyu.cosmos.design.system.components.text_field.search_bar.CosmosSearchBarV2
import com.makeappssimple.abhimanyu.cosmos.design.system.icons.CosmosIcons
import com.makeappssimple.abhimanyu.cosmos.design.system.resource.CosmosStringResource
import com.makeappssimple.abhimanyu.cosmos.design.system.resource.text
import com.makeappssimple.abhimanyu.cosmos.design.system.theme.CosmosAppTheme
import com.makeappssimple.abhimanyu.finance.manager.android.common.domain.model.areFiltersSelected
import com.makeappssimple.abhimanyu.finance.manager.android.common.presentation.constants.TestTags.SCREEN_CONTENT_TRANSACTIONS
import com.makeappssimple.abhimanyu.finance.manager.android.common.presentation.constants.TestTags.SCREEN_TRANSACTIONS
import com.makeappssimple.abhimanyu.finance.manager.android.common.presentation.feature.transactions.transactions.bottom_sheet.TransactionsScreenBottomSheetType
import com.makeappssimple.abhimanyu.finance.manager.android.common.presentation.feature.transactions.transactions.event.TransactionsScreenUIEvent
import com.makeappssimple.abhimanyu.finance.manager.android.common.presentation.feature.transactions.transactions.snackbar.TransactionsScreenSnackbarType
import com.makeappssimple.abhimanyu.finance.manager.android.common.presentation.feature.transactions.transactions.state.TransactionsScreenUIState
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.theme.BottomSheetExpandedShape
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.theme.BottomSheetShape
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.common.BottomSheetHandler
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.common.state.CommonScreenUIState
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.common.state.rememberCommonScreenUIState
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.component.bottom_sheet.transaction_for.SelectTransactionForBottomSheet
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.component.bottom_sheet.transaction_for.SelectTransactionForBottomSheetData
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.component.bottom_sheet.transaction_for.SelectTransactionForBottomSheetEvent
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.component.bottom_sheet.transactions.TransactionsFilterBottomSheet
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.component.bottom_sheet.transactions.TransactionsMenuBottomSheet
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.component.bottom_sheet.transactions.TransactionsMenuBottomSheetData
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.component.bottom_sheet.transactions.TransactionsMenuBottomSheetEvent
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.component.bottom_sheet.transactions.TransactionsSortBottomSheet
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.component.listitem.transaction.TransactionListItem
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.component.listitem.transaction.TransactionListItemData
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.component.listitem.transaction.TransactionListItemEvent
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.component.scaffold.MyScaffold
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.component.top_app_bar.MySelectionModeTopAppBar
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.component.top_app_bar.MyTopAppBar
import com.makeappssimple.abhimanyu.library.finance.manager.android.R
import kotlinx.coroutines.launch

private object TransactionsScreenUIConstants {
    val searchSortAndFilterBarMinHeight = 48.dp
    val searchSortAndFilterBarPaddingBottom = 2.dp
    val searchSortAndFilterBarPaddingEnd = 8.dp
    val searchSortAndFilterBarPaddingStart = 8.dp
    val searchSortAndFilterBarPaddingTop = 6.dp
    val stickyHeaderTextPaddingBottom = 4.dp
    val stickyHeaderTextPaddingEnd = 16.dp
    val stickyHeaderTextPaddingStart = 16.dp
    val stickyHeaderTextPaddingTop = 8.dp
    val contentBottomPadding = 72.dp
}

@Composable
internal fun TransactionsScreenUI(
    uiState: TransactionsScreenUIState,
    state: CommonScreenUIState = rememberCommonScreenUIState(),
    handleUIEvent: (uiEvent: TransactionsScreenUIEvent) -> Unit = {},
) {
    val duplicateTransactionSuccessfulSnackbarText =
        CosmosStringResource.Id(
            resource = Res.string.finance_manager_screen_transactions_duplicate_transaction_successful,
        ).text

    BottomSheetHandler(
        isBottomSheetVisible = uiState.isBottomSheetVisible,
        screenBottomSheetType = uiState.screenBottomSheetType,
        coroutineScope = state.coroutineScope,
        modalBottomSheetState = state.modalBottomSheetState,
        keyboardController = state.keyboardController,
    )

    LaunchedEffect(
        key1 = uiState.screenSnackbarType,
        key2 = handleUIEvent,
    ) {
        when (uiState.screenSnackbarType) {
            TransactionsScreenSnackbarType.DuplicateTransactionSuccessful -> {
                launch {
                    val result = state.snackbarHostState.showSnackbar(
                        message = duplicateTransactionSuccessfulSnackbarText,
                    )
                    when (result) {
                        SnackbarResult.ActionPerformed -> {}
                        SnackbarResult.Dismissed -> {
                            handleUIEvent(TransactionsScreenUIEvent.OnSnackbarDismissed)
                        }
                    }
                }
            }

            TransactionsScreenSnackbarType.None -> {}
        }
    }

    BackHandler(
        enabled = uiState.isBackHandlerEnabled,
    ) {
        handleUIEvent(TransactionsScreenUIEvent.OnNavigationBackButtonClick)
    }

    MyScaffold(
        modifier = Modifier
            .testTag(
                tag = SCREEN_TRANSACTIONS,
            )
            .fillMaxSize(),
        sheetContent = {
            when (uiState.screenBottomSheetType) {
                TransactionsScreenBottomSheetType.Filters -> {
                    TransactionsFilterBottomSheet(
                        expenseCategories = uiState.expenseCategories,
                        incomeCategories = uiState.incomeCategories,
                        investmentCategories = uiState.investmentCategories,
                        accounts = uiState.accounts,
                        transactionForValues = uiState.transactionForValues,
                        transactionTypes = uiState.transactionTypes,
                        defaultMinDate = uiState.oldestTransactionLocalDate,
                        defaultMaxDate = uiState.currentLocalDate,
                        selectedTransactionFilter = uiState.selectedTransactionFilter,
                        updateSelectedTransactionFilter = { updatedSelectedFilter ->
                            handleUIEvent(
                                TransactionsScreenUIEvent.OnSelectedTransactionFilterUpdated(
                                    updatedSelectedTransactionFilter = updatedSelectedFilter,
                                )
                            )
                        },
                    )
                }

                TransactionsScreenBottomSheetType.Menu -> {
                    TransactionsMenuBottomSheet(
                        data = TransactionsMenuBottomSheetData(
                            isDuplicateTransactionMenuOptionVisible = uiState.isDuplicateTransactionMenuOptionVisible,
                        ),
                        handleEvent = { event ->
                            when (event) {
                                is TransactionsMenuBottomSheetEvent.OnDuplicateTransactionClick -> {
                                    handleUIEvent(TransactionsScreenUIEvent.OnTransactionsMenuBottomSheet.DuplicateTransactionButtonClick)
                                }

                                is TransactionsMenuBottomSheetEvent.OnSelectAllTransactionsClick -> {
                                    handleUIEvent(TransactionsScreenUIEvent.OnTransactionsMenuBottomSheet.SelectAllTransactionsButtonClick)
                                }

                                is TransactionsMenuBottomSheetEvent.OnUpdateTransactionForClick -> {
                                    handleUIEvent(TransactionsScreenUIEvent.OnTransactionsMenuBottomSheet.UpdateTransactionForButtonClick)
                                }
                            }
                        },
                    )
                }

                TransactionsScreenBottomSheetType.None -> {
                    CosmosVerticalSpacer()
                }

                TransactionsScreenBottomSheetType.SelectTransactionFor -> {
                    SelectTransactionForBottomSheet(
                        data = SelectTransactionForBottomSheetData(
                            transactionForValues = uiState.transactionForValues,
                        ),
                        handleEvent = { event ->
                            when (event) {
                                is SelectTransactionForBottomSheetEvent.OnItemClick -> {
                                    handleUIEvent(
                                        TransactionsScreenUIEvent.OnSelectTransactionForBottomSheet.ItemClick(
                                            updatedTransactionForValues = event.selectedTransactionFor.id,
                                        )
                                    )
                                }
                            }
                        },
                    )
                }

                TransactionsScreenBottomSheetType.Sort -> {
                    TransactionsSortBottomSheet(
                        selectedTransactionSortOptionIndex = uiState.transactionSortOptions.indexOf(
                            uiState.selectedTransactionSortOption
                        ),
                        transactionSortOptions = uiState.transactionSortOptions,
                        updateSelectedSortOption = { index ->
                            handleUIEvent(
                                TransactionsScreenUIEvent.OnSelectedSortOptionUpdated(
                                    updatedSelectedTransactionSortOption = uiState.transactionSortOptions[index],
                                )
                            )
                        },
                    )
                }
            }
        },
        sheetState = state.modalBottomSheetState,
        snackbarHostState = state.snackbarHostState,
        sheetShape = when (uiState.screenBottomSheetType) {
            is TransactionsScreenBottomSheetType.Menu,
            is TransactionsScreenBottomSheetType.None,
            is TransactionsScreenBottomSheetType.SelectTransactionFor,
            is TransactionsScreenBottomSheetType.Sort,
                -> {
                BottomSheetShape
            }

            is TransactionsScreenBottomSheetType.Filters -> {
                BottomSheetExpandedShape
            }
        },
        topBar = {
            if (uiState.isInSelectionMode) {
                MySelectionModeTopAppBar(
                    appBarActions = {
                        CosmosIconButton(
                            onClickLabelStringResource = CosmosStringResource.Id(
            resource = Res.string.finance_manager_screen_transactions_selection_mode_appbar_menu_more_options,
        ),
                            onClick = {
                                handleUIEvent(TransactionsScreenUIEvent.OnSelectionModeTopAppBarMoreOptionsButtonClick)
                            },
                        ) {
                            CosmosIcon(
                                iconResource = CosmosIcons.MoreVert,
                                tint = CosmosAppTheme.colorScheme.onBackground,
                            )
                        }
                    },
                    onNavigationButtonClick = {
                        handleUIEvent(TransactionsScreenUIEvent.OnSelectionModeTopAppBarNavigationButtonClick)
                    },
                    title = {
                        CosmosText(
                            stringResource = CosmosStringResource.Id(
            resource = Res.string.finance_manager_screen_transactions_selection_mode_appbar_title,
            args = listOf(
                                        uiState.selectedTransactions.size,
        ),
                            ),
                            style = CosmosAppTheme.typography.titleLarge
                                .copy(
                                    color = CosmosAppTheme.colorScheme.onBackground,
                                ),
                        )
                    }
                )
            } else {
                MyTopAppBar(
                    titleTextStringResourceId = Res.string.finance_manager_screen_transactions_appbar_title,
                    onNavigationButtonClick = {
                        handleUIEvent(TransactionsScreenUIEvent.OnTopAppBarNavigationButtonClick)
                    },
                )
            }
        },
        floatingActionButton = {
            AnimatedVisibility(
                visible = uiState.isInSelectionMode.not(),
                enter = scaleIn(),
                exit = scaleOut(),
            ) {
                CosmosCircularFloatingActionButton(
                    modifier = Modifier
                        .cosmosNavigationBarsSpacer(),
                    iconResource = CosmosIcons.Add,
                    contentDescriptionStringResource = CosmosStringResource.Id(
            resource = Res.string.finance_manager_screen_transactions_floating_action_button_content_description,
        ),
                    onClick = {
                        handleUIEvent(TransactionsScreenUIEvent.OnFloatingActionButtonClick)
                    },
                )
            }
        },
        onClick = state.focusManager::clearFocus,
        isModalBottomSheetVisible = uiState.isBottomSheetVisible,
        isBackHandlerEnabled = uiState.screenBottomSheetType != TransactionsScreenBottomSheetType.None,
        coroutineScope = state.coroutineScope,
        onBottomSheetDismiss = {
            handleUIEvent(TransactionsScreenUIEvent.OnNavigationBackButtonClick)
        },
    ) {
        Column(
            modifier = Modifier
                .testTag(
                    tag = SCREEN_CONTENT_TRANSACTIONS,
                )
                .fillMaxSize()
                .cosmosNavigationBarLandscapeSpacer(),
        ) {
            var isGoToDatePickerVisible by remember {
                mutableStateOf(
                    value = false,
                )
            }
            var selectedLocalDate by remember(
                key1 = uiState.currentLocalDate,
            ) {
                mutableStateOf(
                    value = uiState.currentLocalDate,
                )
            }
            var goToDateRequest by remember {
                mutableStateOf<MyLocalDate?>(
                    value = null,
                )
            }
            val lazyListState = rememberLazyListState()
            SearchSortAndFilterBar(
                uiState = uiState,
                state = state,
                handleUIEvent = handleUIEvent,
                onGoToDateClick = {
                    isGoToDatePickerVisible = true
                },
            )
            LazyColumn(
                state = lazyListState,
                contentPadding = PaddingValues(
                    bottom = TransactionsScreenUIConstants.contentBottomPadding,
                ),
            ) {
                if (uiState.isLoading) {
                    items(
                        count = 10,
                    ) {
                        TransactionListItem(
                            data = TransactionListItemData(
                                isLoading = true,
                            ),
                        )
                    }
                } else {
                    uiState.transactionDetailsListItemViewData.forEach { (stickyHeaderText, listItemData) ->
                        if (stickyHeaderText.isNotBlank()) {
                            stickyHeader {
                                StickyHeaderText(
                                    text = stickyHeaderText,
                                )
                            }
                        }
                        itemsIndexed(
                            items = listItemData,
                            key = { _, listItem ->
                                listItem.transactionId
                            },
                        ) { _, listItem ->
                            val isSelected =
                                uiState.selectedTransactions.contains(
                                    element = listItem.transactionId,
                                )
                            TransactionListItem(
                                data = listItem
                                    .copy(
                                        isInSelectionMode = uiState.isInSelectionMode,
                                        isSelected = isSelected,
                                    ),
                                handleEvent = { event ->
                                    when (event) {
                                        is TransactionListItemEvent.OnClick -> {
                                            handleUIEvent(
                                                TransactionsScreenUIEvent.OnTransactionListItem.Click(
                                                    isInSelectionMode = uiState.isInSelectionMode,
                                                    isSelected = isSelected,
                                                    transactionId = listItem.transactionId,
                                                )
                                            )
                                        }

                                        is TransactionListItemEvent.OnDeleteButtonClick -> {}

                                        is TransactionListItemEvent.OnEditButtonClick -> {}

                                        is TransactionListItemEvent.OnLongClick -> {
                                            handleUIEvent(
                                                TransactionsScreenUIEvent.OnTransactionListItem.LongClick(
                                                    isInSelectionMode = uiState.isInSelectionMode,
                                                    isSelected = isSelected,
                                                    transactionId = listItem.transactionId,
                                                )
                                            )
                                        }

                                        is TransactionListItemEvent.OnRefundButtonClick -> {}
                                    }
                                },
                            )
                        }
                    }
                }
                item {
                    CosmosNavigationBarsAndImeSpacer()
                }
            }
            val targetIndex = remember(
                key1 = uiState.transactionDetailsListItemViewData,
                key2 = goToDateRequest
            ) {
                val requestedDate = goToDateRequest ?: return@remember null
                val targetDate =
                    uiState.transactionDetailsListItemViewData.values
                        .asSequence()
                        .flatten()
                        .map {
                            it.transactionLocalDate
                        }
                        .filter {
                            it >= requestedDate
                        }
                        .minOrNull() ?: return@remember null
                var index = 0
                var matchingIndex: Int? = null
                uiState.transactionDetailsListItemViewData.forEach { (header, items) ->
                    if (header.isNotBlank() && items.isNotEmpty()) {
                        index += 1
                    } // sticky date header
                    items.forEach { item ->
                        if (matchingIndex == null && item.transactionLocalDate == targetDate) {
                            matchingIndex = index
                        }
                        index += 1
                    }
                }
                matchingIndex
            }
            LaunchedEffect(
                key1 = targetIndex,
            ) {
                targetIndex?.let {
                    lazyListState.scrollToItem(
                        index = it,
                        scrollOffset = -100,
                    )
                }
            }
            CosmosDatePicker(
                data = CosmosDatePickerData(
                    isVisible = isGoToDatePickerVisible,
                    endLocalDate = uiState.currentLocalDate,
                    startLocalDate = uiState.oldestTransactionLocalDate,
                    selectedLocalDate = selectedLocalDate,
                ),
                handleEvent = { event ->
                    when (event) {
                        CosmosDatePickerEvent.OnNegativeButtonClick -> {
                            isGoToDatePickerVisible = false
                        }

                        is CosmosDatePickerEvent.OnPositiveButtonClick -> {
                            selectedLocalDate = event.selectedDate
                            goToDateRequest = event.selectedDate
                            isGoToDatePickerVisible = false
                        }
                    }
                },
            )
        }
    }
}

@Composable
private fun SearchSortAndFilterBar(
    uiState: TransactionsScreenUIState,
    state: CommonScreenUIState,
    handleUIEvent: (uiEvent: TransactionsScreenUIEvent) -> Unit,
    onGoToDateClick: () -> Unit,
) {
    AnimatedVisibility(
        visible = uiState.isSearchSortAndFilterVisible,
    ) {
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .defaultMinSize(
                    minHeight = TransactionsScreenUIConstants.searchSortAndFilterBarMinHeight,
                )
                .padding(
                    bottom = TransactionsScreenUIConstants.searchSortAndFilterBarPaddingBottom,
                    end = TransactionsScreenUIConstants.searchSortAndFilterBarPaddingEnd,
                    start = TransactionsScreenUIConstants.searchSortAndFilterBarPaddingStart,
                    top = TransactionsScreenUIConstants.searchSortAndFilterBarPaddingTop,
                ),
        ) {
            Box(
                modifier = Modifier
                    .weight(
                        weight = 1F,
                    )
            ) {
                CosmosSearchBarV2(
                    data = CosmosSearchBarDataV2(
                        autoFocus = false,
                        isLoading = uiState.isLoading,
                        placeholderStringResource = CosmosStringResource.Id(
            resource = Res.string.finance_manager_screen_transactions_searchbar_placeholder,
        ),
                        searchTextFieldState = uiState.searchTextFieldState,
                    ),
                    handleEvent = { events ->
                        when (events) {
                            is CosmosSearchBarEventV2.OnSearch -> {
                                state.focusManager.clearFocus()
                            }
                        }
                    },
                )
            }
            CosmosActionButton(
                data = CosmosActionButtonData(
                    isLoading = uiState.isLoading,
                    iconResource = CosmosIcons.SwapVert,
                    contentDescriptionStringResource = CosmosStringResource.Text(
                        value = stringResource(resource = Res.string.finance_manager_screen_transactions_sort_button_content_description),
                    ),
                ),
                handleEvent = { event ->
                    when (event) {
                        is CosmosActionButtonEvent.OnClick -> {
                            handleUIEvent(TransactionsScreenUIEvent.OnSortActionButtonClick)
                        }
                    }
                },
            )
            CosmosActionButton(
                data = CosmosActionButtonData(
                    isIndicatorVisible = uiState.selectedTransactionFilter.areFiltersSelected(),
                    isLoading = uiState.isLoading,
                    iconResource = CosmosIcons.FilterAlt,
                    contentDescriptionStringResource = CosmosStringResource.Text(
                        value = stringResource(resource = Res.string.finance_manager_screen_transactions_filter_button_content_description),
                    ),
                ),
                handleEvent = { event ->
                    when (event) {
                        is CosmosActionButtonEvent.OnClick -> {
                            handleUIEvent(TransactionsScreenUIEvent.OnFilterActionButtonClick)
                        }
                    }
                },
            )
            CosmosActionButton(
                data = CosmosActionButtonData(
                    isLoading = uiState.isLoading,
                    iconResource = CosmosIcons.CalendarMonth,
                    contentDescriptionStringResource = CosmosStringResource.Text(
                        value = stringResource(resource = Res.string.finance_manager_screen_transactions_go_to_date_button_content_description),
                    ),
                ),
                handleEvent = { event ->
                    when (event) {
                        is CosmosActionButtonEvent.OnClick -> {
                            onGoToDateClick()
                        }
                    }
                },
            )
        }
    }
}

@Composable
private fun StickyHeaderText(
    text: String,
) {
    CosmosText(
        modifier = Modifier
            .background(
                color = CosmosAppTheme.colorScheme.background,
            )
            .fillMaxWidth()
            .padding(
                bottom = TransactionsScreenUIConstants.stickyHeaderTextPaddingBottom,
                end = TransactionsScreenUIConstants.stickyHeaderTextPaddingEnd,
                start = TransactionsScreenUIConstants.stickyHeaderTextPaddingStart,
                top = TransactionsScreenUIConstants.stickyHeaderTextPaddingTop,
            ),
        stringResource = CosmosStringResource.Text(
            value = text,
        ),
        style = CosmosAppTheme.typography.headlineSmall
            .copy(
                color = CosmosAppTheme.colorScheme.onBackground,
            ),
    )
}
