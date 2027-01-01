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

@file:OptIn(ExperimentalMaterial3Api::class)

package com.makeappssimple.abhimanyu.finance.manager.android.common.ui.feature.accounts.accounts.screen

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.makeappssimple.abhimanyu.cosmos.design.system.components.button.CosmosCircularFloatingActionButton
import com.makeappssimple.abhimanyu.cosmos.design.system.components.spacer.CosmosNavigationBarsAndImeSpacer
import com.makeappssimple.abhimanyu.cosmos.design.system.components.spacer.CosmosVerticalSpacer
import com.makeappssimple.abhimanyu.cosmos.design.system.components.spacer.cosmosNavigationBarLandscapeSpacer
import com.makeappssimple.abhimanyu.cosmos.design.system.components.spacer.cosmosNavigationBarsSpacer
import com.makeappssimple.abhimanyu.cosmos.design.system.icons.CosmosIcons
import com.makeappssimple.abhimanyu.cosmos.design.system.resource.CosmosStringResource
import com.makeappssimple.abhimanyu.finance.manager.android.common.presentation.constants.TestTags.SCREEN_ACCOUNTS
import com.makeappssimple.abhimanyu.finance.manager.android.common.presentation.constants.TestTags.SCREEN_CONTENT_ACCOUNTS
import com.makeappssimple.abhimanyu.finance.manager.android.common.presentation.feature.accounts.accounts.bottom_sheet.AccountsScreenBottomSheetType
import com.makeappssimple.abhimanyu.finance.manager.android.common.presentation.feature.accounts.accounts.event.AccountsScreenUIEvent
import com.makeappssimple.abhimanyu.finance.manager.android.common.presentation.feature.accounts.accounts.state.AccountsScreenUIState
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.common.BottomSheetHandler
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.common.state.CommonScreenUIState
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.common.state.rememberCommonScreenUIState
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.component.bottom_sheet.account.AccountsDeleteConfirmationBottomSheet
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.component.bottom_sheet.account.AccountsDeleteConfirmationBottomSheetEvent
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.component.bottom_sheet.account.AccountsMenuBottomSheet
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.component.bottom_sheet.account.AccountsSetAsDefaultConfirmationBottomSheet
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.component.bottom_sheet.account.AccountsSetAsDefaultConfirmationBottomSheetEvent
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.component.bottom_sheet.common.MyConfirmationBottomSheet
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.component.bottom_sheet.common.MyConfirmationBottomSheetData
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.component.bottom_sheet.common.MyConfirmationBottomSheetEvent
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.component.listitem.accounts.AccountsListItemContent
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.component.listitem.accounts.AccountsListItemContentData
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.component.listitem.accounts.AccountsListItemContentEvent
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.component.listitem.accounts.AccountsListItemContentLoadingUI
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.component.listitem.accounts.AccountsListItemHeader
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.component.listitem.accounts.AccountsListItemHeaderData
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.component.listitem.accounts.AccountsListItemHeaderLoadingUI
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.component.scaffold.MyScaffold
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.component.top_app_bar.MyTopAppBar
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.component.total_balance_card.TotalBalanceCard
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.component.total_balance_card.TotalBalanceCardData
import com.makeappssimple.abhimanyu.library.finance.manager.resources.Res
import com.makeappssimple.abhimanyu.library.finance.manager.resources.finance_manager_account_tally_update_failed
import com.makeappssimple.abhimanyu.library.finance.manager.resources.finance_manager_screen_accounts_appbar_title
import com.makeappssimple.abhimanyu.library.finance.manager.resources.finance_manager_screen_accounts_bottom_sheet_archive_message
import com.makeappssimple.abhimanyu.library.finance.manager.resources.finance_manager_screen_accounts_bottom_sheet_archive_negative_button_text
import com.makeappssimple.abhimanyu.library.finance.manager.resources.finance_manager_screen_accounts_bottom_sheet_archive_positive_button_text
import com.makeappssimple.abhimanyu.library.finance.manager.resources.finance_manager_screen_accounts_bottom_sheet_archive_title
import com.makeappssimple.abhimanyu.library.finance.manager.resources.finance_manager_screen_accounts_bottom_sheet_unarchive_message
import com.makeappssimple.abhimanyu.library.finance.manager.resources.finance_manager_screen_accounts_bottom_sheet_unarchive_negative_button_text
import com.makeappssimple.abhimanyu.library.finance.manager.resources.finance_manager_screen_accounts_bottom_sheet_unarchive_positive_button_text
import com.makeappssimple.abhimanyu.library.finance.manager.resources.finance_manager_screen_accounts_bottom_sheet_unarchive_title
import com.makeappssimple.abhimanyu.library.finance.manager.resources.finance_manager_screen_accounts_floating_action_button_content_description
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun AccountsScreenUI(
    uiState: AccountsScreenUIState,
    state: CommonScreenUIState = rememberCommonScreenUIState(),
    handleUIEvent: (uiEvent: AccountsScreenUIEvent) -> Unit = {},
) {
    val tallyFailureMessage = stringResource(
        resource = Res.string.finance_manager_account_tally_update_failed,
    )
    LaunchedEffect(
        key1 = uiState.isTallyUpdateFailed,
    ) {
        if (uiState.isTallyUpdateFailed) {
            state.snackbarHostState.showSnackbar(
                message = tallyFailureMessage,
            )
            handleUIEvent(
                AccountsScreenUIEvent.OnTallyFeedbackShown,
            )
        }
    }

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
                tag = SCREEN_ACCOUNTS,
            )
            .fillMaxSize(),
        sheetContent = {
            when (uiState.screenBottomSheetType) {
                is AccountsScreenBottomSheetType.ArchiveConfirmation -> {
                    MyConfirmationBottomSheet(
                        data = MyConfirmationBottomSheetData(
                            messageStringResource = CosmosStringResource.Id(
                                resource = Res.string.finance_manager_screen_accounts_bottom_sheet_archive_message,
                            ),
                            negativeButtonTextStringResource = CosmosStringResource.Id(
                                resource = Res.string.finance_manager_screen_accounts_bottom_sheet_archive_negative_button_text,
                            ),
                            positiveButtonTextStringResource = CosmosStringResource.Id(
                                resource = Res.string.finance_manager_screen_accounts_bottom_sheet_archive_positive_button_text,
                            ),
                            titleStringResource = CosmosStringResource.Id(
                                resource = Res.string.finance_manager_screen_accounts_bottom_sheet_archive_title,
                            ),
                        ),
                        handleEvent = { event ->
                            when (event) {
                                MyConfirmationBottomSheetEvent.OnNegativeButtonClick -> {
                                    handleUIEvent(AccountsScreenUIEvent.OnAccountsArchiveConfirmationBottomSheet.NegativeButtonClick)
                                }

                                MyConfirmationBottomSheetEvent.OnPositiveButtonClick -> {
                                    handleUIEvent(AccountsScreenUIEvent.OnAccountsArchiveConfirmationBottomSheet.PositiveButtonClick)
                                }
                            }
                        },
                    )
                }

                is AccountsScreenBottomSheetType.DeleteConfirmation -> {
                    AccountsDeleteConfirmationBottomSheet(
                        handleEvent = { event ->
                            when (event) {
                                AccountsDeleteConfirmationBottomSheetEvent.OnNegativeButtonClick -> {
                                    handleUIEvent(AccountsScreenUIEvent.OnAccountsDeleteConfirmationBottomSheet.NegativeButtonClick)
                                }

                                AccountsDeleteConfirmationBottomSheetEvent.OnPositiveButtonClick -> {
                                    handleUIEvent(AccountsScreenUIEvent.OnAccountsDeleteConfirmationBottomSheet.PositiveButtonClick)
                                }
                            }
                        },
                    )
                }

                is AccountsScreenBottomSheetType.None -> {
                    CosmosVerticalSpacer()
                }

                is AccountsScreenBottomSheetType.SetAsDefaultConfirmation -> {
                    AccountsSetAsDefaultConfirmationBottomSheet(
                        handleEvent = { event ->
                            when (event) {
                                AccountsSetAsDefaultConfirmationBottomSheetEvent.OnNegativeButtonClick -> {
                                    handleUIEvent(AccountsScreenUIEvent.OnAccountsSetAsDefaultConfirmationBottomSheet.NegativeButtonClick)
                                }

                                AccountsSetAsDefaultConfirmationBottomSheetEvent.OnPositiveButtonClick -> {
                                    handleUIEvent(AccountsScreenUIEvent.OnAccountsSetAsDefaultConfirmationBottomSheet.PositiveButtonClick)
                                }
                            }
                        },
                    )
                }

                is AccountsScreenBottomSheetType.UnarchiveConfirmation -> {
                    MyConfirmationBottomSheet(
                        data = MyConfirmationBottomSheetData(
                            messageStringResource = CosmosStringResource.Id(
                                resource = Res.string.finance_manager_screen_accounts_bottom_sheet_unarchive_message,
                            ),
                            negativeButtonTextStringResource = CosmosStringResource.Id(
                                resource = Res.string.finance_manager_screen_accounts_bottom_sheet_unarchive_negative_button_text,
                            ),
                            positiveButtonTextStringResource = CosmosStringResource.Id(
                                resource = Res.string.finance_manager_screen_accounts_bottom_sheet_unarchive_positive_button_text,
                            ),
                            titleStringResource = CosmosStringResource.Id(
                                resource = Res.string.finance_manager_screen_accounts_bottom_sheet_unarchive_title,
                            ),
                        ),
                        handleEvent = { event ->
                            when (event) {
                                MyConfirmationBottomSheetEvent.OnNegativeButtonClick -> {
                                    handleUIEvent(AccountsScreenUIEvent.OnAccountsUnarchiveConfirmationBottomSheet.NegativeButtonClick)
                                }

                                MyConfirmationBottomSheetEvent.OnPositiveButtonClick -> {
                                    handleUIEvent(AccountsScreenUIEvent.OnAccountsUnarchiveConfirmationBottomSheet.PositiveButtonClick)
                                }
                            }
                        },
                    )
                }

                is AccountsScreenBottomSheetType.Menu -> {
                    val bottomSheetData = uiState.screenBottomSheetType

                    AccountsMenuBottomSheet(
                        isArchiveVisible = bottomSheetData.isArchiveVisible,
                        isDeleteVisible = bottomSheetData.isDeleteVisible,
                        isEditVisible = bottomSheetData.isEditVisible,
                        isMarkTalliedVisible = bottomSheetData.isMarkTalliedVisible,
                        isSetAsDefaultVisible = bottomSheetData.isSetAsDefaultVisible,
                        isUnarchiveVisible = bottomSheetData.isUnarchiveVisible,
                        onArchiveClick = {
                            handleUIEvent(
                                AccountsScreenUIEvent.OnAccountsMenuBottomSheet.ArchiveButtonClick(
                                    accountId = bottomSheetData.accountId,
                                )
                            )
                        },
                        onDeleteClick = {
                            handleUIEvent(
                                AccountsScreenUIEvent.OnAccountsMenuBottomSheet.DeleteButtonClick(
                                    accountId = bottomSheetData.accountId,
                                )
                            )
                        },
                        onEditClick = {
                            handleUIEvent(
                                AccountsScreenUIEvent.OnAccountsMenuBottomSheet.EditButtonClick(
                                    accountId = bottomSheetData.accountId,
                                )
                            )
                        },
                        onMarkTalliedClick = {
                            handleUIEvent(
                                AccountsScreenUIEvent.OnAccountsMenuBottomSheet.MarkTalliedButtonClick(
                                    accountId = bottomSheetData.accountId,
                                ),
                            )
                        },
                        onSetAsDefaultClick = {
                            handleUIEvent(
                                AccountsScreenUIEvent.OnAccountsMenuBottomSheet.SetAsDefaultButtonClick(
                                    accountId = bottomSheetData.accountId,
                                )
                            )
                        },
                        onUnarchiveClick = {
                            handleUIEvent(
                                AccountsScreenUIEvent.OnAccountsMenuBottomSheet.UnarchiveButtonClick(
                                    accountId = bottomSheetData.accountId,
                                )
                            )
                        },
                    )
                }
            }
        },
        sheetState = state.modalBottomSheetState,
        snackbarHostState = state.snackbarHostState,
        topBar = {
            MyTopAppBar(
                titleTextStringResourceId = Res.string.finance_manager_screen_accounts_appbar_title,
                onNavigationButtonClick = {
                    handleUIEvent(AccountsScreenUIEvent.OnTopAppBarNavigationButtonClick)
                },
            )
        },
        floatingActionButton = {
            CosmosCircularFloatingActionButton(
                modifier = Modifier
                    .cosmosNavigationBarsSpacer(),
                iconResource = CosmosIcons.Add,
                contentDescriptionStringResource = CosmosStringResource.Id(
                    resource = Res.string.finance_manager_screen_accounts_floating_action_button_content_description,
                ),
                onClick = {
                    handleUIEvent(AccountsScreenUIEvent.OnFloatingActionButtonClick)
                },
            )
        },
        onClick = state.focusManager::clearFocus,
        isModalBottomSheetVisible = uiState.isBottomSheetVisible,
        isBackHandlerEnabled = uiState.screenBottomSheetType != AccountsScreenBottomSheetType.None,
        coroutineScope = state.coroutineScope,
        onBottomSheetDismiss = {
            handleUIEvent(AccountsScreenUIEvent.OnNavigationBackButtonClick)
        },
    ) {
        LazyColumn(
            modifier = Modifier
                .testTag(
                    tag = SCREEN_CONTENT_ACCOUNTS,
                )
                .cosmosNavigationBarLandscapeSpacer(),
            contentPadding = PaddingValues(
                bottom = 80.dp,
            ),
        ) {
            item {
                TotalBalanceCard(
                    data = TotalBalanceCardData(
                        isBalanceVisible = true,
                        isLoading = uiState.isLoading,
                        totalBalanceAmount = uiState.accountsTotalBalanceAmountValue,
                        totalMinimumBalanceAmount = uiState.allAccountsTotalMinimumBalanceAmountValue,
                    ),
                )
            }
            accountsList(
                uiState = uiState,
                handleUIEvent = handleUIEvent,
            )
            item {
                CosmosNavigationBarsAndImeSpacer()
            }
        }
    }
}

