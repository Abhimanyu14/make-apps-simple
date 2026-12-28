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

package com.makeappssimple.abhimanyu.finance.manager.android.common.ui.platform

import androidx.compose.runtime.Composable

internal data class NotificationPermission(
    val shouldRequest: Boolean,
    val request: () -> Unit,
)

@Composable
internal expect fun rememberCreateDocument(
    getCurrentFormattedDateAndTime: () -> String,
    onCreated: (String) -> Unit,
): () -> Unit

@Composable
internal expect fun rememberOpenDocument(onOpened: (String) -> Unit): () -> Unit

@Composable
internal expect fun rememberNotificationPermission(onGranted: () -> Unit): NotificationPermission

@Composable
internal expect fun rememberPlatformMessage(): (String) -> Unit

