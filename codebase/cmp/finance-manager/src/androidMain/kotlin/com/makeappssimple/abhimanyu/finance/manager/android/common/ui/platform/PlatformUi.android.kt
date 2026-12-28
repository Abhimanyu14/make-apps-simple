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

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.ContextCompat
import com.makeappssimple.abhimanyu.finance.manager.android.common.presentation.constants.MimeTypeConstants
import com.makeappssimple.abhimanyu.finance.manager.android.platform.core.document.CreateJsonDocument

@Composable
internal actual fun rememberCreateDocument(
    getCurrentFormattedDateAndTime: () -> String,
    onCreated: (String) -> Unit,
): () -> Unit {
    val launcher = rememberLauncherForActivityResult(
        contract = CreateJsonDocument(getCurrentFormattedDateAndTime),
    ) { uri ->
        uri?.let {
            onCreated(it.toString())
        }
    }
    return remember(
        key1 = launcher,
    ) { { launcher.launch(MimeTypeConstants.JSON) } }
}

@Composable
internal actual fun rememberOpenDocument(onOpened: (String) -> Unit): () -> Unit {
    val launcher =
        rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
            uri?.let { onOpened(it.toString()) }
        }
    return remember(
        key1 = launcher,
    ) {
        {
            launcher.launch(
                input = arrayOf(
                    MimeTypeConstants.JSON,
                ),
            )
        }
    }
}

@Composable
internal actual fun rememberNotificationPermission(
    onGranted: () -> Unit,
): NotificationPermission {
    val context = LocalContext.current
    val granted =
        Build.VERSION.SDK_INT < 33 || ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.POST_NOTIFICATIONS,
        ) == PackageManager.PERMISSION_GRANTED
    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission(),
    ) { allowed ->
        if (allowed) {
            onGranted()
        }
    }
    return NotificationPermission(
        shouldRequest = granted.not(),
    ) {
        if (Build.VERSION.SDK_INT >= 33) {
            launcher.launch(
                input = Manifest.permission.POST_NOTIFICATIONS,
            )
        }
    }
}

@Composable
internal actual fun rememberPlatformMessage(): (String) -> Unit {
    val context = LocalContext.current
    return remember(
        key1 = context,
    ) {
        { message ->
            Toast.makeText(
                context,
                message,
                Toast.LENGTH_SHORT,
            ).show()
        }
    }
}
