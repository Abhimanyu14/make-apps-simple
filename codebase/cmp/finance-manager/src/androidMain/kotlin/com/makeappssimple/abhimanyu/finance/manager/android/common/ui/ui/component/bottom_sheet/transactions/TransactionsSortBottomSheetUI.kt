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

package com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.component.bottom_sheet.transactions

import com.makeappssimple.abhimanyu.library.finance.manager.resources.Res
import com.makeappssimple.abhimanyu.library.finance.manager.resources.finance_manager_bottom_sheet_transactions_sort_title
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.makeappssimple.abhimanyu.cosmos.design.system.components.icon.CosmosIcon
import com.makeappssimple.abhimanyu.cosmos.design.system.components.spacer.CosmosNavigationBarsAndImeSpacer
import com.makeappssimple.abhimanyu.cosmos.design.system.components.spacer.CosmosVerticalSpacer
import com.makeappssimple.abhimanyu.cosmos.design.system.components.text.CosmosText
import com.makeappssimple.abhimanyu.cosmos.design.system.extensions.conditionalClickable
import com.makeappssimple.abhimanyu.cosmos.design.system.icons.CosmosIcons
import com.makeappssimple.abhimanyu.cosmos.design.system.resource.CosmosStringResource
import com.makeappssimple.abhimanyu.cosmos.design.system.theme.CosmosAppTheme
import com.makeappssimple.abhimanyu.finance.manager.android.common.presentation.ui.util.minimumBottomSheetHeight
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.component.bottom_sheet.common.MyBottomSheetTitle
import com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.component.bottom_sheet.common.MyBottomSheetTitleData
import com.makeappssimple.abhimanyu.library.finance.manager.android.R
import kotlinx.collections.immutable.ImmutableList

@Composable
internal fun TransactionsSortBottomSheetUI(
    modifier: Modifier = Modifier,
    data: ImmutableList<TransactionsSortBottomSheetData>,
) {
    Column(
        modifier = modifier
            .verticalScroll(
                state = rememberScrollState(),
            )
            .defaultMinSize(
                minHeight = minimumBottomSheetHeight,
            ),
    ) {
        MyBottomSheetTitle(
            data = MyBottomSheetTitleData(
                textStringResourceId = Res.string.finance_manager_bottom_sheet_transactions_sort_title,
            )
        )
        data.forEach { listItem ->
            TransactionsSortBottomSheetItem(
                data = listItem.data,
                handleEvent = listItem.handleEvent,
            )
        }
        CosmosNavigationBarsAndImeSpacer()
        CosmosVerticalSpacer(
            height = 16.dp,
        )
    }
}

@Composable
private fun TransactionsSortBottomSheetItem(
    data: TransactionsSortBottomSheetItemData,
    handleEvent: (event: TransactionsSortBottomSheetItemEvent) -> Unit = {},
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .conditionalClickable(
                onClickLabel = data.transactionSortOption.title,
                role = Role.Button,
                onClick = {
                    handleEvent(TransactionsSortBottomSheetItemEvent.OnClick)
                },
            )
            .padding(
                horizontal = 16.dp,
                vertical = 8.dp,
            ),
    ) {
        CosmosText(
            modifier = Modifier
                .padding(
                    vertical = 6.dp,
                ),
            stringResource = CosmosStringResource.Text(
                value = data.transactionSortOption.title,
            ),
            style = CosmosAppTheme.typography.headlineMedium
                .copy(
                    color = if (data.isSelected) {
                        CosmosAppTheme.colorScheme.primary
                    } else {
                        CosmosAppTheme.colorScheme.onBackground
                    },
                ),
        )
        Spacer(
            modifier = Modifier
                .weight(
                    weight = 1F,
                ),
        )
        if (data.isSelected) {
            CosmosIcon(
                iconResource = CosmosIcons.Check,
                tint = CosmosAppTheme.colorScheme.primary,
            )
        }
    }
}
