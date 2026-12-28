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

package com.makeappssimple.abhimanyu.finance.manager.android.common.ui.feature.transaction_for.add_transaction_for.screen

import com.makeappssimple.abhimanyu.library.finance.manager.resources.finance_manager_screen_add_or_edit_transaction_for_clear_title
import com.makeappssimple.abhimanyu.library.finance.manager.resources.finance_manager_screen_add_or_edit_transaction_for_title
import org.jetbrains.compose.resources.stringResource
import com.makeappssimple.abhimanyu.library.finance.manager.resources.Res
import com.makeappssimple.abhimanyu.library.finance.manager.resources.finance_manager_screen_add_transaction_for_appbar_title
import com.makeappssimple.abhimanyu.library.finance.manager.resources.finance_manager_screen_add_transaction_for_floating_action_button_content_description
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.makeappssimple.abhimanyu.cosmos.design.system.components.save_button.CosmosSaveButton
import com.makeappssimple.abhimanyu.cosmos.design.system.components.save_button.CosmosSaveButtonData
import com.makeappssimple.abhimanyu.cosmos.design.system.components.save_button.CosmosSaveButtonEvent
import com.makeappssimple.abhimanyu.cosmos.design.system.components.spacer.cosmosNavigationBarLandscapeSpacer
import com.makeappssimple.abhimanyu.cosmos.design.system.components.text.CosmosText
import com.makeappssimple.abhimanyu.cosmos.design.system.components.text_field.MyOutlinedTextFieldDataV2
import com.makeappssimple.abhimanyu.cosmos.design.system.components.text_field.MyOutlinedTextFieldEventV2
import com.makeappssimple.abhimanyu.cosmos.design.system.components.text_field.MyOutlinedTextFieldV2
import com.makeappssimple.abhimanyu.cosmos.design.system.resource.CosmosStringResource
import com.makeappssimple.abhimanyu.cosmos.design.system.theme.CosmosAppTheme
import com.makeappssimple.abhimanyu.finance.manager.android.common.presentation.constants.TestTags.SCREEN_ADD_OR_EDIT_TRANSACTION_FOR
import com.makeappssimple.abhimanyu.finance.manager.android.common.presentation.constants.TestTags.SCREEN_CONTENT_ADD_OR_EDIT_TRANSACTION_FOR
import com.makeappssimple.abhimanyu.finance.manager.android.common.presentation.feature.transaction_for.add_transaction_for.event.AddTransactionForScreenUIEvent
import com.makeappssimple.abhimanyu.finance.manager.android.common.presentation.feature.transaction_for.add_transaction_for.state.AddTransactionForScreenTitleError
import com.makeappssimple.abhimanyu.finance.manager.android.common.presentation.feature.transaction_for.add_transaction_for.state.AddTransactionForScreenUIState
import com.makeappssimple.abhimanyu.finance.manager.android.common.presentation.feature.transaction_for.add_transaction_for.state.stringResourceId
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.common.state.CommonScreenUIState
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.common.state.rememberCommonScreenUIState
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.component.scaffold.MyScaffold
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.component.top_app_bar.MyTopAppBar
import com.makeappssimple.abhimanyu.library.finance.manager.android.R
import kotlinx.coroutines.delay

@Composable
internal fun AddTransactionForScreenUI(
    uiState: AddTransactionForScreenUIState,
    state: CommonScreenUIState = rememberCommonScreenUIState(),
    handleUIEvent: (uiEvent: AddTransactionForScreenUIEvent) -> Unit = {},
) {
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

    MyScaffold(
        modifier = Modifier
            .testTag(
                tag = SCREEN_ADD_OR_EDIT_TRANSACTION_FOR,
            )
            .fillMaxSize(),
        snackbarHostState = state.snackbarHostState,
        topBar = {
            MyTopAppBar(
                titleTextStringResourceId = Res.string.finance_manager_screen_add_transaction_for_appbar_title,
                onNavigationButtonClick = {
                    handleUIEvent(AddTransactionForScreenUIEvent.OnTopAppBarNavigationButtonClick)
                },
            )
        },
        onClick = state.focusManager::clearFocus,
        coroutineScope = state.coroutineScope,
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .testTag(
                    tag = SCREEN_CONTENT_ADD_OR_EDIT_TRANSACTION_FOR,
                )
                .fillMaxSize()
                .cosmosNavigationBarLandscapeSpacer()
                .verticalScroll(
                    state = rememberScrollState(),
                ),
        ) {
            MyOutlinedTextFieldV2(
                data = MyOutlinedTextFieldDataV2(
                    isLoading = uiState.isLoading,
                    textFieldState = uiState.titleTextFieldState,
                    labelStringResource = CosmosStringResource.Text(stringResource(resource = Res.string.finance_manager_screen_add_or_edit_transaction_for_title)),
                    trailingIconContentDescriptionStringResource = CosmosStringResource.Text(stringResource(resource = Res.string.finance_manager_screen_add_or_edit_transaction_for_clear_title)),
                    supportingText = {
                        AnimatedVisibility(
                            visible = uiState.titleError != AddTransactionForScreenTitleError.None,
                        ) {
                            uiState.titleError.stringResourceId?.let { titleTextFieldErrorTextStringResourceId ->
                                CosmosText(
                                    stringResource = CosmosStringResource.Id(
            resource = titleTextFieldErrorTextStringResourceId,
        ),
                                    style = CosmosAppTheme.typography.bodySmall.copy(
                                        color = CosmosAppTheme.colorScheme.error,
                                    ),
                                )
                            }
                        }
                    },
                    keyboardActions = {
                        state.focusManager.clearFocus()
                        handleUIEvent(AddTransactionForScreenUIEvent.OnCtaButtonClick)
                    },
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Text,
                        imeAction = ImeAction.Done,
                    ),
                ),
                handleEvent = { event ->
                    when (event) {
                        is MyOutlinedTextFieldEventV2.OnClickTrailingIcon -> {
                            handleUIEvent(AddTransactionForScreenUIEvent.OnClearTitleButtonClick)
                        }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .focusRequester(
                        focusRequester = state.focusRequester,
                    )
                    .padding(
                        all = 16.dp,
                    ),
            )
            CosmosSaveButton(
                modifier = Modifier,
                data = CosmosSaveButtonData(
                    isEnabled = uiState.isCtaButtonEnabled,
                    isLoading = uiState.isLoading,
                    stringResource = CosmosStringResource.Id(
            resource = Res.string.finance_manager_screen_add_transaction_for_floating_action_button_content_description,
        ),
                ),
                handleEvent = { event ->
                    when (event) {
                        is CosmosSaveButtonEvent.OnClick -> {
                            handleUIEvent(AddTransactionForScreenUIEvent.OnCtaButtonClick)
                        }
                    }
                },
            )
        }
    }
}