private fun LazyListScope.accountsList(
    uiState: AccountsScreenUIState,
    handleUIEvent: (uiEvent: AccountsScreenUIEvent) -> Unit,
) {
    if (uiState.isLoading) {
        accountsListLoadingUI()
    } else {
        accountsListUI(
            uiState = uiState,
            handleUIEvent = handleUIEvent,
        )
    }
}

private fun LazyListScope.accountsListLoadingUI() {
    repeat(
        times = 3,
    ) {
        item {
            AccountsListItemHeaderLoadingUI()
        }
        repeat(
            times = 5,
        ) {
            item {
                AccountsListItemContentLoadingUI()
            }
        }
        item {
            CosmosVerticalSpacer(
                height = 16.dp,
            )
        }
    }
}

private fun LazyListScope.accountsListUI(
    uiState: AccountsScreenUIState,
    handleUIEvent: (uiEvent: AccountsScreenUIEvent) -> Unit,
) {
    itemsIndexed(
        items = uiState.accountsListItemDataList,
        key = { _, listItem ->
            listItem.hashCode()
        },
    ) { _, listItem ->
        when (listItem) {
            is AccountsListItemContentData -> {
                AccountsListItemContent(
                    data = listItem,
                    handleEvent = { event ->
                        when (event) {
                            is AccountsListItemContentEvent.OnClick -> {
                                handleUIEvent(
                                    AccountsScreenUIEvent.OnAccountsListItemContent.Click(
                                        isArchiveEnabled = listItem.isArchiveEnabled,
                                        isArchived = listItem.isArchived,
                                        isDeleteEnabled = listItem.isDeleteEnabled,
                                        isDefault = listItem.isDefault,
                                        isMarkTalliedEnabled = listItem.isMarkTalliedEnabled,
                                        accountId = listItem.accountId,
                                    )
                                )
                            }
                        }
                    },
                )
            }

            is AccountsListItemHeaderData -> {
                AccountsListItemHeader(
                    data = listItem,
                )
            }
        }
    }
}
