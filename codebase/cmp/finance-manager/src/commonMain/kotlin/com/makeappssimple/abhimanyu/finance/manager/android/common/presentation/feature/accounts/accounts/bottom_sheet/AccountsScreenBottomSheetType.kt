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

package com.makeappssimple.abhimanyu.finance.manager.android.common.presentation.feature.accounts.accounts.bottom_sheet

import com.makeappssimple.abhimanyu.finance.manager.android.common.presentation.ui.base.ScreenBottomSheetType

internal sealed class AccountsScreenBottomSheetType : ScreenBottomSheetType {
    data object ArchiveConfirmation : AccountsScreenBottomSheetType()
    data object DeleteConfirmation : AccountsScreenBottomSheetType()
    data object None : AccountsScreenBottomSheetType()
    data object SetAsDefaultConfirmation : AccountsScreenBottomSheetType()
    data object UnarchiveConfirmation : AccountsScreenBottomSheetType()

    data class Menu(
        val isArchiveVisible: Boolean = false,
        val isDeleteVisible: Boolean,
        val isEditVisible: Boolean,
        val isMarkTalliedVisible: Boolean,
        val isSetAsDefaultVisible: Boolean,
        val isUnarchiveVisible: Boolean = false,
        val accountId: Int,
    ) : AccountsScreenBottomSheetType()
}
