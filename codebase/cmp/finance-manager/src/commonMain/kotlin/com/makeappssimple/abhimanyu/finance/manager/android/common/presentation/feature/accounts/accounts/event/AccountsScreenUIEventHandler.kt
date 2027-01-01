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

package com.makeappssimple.abhimanyu.finance.manager.android.common.presentation.feature.accounts.accounts.event

import com.makeappssimple.abhimanyu.finance.manager.android.common.presentation.feature.accounts.accounts.bottom_sheet.AccountsScreenBottomSheetType
import com.makeappssimple.abhimanyu.finance.manager.android.common.presentation.feature.accounts.accounts.state.AccountsScreenUIStateEvents
import com.makeappssimple.abhimanyu.finance.manager.android.common.presentation.ui.base.ScreenUIEventHandler

internal class AccountsScreenUIEventHandler internal constructor(
    private val uiStateEvents: AccountsScreenUIStateEvents,
) : ScreenUIEventHandler<AccountsScreenUIEvent> {
    override fun handleUIEvent(
        uiEvent: AccountsScreenUIEvent,
    ) {
        when (uiEvent) {
            is AccountsScreenUIEvent.OnAccountsArchiveConfirmationBottomSheet.NegativeButtonClick -> {
                uiStateEvents.resetScreenBottomSheetType()
                uiStateEvents.updateClickedItemId(null)
            }

            is AccountsScreenUIEvent.OnAccountsArchiveConfirmationBottomSheet.PositiveButtonClick -> {
                uiStateEvents.resetScreenBottomSheetType()
                uiStateEvents.archiveAccount()
            }

            is AccountsScreenUIEvent.OnAccountsDeleteConfirmationBottomSheet.NegativeButtonClick -> {
                uiStateEvents.resetScreenBottomSheetType()
                uiStateEvents.updateClickedItemId(null)
            }

            is AccountsScreenUIEvent.OnAccountsDeleteConfirmationBottomSheet.PositiveButtonClick -> {
                uiStateEvents.resetScreenBottomSheetType()
                uiStateEvents.deleteAccount()
            }

            is AccountsScreenUIEvent.OnAccountsMenuBottomSheet.ArchiveButtonClick -> {
                uiStateEvents.updateScreenBottomSheetType(
                    AccountsScreenBottomSheetType.ArchiveConfirmation
                )
            }

            is AccountsScreenUIEvent.OnAccountsMenuBottomSheet.DeleteButtonClick -> {
                uiStateEvents.updateScreenBottomSheetType(
                    AccountsScreenBottomSheetType.DeleteConfirmation
                )
            }

            is AccountsScreenUIEvent.OnAccountsMenuBottomSheet.EditButtonClick -> {
                uiStateEvents.resetScreenBottomSheetType()
                uiStateEvents.navigateToEditAccountScreen(uiEvent.accountId)
            }

            is AccountsScreenUIEvent.OnAccountsMenuBottomSheet.MarkTalliedButtonClick -> {
                uiStateEvents.markAccountTallied(
                    uiEvent.accountId,
                )
            }

            is AccountsScreenUIEvent.OnTallyFeedbackShown -> {
                uiStateEvents.clearTallyFeedback()
            }

            is AccountsScreenUIEvent.OnAccountsMenuBottomSheet.SetAsDefaultButtonClick -> {
                uiStateEvents.updateScreenBottomSheetType(
                    AccountsScreenBottomSheetType.SetAsDefaultConfirmation
                )
            }

            is AccountsScreenUIEvent.OnAccountsMenuBottomSheet.UnarchiveButtonClick -> {
                uiStateEvents.updateScreenBottomSheetType(
                    AccountsScreenBottomSheetType.UnarchiveConfirmation
                )
            }

            is AccountsScreenUIEvent.OnAccountsSetAsDefaultConfirmationBottomSheet.NegativeButtonClick -> {
                uiStateEvents.resetScreenBottomSheetType()
                uiStateEvents.updateClickedItemId(null)
            }

            is AccountsScreenUIEvent.OnAccountsSetAsDefaultConfirmationBottomSheet.PositiveButtonClick -> {
                uiStateEvents.resetScreenBottomSheetType()
                uiStateEvents.updateDefaultAccountIdInDataStore()
            }

            is AccountsScreenUIEvent.OnAccountsUnarchiveConfirmationBottomSheet.NegativeButtonClick -> {
                uiStateEvents.resetScreenBottomSheetType()
                uiStateEvents.updateClickedItemId(null)
            }

            is AccountsScreenUIEvent.OnAccountsUnarchiveConfirmationBottomSheet.PositiveButtonClick -> {
                uiStateEvents.resetScreenBottomSheetType()
                uiStateEvents.unarchiveAccount()
            }

            is AccountsScreenUIEvent.OnAccountsListItemContent.Click -> {
                uiEvent.accountId?.let { accountId ->
                    uiStateEvents.updateClickedItemId(accountId)
                    uiStateEvents.updateScreenBottomSheetType(
                        AccountsScreenBottomSheetType.Menu(
                            isArchiveVisible = uiEvent.isArchiveEnabled,
                            isDeleteVisible = uiEvent.isDeleteEnabled,
                            isEditVisible = true,
                            isMarkTalliedVisible = uiEvent.isMarkTalliedEnabled,
                            isSetAsDefaultVisible = !uiEvent.isDefault && !uiEvent.isArchived,
                            isUnarchiveVisible = uiEvent.isArchived,
                            accountId = accountId,
                        )
                    )
                }
            }

            is AccountsScreenUIEvent.OnFloatingActionButtonClick -> {
                uiStateEvents.navigateToAddAccountScreen()
            }

            is AccountsScreenUIEvent.OnNavigationBackButtonClick -> {
                uiStateEvents.resetScreenBottomSheetType()
            }

            is AccountsScreenUIEvent.OnTopAppBarNavigationButtonClick -> {
                uiStateEvents.navigateUp()
            }
        }
    }
}
