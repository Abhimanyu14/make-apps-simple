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

package com.makeappssimple.abhimanyu.finance.manager.android.common.ui.feature.transactions.view_transaction.screen

import com.makeappssimple.abhimanyu.library.finance.manager.resources.Res
import com.makeappssimple.abhimanyu.library.finance.manager.resources.finance_manager_screen_view_transaction_appbar_title
import com.makeappssimple.abhimanyu.library.finance.manager.resources.finance_manager_screen_view_transaction_original_transaction
import com.makeappssimple.abhimanyu.library.finance.manager.resources.finance_manager_screen_view_transaction_refund_transactions
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.makeappssimple.abhimanyu.core.kotlin.extensions.isNotNull
import com.makeappssimple.abhimanyu.cosmos.design.system.components.progress_indicator.CosmosLinearProgressIndicator
import com.makeappssimple.abhimanyu.cosmos.design.system.components.spacer.CosmosNavigationBarsAndImeSpacer
import com.makeappssimple.abhimanyu.cosmos.design.system.components.spacer.CosmosVerticalSpacer
import com.makeappssimple.abhimanyu.cosmos.design.system.components.spacer.cosmosNavigationBarLandscapeSpacer
import com.makeappssimple.abhimanyu.finance.manager.android.common.presentation.constants.TestTags.SCREEN_CONTENT_VIEW_TRANSACTION
import com.makeappssimple.abhimanyu.finance.manager.android.common.presentation.constants.TestTags.SCREEN_VIEW_TRANSACTION
import com.makeappssimple.abhimanyu.finance.manager.android.common.presentation.feature.transactions.view_transaction.bottom_sheet.ViewTransactionScreenBottomSheetType
import com.makeappssimple.abhimanyu.finance.manager.android.common.presentation.feature.transactions.view_transaction.event.ViewTransactionScreenUIEvent
import com.makeappssimple.abhimanyu.finance.manager.android.common.presentation.feature.transactions.view_transaction.state.ViewTransactionScreenUIState
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.common.BottomSheetHandler
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.common.state.CommonScreenUIState
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.common.state.rememberCommonScreenUIState
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.component.bottom_sheet.transactions.TransactionDeleteConfirmationBottomSheet
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.component.bottom_sheet.transactions.TransactionDeleteConfirmationBottomSheetEvent
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.component.listitem.transaction.TransactionListItem
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.component.listitem.transaction.TransactionListItemEvent
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.component.scaffold.MyScaffold
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.component.top_app_bar.MyTopAppBar
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.component.view_transaction_section_header.ViewTransactionSectionHeader
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.component.view_transaction_section_header.ViewTransactionSectionHeaderData
import com.makeappssimple.abhimanyu.library.finance.manager.android.R

