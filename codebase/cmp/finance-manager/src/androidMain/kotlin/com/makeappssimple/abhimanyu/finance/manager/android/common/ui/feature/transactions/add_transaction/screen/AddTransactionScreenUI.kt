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

package com.makeappssimple.abhimanyu.finance.manager.android.common.ui.feature.transactions.add_transaction.screen

import com.makeappssimple.abhimanyu.library.finance.manager.resources.finance_manager_screen_add_or_edit_transaction_category
import com.makeappssimple.abhimanyu.library.finance.manager.resources.finance_manager_screen_add_or_edit_transaction_clear_amount
import com.makeappssimple.abhimanyu.library.finance.manager.resources.finance_manager_screen_add_or_edit_transaction_clear_title
import com.makeappssimple.abhimanyu.library.finance.manager.resources.finance_manager_screen_add_or_edit_transaction_title
import com.makeappssimple.abhimanyu.library.finance.manager.resources.finance_manager_screen_add_or_edit_transaction_transaction_date
import com.makeappssimple.abhimanyu.library.finance.manager.resources.finance_manager_screen_add_or_edit_transaction_transaction_time
import org.jetbrains.compose.resources.stringResource
import com.makeappssimple.abhimanyu.library.finance.manager.resources.Res
import com.makeappssimple.abhimanyu.library.finance.manager.resources.finance_manager_screen_add_or_edit_transaction_amount
import com.makeappssimple.abhimanyu.library.finance.manager.resources.finance_manager_screen_add_or_edit_transaction_add_transaction_failed
import com.makeappssimple.abhimanyu.library.finance.manager.resources.finance_manager_screen_add_or_edit_transaction_add_transaction_successful
import com.makeappssimple.abhimanyu.library.finance.manager.resources.finance_manager_screen_add_or_edit_transaction_amount_error_text
import com.makeappssimple.abhimanyu.library.finance.manager.resources.finance_manager_screen_add_transaction_appbar_title
import com.makeappssimple.abhimanyu.library.finance.manager.resources.finance_manager_screen_add_transaction_floating_action_button_content_description
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.SnackbarResult
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.makeappssimple.abhimanyu.core.kotlin.extensions.isNotNull
import com.makeappssimple.abhimanyu.core.kotlin.extensions.isNotNullOrBlank
import com.makeappssimple.abhimanyu.cosmos.design.system.components.date_picker.CosmosDatePicker
import com.makeappssimple.abhimanyu.cosmos.design.system.components.date_picker.CosmosDatePickerData
import com.makeappssimple.abhimanyu.cosmos.design.system.components.date_picker.CosmosDatePickerEvent
import com.makeappssimple.abhimanyu.cosmos.design.system.components.save_button.CosmosSaveButton
import com.makeappssimple.abhimanyu.cosmos.design.system.components.save_button.CosmosSaveButtonData
import com.makeappssimple.abhimanyu.cosmos.design.system.components.save_button.CosmosSaveButtonEvent
import com.makeappssimple.abhimanyu.cosmos.design.system.components.spacer.CosmosNavigationBarsAndImeSpacer
import com.makeappssimple.abhimanyu.cosmos.design.system.components.spacer.CosmosVerticalSpacer
import com.makeappssimple.abhimanyu.cosmos.design.system.components.spacer.cosmosNavigationBarLandscapeSpacer
import com.makeappssimple.abhimanyu.cosmos.design.system.components.text.CosmosText
import com.makeappssimple.abhimanyu.cosmos.design.system.components.text_field.CosmosReadOnlyTextFieldData
import com.makeappssimple.abhimanyu.cosmos.design.system.components.text_field.CosmosReadOnlyTextFieldEvent
import com.makeappssimple.abhimanyu.cosmos.design.system.components.text_field.MyOutlinedTextFieldDataV2
import com.makeappssimple.abhimanyu.cosmos.design.system.components.text_field.MyOutlinedTextFieldEventV2
import com.makeappssimple.abhimanyu.cosmos.design.system.components.text_field.MyOutlinedTextFieldV2
import com.makeappssimple.abhimanyu.cosmos.design.system.components.text_field.MyReadOnlyTextField
import com.makeappssimple.abhimanyu.cosmos.design.system.components.time_picker.CosmosTimePicker
import com.makeappssimple.abhimanyu.cosmos.design.system.components.time_picker.CosmosTimePickerData
import com.makeappssimple.abhimanyu.cosmos.design.system.components.time_picker.CosmosTimePickerEvent
import com.makeappssimple.abhimanyu.cosmos.design.system.resource.CosmosStringResource
import com.makeappssimple.abhimanyu.cosmos.design.system.resource.text
import com.makeappssimple.abhimanyu.cosmos.design.system.theme.CosmosAppTheme
import com.makeappssimple.abhimanyu.finance.manager.android.common.presentation.constants.TestTags.SCREEN_ADD_OR_EDIT_TRANSACTION
import com.makeappssimple.abhimanyu.finance.manager.android.common.presentation.constants.TestTags.SCREEN_CONTENT_ADD_OR_EDIT_TRANSACTION
import com.makeappssimple.abhimanyu.finance.manager.android.common.presentation.feature.transactions.add_transaction.bottom_sheet.AddTransactionScreenBottomSheetType
import com.makeappssimple.abhimanyu.finance.manager.android.common.presentation.feature.transactions.add_transaction.event.AddTransactionScreenUIEvent
import com.makeappssimple.abhimanyu.finance.manager.android.common.presentation.feature.transactions.add_transaction.snackbar.AddTransactionScreenSnackbarType
import com.makeappssimple.abhimanyu.finance.manager.android.common.presentation.feature.transactions.add_transaction.state.AddTransactionScreenUIState
import com.makeappssimple.abhimanyu.finance.manager.android.common.presentation.feature.transactions.add_transaction.state.stringResourceId
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.common.AmountInputTransformation
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.common.AmountOutputTransformation
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.common.BottomSheetHandler
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.common.state.CommonScreenUIState
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.common.state.rememberCommonScreenUIState
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.component.bottom_sheet.account.SelectAccountBottomSheet
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.component.bottom_sheet.account.SelectAccountBottomSheetData
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.component.bottom_sheet.account.SelectAccountBottomSheetEvent
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.component.bottom_sheet.category.SelectCategoryBottomSheet
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.component.bottom_sheet.category.SelectCategoryBottomSheetData
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.component.bottom_sheet.category.SelectCategoryBottomSheetEvent
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.component.scaffold.MyScaffold
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.component.selection_group.MyHorizontalScrollingRadioGroup
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.component.selection_group.MyHorizontalScrollingRadioGroupData
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.component.selection_group.MyHorizontalScrollingRadioGroupEvent
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.component.selection_group.MyHorizontalScrollingSelectionGroup
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.component.selection_group.MyHorizontalScrollingSelectionGroupData
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.component.selection_group.MyHorizontalScrollingSelectionGroupEvent
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.component.top_app_bar.MyTopAppBar
import com.makeappssimple.abhimanyu.library.finance.manager.android.R
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
internal fun AddTransactionScreenUI(
    uiState: AddTransactionScreenUIState,
    state: CommonScreenUIState = rememberCommonScreenUIState(),
    handleUIEvent: (uiEvent: AddTransactionScreenUIEvent) -> Unit = {},
) {
    val clearFocus = {
        state.focusManager.clearFocus()
    }
    val addTransactionFailedSnackbarText =
        CosmosStringResource.Id(
            resource = Res.string.finance_manager_screen_add_or_edit_transaction_add_transaction_failed,
        ).text
    val addTransactionSuccessfulSnackbarText =
        CosmosStringResource.Id(
            resource = Res.string.finance_manager_screen_add_or_edit_transaction_add_transaction_successful,
        ).text

    if (!uiState.isLoading) {
        LaunchedEffect(
            key1 = Unit,
        ) {
            delay(
                timeMillis = 300,
            ) // Source - https://stackoverflow.com/a/72783456/9636037
            state.focusRequester.requestFocus()
        }
    }

    LaunchedEffect(
        key1 = uiState.screenSnackbarType,
        key2 = handleUIEvent,
    ) {
        when (uiState.screenSnackbarType) {
            AddTransactionScreenSnackbarType.AddTransactionFailed -> {
                launch {
                    val result = state.snackbarHostState.showSnackbar(
                        message = addTransactionFailedSnackbarText,
                    )
                    when (result) {
                        SnackbarResult.ActionPerformed -> {}
                        SnackbarResult.Dismissed -> {
                            handleUIEvent(AddTransactionScreenUIEvent.OnSnackbarDismissed)
                        }
                    }
                }
            }

            AddTransactionScreenSnackbarType.AddTransactionSuccessful -> {
                launch {
                    val result = state.snackbarHostState.showSnackbar(
                        message = addTransactionSuccessfulSnackbarText,
                    )
                    when (result) {
                        SnackbarResult.ActionPerformed -> {}
                        SnackbarResult.Dismissed -> {
                            handleUIEvent(AddTransactionScreenUIEvent.OnSnackbarDismissed)
                        }
                    }
                }
            }

            AddTransactionScreenSnackbarType.None -> {}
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
                tag = SCREEN_ADD_OR_EDIT_TRANSACTION,
            )
            .fillMaxSize(),
        sheetContent = {
            when (uiState.screenBottomSheetType) {
                is AddTransactionScreenBottomSheetType.None -> {
                    CosmosVerticalSpacer()
                }

                is AddTransactionScreenBottomSheetType.SelectCategory -> {
                    SelectCategoryBottomSheet(
                        data = SelectCategoryBottomSheetData(
                            filteredCategories = uiState.filteredCategories,
                            selectedCategoryId = uiState.category?.id,
                        ),
                        handleEvent = { event ->
                            when (event) {
                                is SelectCategoryBottomSheetEvent.ResetBottomSheetType -> {
                                    handleUIEvent(AddTransactionScreenUIEvent.OnBottomSheetDismissed)
                                }

                                is SelectCategoryBottomSheetEvent.UpdateCategory -> {
                                    handleUIEvent(
                                        AddTransactionScreenUIEvent.OnCategoryUpdated(
                                            updatedCategory = event.updatedCategory,
                                        )
                                    )
                                }
                            }
                        },
                    )
                }

                is AddTransactionScreenBottomSheetType.SelectAccountFrom -> {
                    SelectAccountBottomSheet(
                        data = SelectAccountBottomSheetData(
                            accounts = uiState.accounts,
                            selectedAccountId = uiState.accountFrom?.id,
                        ),
                        handleEvent = { event ->
                            when (event) {
                                is SelectAccountBottomSheetEvent.ResetBottomSheetType -> {
                                    handleUIEvent(AddTransactionScreenUIEvent.OnBottomSheetDismissed)
                                }

                                is SelectAccountBottomSheetEvent.UpdateAccount -> {
                                    handleUIEvent(
                                        AddTransactionScreenUIEvent.OnAccountFromUpdated(
                                            updatedAccountFrom = event.updatedAccount,
                                        )
                                    )
                                }
                            }
                        },
                    )
                }

                is AddTransactionScreenBottomSheetType.SelectAccountTo -> {
                    SelectAccountBottomSheet(
                        data = SelectAccountBottomSheetData(
                            accounts = uiState.accounts,
                            selectedAccountId = uiState.accountTo?.id,
                        ),
                        handleEvent = { event ->
                            when (event) {
                                is SelectAccountBottomSheetEvent.ResetBottomSheetType -> {
                                    handleUIEvent(AddTransactionScreenUIEvent.OnBottomSheetDismissed)
                                }

                                is SelectAccountBottomSheetEvent.UpdateAccount -> {
                                    handleUIEvent(
                                        AddTransactionScreenUIEvent.OnAccountToUpdated(
                                            updatedAccountTo = event.updatedAccount,
                                        )
                                    )
                                }
                            }
                        },
                    )
                }
            }
        },
        sheetState = state.modalBottomSheetState,
        snackbarHostState = state.snackbarHostState,
        topBar = {
            MyTopAppBar(
                titleTextStringResourceId = Res.string.finance_manager_screen_add_transaction_appbar_title,
                onNavigationButtonClick = {
                    handleUIEvent(AddTransactionScreenUIEvent.OnTopAppBarNavigationButtonClick)
                },
            )
        },
        onClick = state.focusManager::clearFocus,
        isModalBottomSheetVisible = uiState.isBottomSheetVisible,
        isBackHandlerEnabled = uiState.screenBottomSheetType != AddTransactionScreenBottomSheetType.None,
        coroutineScope = state.coroutineScope,
        onBottomSheetDismiss = {
            handleUIEvent(AddTransactionScreenUIEvent.OnNavigationBackButtonClick)
        },
    ) {
        CosmosDatePicker(
            data = CosmosDatePickerData(
                isVisible = uiState.isTransactionDatePickerDialogVisible,
                endLocalDate = uiState.currentLocalDate,
                selectedLocalDate = uiState.transactionDate,
            ),
            handleEvent = { event ->
                when (event) {
                    is CosmosDatePickerEvent.OnNegativeButtonClick -> {
                        handleUIEvent(AddTransactionScreenUIEvent.OnTransactionDatePickerDismissed)
                    }

                    is CosmosDatePickerEvent.OnPositiveButtonClick -> {
                        handleUIEvent(
                            AddTransactionScreenUIEvent.OnTransactionDateUpdated(
                                updatedTransactionDate = event.selectedDate,
                            )
                        )
                    }
                }
            },
        )
        CosmosTimePicker(
            data = CosmosTimePickerData(
                isVisible = uiState.isTransactionTimePickerDialogVisible,
                selectedLocalDate = uiState.transactionTime,
            ),
            handleEvent = { event ->
                when (event) {
                    is CosmosTimePickerEvent.OnNegativeButtonClick -> {
                        handleUIEvent(AddTransactionScreenUIEvent.OnTransactionTimePickerDismissed)
                    }

                    is CosmosTimePickerEvent.OnPositiveButtonClick -> {
                        handleUIEvent(
                            AddTransactionScreenUIEvent.OnTransactionTimeUpdated(
                                updatedTransactionTime = event.selectedTime,
                            )
                        )
                    }
                }
            },
        )
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .testTag(
                    tag = SCREEN_CONTENT_ADD_OR_EDIT_TRANSACTION,
                )
                .fillMaxSize()
                .cosmosNavigationBarLandscapeSpacer()
                .verticalScroll(
                    state = rememberScrollState(),
                ),
        ) {
            AnimatedVisibility(
                visible = uiState.uiVisibilityState.isTransactionTypesRadioGroupVisible,
            ) {
                MyHorizontalScrollingRadioGroup(
                    modifier = Modifier
                        .padding(
                            horizontal = 16.dp,
                        ),
                    data = MyHorizontalScrollingRadioGroupData(
                        isLoading = uiState.isLoading,
                        loadingItemSize = 5,
                        items = uiState.transactionTypesForNewTransactionChipUIData,
                        selectedItemIndex = uiState.selectedTransactionTypeIndex,
                    ),
                    handleEvent = { event ->
                        when (event) {
                            is MyHorizontalScrollingRadioGroupEvent.OnSelectionChange -> {
                                handleUIEvent(
                                    AddTransactionScreenUIEvent.OnSelectedTransactionTypeIndexUpdated(
                                        updatedSelectedTransactionTypeIndex = event.index,
                                    )
                                )
                            }
                        }
                    },
                )
            }
            MyOutlinedTextFieldV2(
                modifier = Modifier
                    .fillMaxWidth()
                    .focusRequester(
                        focusRequester = state.focusRequester,
                    )
                    .padding(
                        horizontal = 16.dp,
                        vertical = 4.dp,
                    ),
                data = MyOutlinedTextFieldDataV2(
                    isLoading = uiState.isLoading,
                    textFieldState = uiState.amountTextFieldState,
                    labelStringResource = CosmosStringResource.Text(stringResource(resource = Res.string.finance_manager_screen_add_or_edit_transaction_amount)),
                    trailingIconContentDescriptionStringResource = CosmosStringResource.Text(stringResource(resource = Res.string.finance_manager_screen_add_or_edit_transaction_clear_amount)),
                    supportingText = if (uiState.amountErrorText.isNotNullOrBlank()) {
                        {
                            AnimatedVisibility(
                                visible = uiState.amountErrorText.isNotNullOrBlank(),
                            ) {
                                CosmosText(
                                    stringResource = CosmosStringResource.Id(
            resource = Res.string.finance_manager_screen_add_or_edit_transaction_amount_error_text,
            args = listOf(
                                                uiState.amountErrorText,
        ),
                                    ),
                                    style = CosmosAppTheme.typography.bodySmall.copy(
                                        color = CosmosAppTheme.colorScheme.error,
                                    ),
                                )
                            }
                        }
                    } else {
                        null
                    },
                    isError = uiState.amountErrorText.isNotNull(),
                    inputTransformation = AmountInputTransformation(),
                    outputTransformation = AmountOutputTransformation(),
                    keyboardActions = {
                        clearFocus()
                    },
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.NumberPassword,
                        imeAction = ImeAction.Done,
                    ),
                ),
                handleEvent = { event ->
                    when (event) {
                        is MyOutlinedTextFieldEventV2.OnClickTrailingIcon -> {
                            handleUIEvent(AddTransactionScreenUIEvent.OnClearAmountButtonClick)
                        }
                    }
                },
            )
            AnimatedVisibility(
                visible = uiState.uiVisibilityState.isCategoryTextFieldVisible,
            ) {
                MyReadOnlyTextField(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(
                            horizontal = 16.dp,
                            vertical = 4.dp,
                        ),
                    data = CosmosReadOnlyTextFieldData(
                        isLoading = uiState.isLoading,
                        value = uiState.category?.title.orEmpty(),
                        labelStringResource = CosmosStringResource.Text(stringResource(resource = Res.string.finance_manager_screen_add_or_edit_transaction_category)),
                    ),
                    handleEvent = { event ->
                        when (event) {
                            is CosmosReadOnlyTextFieldEvent.OnClick -> {
                                clearFocus()
                                handleUIEvent(AddTransactionScreenUIEvent.OnCategoryTextFieldClick)
                            }
                        }
                    },
                )
            }
            AnimatedVisibility(
                visible = uiState.uiVisibilityState.isTitleTextFieldVisible,
            ) {
                MyOutlinedTextFieldV2(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(
                            horizontal = 16.dp,
                            vertical = 4.dp,
                        ),
                    data = MyOutlinedTextFieldDataV2(
                        isLoading = uiState.isLoading,
                        textFieldState = uiState.titleTextFieldState,
                        labelStringResource = CosmosStringResource.Text(stringResource(resource = Res.string.finance_manager_screen_add_or_edit_transaction_title)),
                        trailingIconContentDescriptionStringResource = CosmosStringResource.Text(stringResource(resource = Res.string.finance_manager_screen_add_or_edit_transaction_clear_title)),
                        keyboardActions = {
                            clearFocus()
                        },
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Text,
                            imeAction = ImeAction.Done,
                        ),
                    ),
                    handleEvent = { event ->
                        when (event) {
                            is MyOutlinedTextFieldEventV2.OnClickTrailingIcon -> {
                                handleUIEvent(AddTransactionScreenUIEvent.OnClearTitleButtonClick)
                            }
                        }
                    },
                )
            }
            AnimatedVisibility(
                visible = uiState.uiVisibilityState.isTitleSuggestionsVisible,
            ) {
                MyHorizontalScrollingSelectionGroup(
                    modifier = Modifier
                        .padding(
                            start = 16.dp,
                            end = 16.dp,
                            bottom = 4.dp,
                        ),
                    data = MyHorizontalScrollingSelectionGroupData(
                        isLoading = uiState.isLoading,
                        items = uiState.titleSuggestionsChipUIData,
                    ),
                    handleEvent = { event ->
                        when (event) {
                            is MyHorizontalScrollingSelectionGroupEvent.OnSelectionChange -> {
                                clearFocus()
                                handleUIEvent(
                                    AddTransactionScreenUIEvent.OnTitleUpdated(
                                        updatedTitle = uiState.titleSuggestions[event.index],
                                    ),
                                )
                            }
                        }
                    },
                )
            }
            AnimatedVisibility(
                visible = uiState.uiVisibilityState.isTransactionForRadioGroupVisible,
            ) {
                MyHorizontalScrollingRadioGroup(
                    modifier = Modifier
                        .padding(
                            start = 16.dp,
                            top = 4.dp,
                            end = 16.dp,
                        ),
                    data = MyHorizontalScrollingRadioGroupData(
                        isLoading = uiState.isLoading,
                        loadingItemSize = 5,
                        items = uiState.transactionForValuesChipUIData,
                        selectedItemIndex = uiState.selectedTransactionForIndex,
                    ),
                    handleEvent = { event ->
                        when (event) {
                            is MyHorizontalScrollingRadioGroupEvent.OnSelectionChange -> {
                                clearFocus()
                                handleUIEvent(
                                    AddTransactionScreenUIEvent.OnSelectedTransactionForIndexUpdated(
                                        updatedSelectedTransactionForIndex = event.index,
                                    )
                                )
                            }
                        }
                    },
                )
            }
            AnimatedVisibility(
                visible = uiState.uiVisibilityState.isAccountFromTextFieldVisible,
            ) {
                MyReadOnlyTextField(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(
                            horizontal = 16.dp,
                            vertical = 4.dp,
                        ),
                    data = CosmosReadOnlyTextFieldData(
                        isLoading = uiState.isLoading,
                        value = uiState.accountFrom?.name.orEmpty(),
                        labelStringResource = CosmosStringResource.Id(
                            resource = uiState.accountFromText.stringResourceId,
                        ),
                    ),
                    handleEvent = { event ->
                        when (event) {
                            is CosmosReadOnlyTextFieldEvent.OnClick -> {
                                clearFocus()
                                handleUIEvent(AddTransactionScreenUIEvent.OnAccountFromTextFieldClick)
                            }
                        }
                    },
                )
            }
            AnimatedVisibility(
                visible = uiState.uiVisibilityState.isAccountToTextFieldVisible,
            ) {
                MyReadOnlyTextField(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(
                            horizontal = 16.dp,
                            vertical = 4.dp,
                        ),
                    data = CosmosReadOnlyTextFieldData(
                        isLoading = uiState.isLoading,
                        value = uiState.accountTo?.name.orEmpty(),
                        labelStringResource = CosmosStringResource.Id(
                            resource = uiState.accountToText.stringResourceId,
                        ),
                    ),
                    handleEvent = { event ->
                        when (event) {
                            is CosmosReadOnlyTextFieldEvent.OnClick -> {
                                clearFocus()
                                handleUIEvent(AddTransactionScreenUIEvent.OnAccountToTextFieldClick)
                            }
                        }
                    },
                )
            }
            MyReadOnlyTextField(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        horizontal = 16.dp,
                        vertical = 4.dp,
                    ),
                data = CosmosReadOnlyTextFieldData(
                    isLoading = uiState.isLoading,
                    value = uiState.transactionDate.formattedDate(),
                    labelStringResource = CosmosStringResource.Text(stringResource(resource = Res.string.finance_manager_screen_add_or_edit_transaction_transaction_date)),
                ),
                handleEvent = { event ->
                    when (event) {
                        is CosmosReadOnlyTextFieldEvent.OnClick -> {
                            clearFocus()
                            handleUIEvent(AddTransactionScreenUIEvent.OnTransactionDateTextFieldClick)
                        }
                    }
                },
            )
            MyReadOnlyTextField(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        horizontal = 16.dp,
                        vertical = 4.dp,
                    ),
                data = CosmosReadOnlyTextFieldData(
                    isLoading = uiState.isLoading,
                    value = uiState.transactionTime.formattedTime(),
                    labelStringResource = CosmosStringResource.Text(stringResource(resource = Res.string.finance_manager_screen_add_or_edit_transaction_transaction_time)),
                ),
                handleEvent = { event ->
                    when (event) {
                        CosmosReadOnlyTextFieldEvent.OnClick -> {
                            clearFocus()
                            handleUIEvent(AddTransactionScreenUIEvent.OnTransactionTimeTextFieldClick)
                        }
                    }
                },
            )
            CosmosSaveButton(
                modifier = Modifier
                    .padding(
                        all = 8.dp,
                    ),
                data = CosmosSaveButtonData(
                    isEnabled = uiState.isCtaButtonEnabled,
                    isLoading = uiState.isLoading,
                    stringResource = CosmosStringResource.Id(
            resource = Res.string.finance_manager_screen_add_transaction_floating_action_button_content_description,
        ),
                ),
                handleEvent = { event ->
                    when (event) {
                        is CosmosSaveButtonEvent.OnClick -> {
                            handleUIEvent(AddTransactionScreenUIEvent.OnCtaButtonClick)
                        }
                    }
                },
            )
            CosmosNavigationBarsAndImeSpacer()
        }
    }
}
