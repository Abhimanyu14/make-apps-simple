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

package com.makeappssimple.abhimanyu.finance.manager.android.common.ui.feature.settings.settings.screen

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.platform.rememberCreateDocument
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.platform.rememberNotificationPermission
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.platform.rememberOpenDocument
import com.makeappssimple.abhimanyu.finance.manager.android.common.presentation.feature.settings.settings.event.SettingsScreenUIEventHandler
import com.makeappssimple.abhimanyu.finance.manager.android.common.presentation.feature.settings.settings.state.SettingsScreenUIState
import com.makeappssimple.abhimanyu.finance.manager.android.common.presentation.feature.settings.settings.view_model.SettingsScreenViewModel
import org.koin.compose.viewmodel.koinViewModel

@Composable
internal fun SettingsScreen(
    screenViewModel: SettingsScreenViewModel = koinViewModel(),
) {
    val uiState: SettingsScreenUIState by screenViewModel.uiState.collectAsStateWithLifecycle()
    val uiStateEvents = screenViewModel.uiStateEvents
    val createDocument = rememberCreateDocument(
        getCurrentFormattedDateAndTime = screenViewModel.dateTimeKit::getCurrentFormattedDateAndTime,
        onCreated = { screenViewModel.backupDataToDocument(it) },
    )
    val openDocument = rememberOpenDocument { screenViewModel.restoreDataFromDocument(it) }
    val permission = rememberNotificationPermission { uiStateEvents.enableReminder() }
    val screenUIEventHandler = remember(uiStateEvents, createDocument, openDocument, permission) {
        SettingsScreenUIEventHandler(
            shouldRequestNotificationPermission = permission.shouldRequest,
            uiStateEvents = uiStateEvents,
            backupData = { createDocument() },
            requestNotificationsPermission = permission.request,
            restoreData = openDocument,
        )
    }
    LaunchedEffect(Unit) { screenViewModel.initViewModel() }
    SettingsScreenUI(
        uiState = uiState,
        handleUIEvent = screenUIEventHandler::handleUIEvent,
    )
}