@Composable
internal fun ViewTransactionScreenUI(
    uiState: ViewTransactionScreenUIState,
    state: CommonScreenUIState = rememberCommonScreenUIState(),
    handleUIEvent: (uiEvent: ViewTransactionScreenUIEvent) -> Unit = {},
) {
    BottomSheetHandler(
        isBottomSheetVisible = uiState.isBottomSheetVisible,
        screenBottomSheetType = uiState.screenBottomSheetType,
        coroutineScope = state.coroutineScope,
        modalBottomSheetState = state.modalBottomSheetState,
        keyboardController = state.keyboardController,
    )

    MyScaffold(
        modifier = Modifier
            .testTag(
                tag = SCREEN_VIEW_TRANSACTION,
            )
            .fillMaxSize(),
        sheetContent = {
            when (uiState.screenBottomSheetType) {
                is ViewTransactionScreenBottomSheetType.DeleteConfirmation -> {
                    TransactionDeleteConfirmationBottomSheet(
                        handleEvent = { event ->
                            when (event) {
                                TransactionDeleteConfirmationBottomSheetEvent.OnNegativeButtonClick -> {
                                    handleUIEvent(ViewTransactionScreenUIEvent.OnTransactionDeleteConfirmationBottomSheet.NegativeButtonClick)
                                }

                                TransactionDeleteConfirmationBottomSheetEvent.OnPositiveButtonClick -> {
                                    handleUIEvent(ViewTransactionScreenUIEvent.OnTransactionDeleteConfirmationBottomSheet.PositiveButtonClick)
                                }
                            }
                        },
                    )
                }

                is ViewTransactionScreenBottomSheetType.None -> {
                    CosmosVerticalSpacer()
                }
            }
        },
        sheetState = state.modalBottomSheetState,
        snackbarHostState = state.snackbarHostState,
        topBar = {
            MyTopAppBar(
                titleTextStringResourceId = Res.string.finance_manager_screen_view_transaction_appbar_title,
                onNavigationButtonClick = {
                    handleUIEvent(ViewTransactionScreenUIEvent.OnTopAppBarNavigationButtonClick)
                },
            )
        },
        onClick = state.focusManager::clearFocus,
        isModalBottomSheetVisible = uiState.isBottomSheetVisible,
        isBackHandlerEnabled = uiState.screenBottomSheetType != ViewTransactionScreenBottomSheetType.None,
        coroutineScope = state.coroutineScope,
        onBottomSheetDismiss = {
            handleUIEvent(ViewTransactionScreenUIEvent.OnNavigationBackButtonClick)
        },
    ) {
        LazyColumn(
            modifier = Modifier
                .testTag(
                    tag = SCREEN_CONTENT_VIEW_TRANSACTION,
                )
                .fillMaxSize()
                .cosmosNavigationBarLandscapeSpacer(),
        ) {
            item {
                AnimatedVisibility(
                    visible = uiState.isLoading,
                ) {
                    CosmosLinearProgressIndicator()
                }
            }
            if (uiState.transactionListItemData.isNotNull()) {
                item {
                    TransactionListItem(
                        modifier = Modifier
                            .padding(
                                top = 8.dp,
                                bottom = 8.dp,
                            ),
                        data = uiState.transactionListItemData,
                        handleEvent = { event ->
                            when (event) {
                                is TransactionListItemEvent.OnClick -> {}

                                is TransactionListItemEvent.OnDeleteButtonClick -> {
                                    handleUIEvent(
                                        ViewTransactionScreenUIEvent.OnTransactionListItem.DeleteButtonClick(
                                            transactionId = uiState.transactionListItemData.transactionId,
                                        )
                                    )
                                }

                                is TransactionListItemEvent.OnEditButtonClick -> {
                                    handleUIEvent(
                                        ViewTransactionScreenUIEvent.OnTransactionListItem.EditButtonClick(
                                            transactionId = uiState.transactionListItemData.transactionId,
                                        )
                                    )
                                }

                                is TransactionListItemEvent.OnLongClick -> {}

                                is TransactionListItemEvent.OnRefundButtonClick -> {
                                    handleUIEvent(
                                        ViewTransactionScreenUIEvent.OnTransactionListItem.RefundButtonClick(
                                            transactionId = uiState.transactionListItemData.transactionId,
                                        )
                                    )
                                }
                            }
                        },
                    )
                }
            }
            if (uiState.originalTransactionListItemData.isNotNull()) {
                item {
                    ViewTransactionSectionHeader(
                        data = ViewTransactionSectionHeaderData(
                            textStringResourceId = Res.string.finance_manager_screen_view_transaction_original_transaction,
                        ),
                    )
                }
                item {
                    TransactionListItem(
                        modifier = Modifier
                            .padding(
                                top = 8.dp,
                                bottom = 8.dp,
                            ),
                        data = uiState.originalTransactionListItemData,
                        handleEvent = { event ->
                            when (event) {
                                is TransactionListItemEvent.OnClick -> {
                                    handleUIEvent(
                                        ViewTransactionScreenUIEvent.OnTransactionListItem.Click(
                                            transactionId = uiState.originalTransactionListItemData.transactionId,
                                        )
                                    )
                                }

                                is TransactionListItemEvent.OnDeleteButtonClick -> {
                                    handleUIEvent(
                                        ViewTransactionScreenUIEvent.OnTransactionListItem.DeleteButtonClick(
                                            transactionId = uiState.originalTransactionListItemData.transactionId,
                                        )
                                    )
                                }

                                is TransactionListItemEvent.OnEditButtonClick -> {
                                    handleUIEvent(
                                        ViewTransactionScreenUIEvent.OnTransactionListItem.EditButtonClick(
                                            transactionId = uiState.originalTransactionListItemData.transactionId,
                                        )
                                    )
                                }

                                is TransactionListItemEvent.OnLongClick -> {}

                                is TransactionListItemEvent.OnRefundButtonClick -> {
                                    handleUIEvent(
                                        ViewTransactionScreenUIEvent.OnTransactionListItem.RefundButtonClick(
                                            transactionId = uiState.originalTransactionListItemData.transactionId,
                                        )
                                    )
                                }
                            }
                        },
                    )
                }
            }
            if (uiState.refundTransactionsListItemData.isNotNull() &&
                uiState.refundTransactionsListItemData.isNotEmpty()
            ) {
                item {
                    ViewTransactionSectionHeader(
                        data = ViewTransactionSectionHeaderData(
                            textStringResourceId = Res.string.finance_manager_screen_view_transaction_refund_transactions,
                        )
                    )
                }
                items(
                    items = uiState.refundTransactionsListItemData,
                    key = { listItem ->
                        listItem.hashCode()
                    },
                ) { transactionListItemData ->
                    TransactionListItem(
                        modifier = Modifier
                            .padding(
                                top = 8.dp,
                                bottom = 8.dp,
                            ),
                        data = transactionListItemData,
                        handleEvent = { event ->
                            when (event) {
                                is TransactionListItemEvent.OnClick -> {
                                    handleUIEvent(
                                        ViewTransactionScreenUIEvent.OnTransactionListItem.Click(
                                            transactionId = transactionListItemData.transactionId,
                                        )
                                    )
                                }

                                is TransactionListItemEvent.OnDeleteButtonClick -> {
                                    handleUIEvent(
                                        ViewTransactionScreenUIEvent.OnTransactionListItem.DeleteButtonClick(
                                            transactionId = transactionListItemData.transactionId,
                                        )
                                    )
                                }

                                is TransactionListItemEvent.OnEditButtonClick -> {
                                    handleUIEvent(
                                        ViewTransactionScreenUIEvent.OnTransactionListItem.EditButtonClick(
                                            transactionId = transactionListItemData.transactionId,
                                        )
                                    )
                                }

                                is TransactionListItemEvent.OnLongClick -> {}

                                is TransactionListItemEvent.OnRefundButtonClick -> {}
                            }
                        },
                    )
                }
            }
            item {
                CosmosNavigationBarsAndImeSpacer()
            }
        }
    }
}
