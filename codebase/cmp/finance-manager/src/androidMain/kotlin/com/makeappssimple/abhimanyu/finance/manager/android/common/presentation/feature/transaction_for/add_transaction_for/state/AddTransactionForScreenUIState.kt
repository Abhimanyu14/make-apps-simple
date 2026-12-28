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

package com.makeappssimple.abhimanyu.finance.manager.android.common.presentation.feature.transaction_for.add_transaction_for.state

import org.jetbrains.compose.resources.StringResource
import com.makeappssimple.abhimanyu.library.finance.manager.resources.Res
import com.makeappssimple.abhimanyu.library.finance.manager.resources.finance_manager_screen_add_or_edit_transaction_for_error_exists
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.runtime.Stable
import com.makeappssimple.abhimanyu.finance.manager.android.common.presentation.ui.base.ScreenUIState
import com.makeappssimple.abhimanyu.library.finance.manager.android.R

@Stable
internal data class AddTransactionForScreenUIState(
    val titleError: AddTransactionForScreenTitleError = AddTransactionForScreenTitleError.None,
    val isCtaButtonEnabled: Boolean = false,
    val isLoading: Boolean = true,
    val titleTextFieldState: TextFieldState = TextFieldState(),
) : ScreenUIState

internal sealed class AddTransactionForScreenTitleError {
    data object None : AddTransactionForScreenTitleError()
    data object TransactionForExists :
        AddTransactionForScreenTitleError()
}

internal val AddTransactionForScreenTitleError.stringResourceId: StringResource?
    get() {
        return when (this) {
            AddTransactionForScreenTitleError.TransactionForExists -> Res.string.finance_manager_screen_add_or_edit_transaction_for_error_exists
            AddTransactionForScreenTitleError.None -> null
        }
    }
