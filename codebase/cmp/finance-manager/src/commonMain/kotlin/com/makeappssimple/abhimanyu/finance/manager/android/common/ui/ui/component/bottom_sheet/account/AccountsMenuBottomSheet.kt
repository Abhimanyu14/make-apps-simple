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

package com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.component.bottom_sheet.account

import androidx.compose.runtime.Composable
import com.makeappssimple.abhimanyu.cosmos.design.system.icons.CosmosIcons
import com.makeappssimple.abhimanyu.cosmos.design.system.resource.CosmosStringResource
import com.makeappssimple.abhimanyu.library.finance.manager.resources.Res
import com.makeappssimple.abhimanyu.library.finance.manager.resources.finance_manager_bottom_sheet_accounts_menu_archive
import com.makeappssimple.abhimanyu.library.finance.manager.resources.finance_manager_bottom_sheet_accounts_menu_delete
import com.makeappssimple.abhimanyu.library.finance.manager.resources.finance_manager_bottom_sheet_accounts_menu_edit
import com.makeappssimple.abhimanyu.library.finance.manager.resources.finance_manager_bottom_sheet_accounts_menu_mark_tallied
import com.makeappssimple.abhimanyu.library.finance.manager.resources.finance_manager_bottom_sheet_accounts_menu_set_as_default_account
import com.makeappssimple.abhimanyu.library.finance.manager.resources.finance_manager_bottom_sheet_accounts_menu_unarchive
import kotlinx.collections.immutable.toImmutableList

@Composable
internal fun AccountsMenuBottomSheet(
    isArchiveVisible: Boolean = false,
    isDeleteVisible: Boolean,
    isEditVisible: Boolean,
    isMarkTalliedVisible: Boolean,
    isSetAsDefaultVisible: Boolean,
    isUnarchiveVisible: Boolean = false,
    onArchiveClick: () -> Unit = {},
    onDeleteClick: () -> Unit,
    onEditClick: () -> Unit,
    onMarkTalliedClick: () -> Unit,
    onSetAsDefaultClick: () -> Unit,
    onUnarchiveClick: () -> Unit = {},
) {
    val items = mutableListOf<AccountsMenuBottomSheetItemData>()
    if (isEditVisible) {
        items.add(
            AccountsMenuBottomSheetItemData(
                iconResource = CosmosIcons.Edit,
                stringResource = CosmosStringResource.Id(
                    resource = Res.string.finance_manager_bottom_sheet_accounts_menu_edit,
                ),
                onClick = onEditClick,
            )
        )
    }
    if (isSetAsDefaultVisible) {
        items.add(
            AccountsMenuBottomSheetItemData(
                iconResource = CosmosIcons.CheckCircle,
                stringResource = CosmosStringResource.Id(
                    resource = Res.string.finance_manager_bottom_sheet_accounts_menu_set_as_default_account,
                ),
                onClick = onSetAsDefaultClick,
            )
        )
    }
    if (isMarkTalliedVisible) {
        items.add(
            AccountsMenuBottomSheetItemData(
                iconResource = CosmosIcons.Calculate,
                stringResource = CosmosStringResource.Id(
                    resource = Res.string.finance_manager_bottom_sheet_accounts_menu_mark_tallied,
                ),
                onClick = onMarkTalliedClick,
            ),
        )
    }
    if (isArchiveVisible) {
        items.add(
            AccountsMenuBottomSheetItemData(
                iconResource = CosmosIcons.Archive,
                stringResource = CosmosStringResource.Id(
                    resource = Res.string.finance_manager_bottom_sheet_accounts_menu_archive,
                ),
                onClick = onArchiveClick,
            )
        )
    }
    if (isUnarchiveVisible) {
        items.add(
            AccountsMenuBottomSheetItemData(
                iconResource = CosmosIcons.Unarchive,
                stringResource = CosmosStringResource.Id(
                    resource = Res.string.finance_manager_bottom_sheet_accounts_menu_unarchive,
                ),
                onClick = onUnarchiveClick,
            )
        )
    }
    if (isDeleteVisible) {
        items.add(
            AccountsMenuBottomSheetItemData(
                iconResource = CosmosIcons.Delete,
                stringResource = CosmosStringResource.Id(
                    resource = Res.string.finance_manager_bottom_sheet_accounts_menu_delete,
                ),
                onClick = onDeleteClick,
            )
        )
    }

    AccountsMenuBottomSheetUI(
        items = items.toImmutableList(),
    )
}
