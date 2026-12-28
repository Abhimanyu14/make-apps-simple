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

package com.makeappssimple.abhimanyu.finance.manager.android.common.ui.ui.component.bottom_sheet.analysis

import org.jetbrains.compose.resources.StringResource
import androidx.compose.runtime.Immutable
import com.makeappssimple.abhimanyu.core.date.time.models.MyLocalDate

@Immutable
internal data class AnalysisFilterBottomSheetUIData(
    val isFromDatePickerDialogVisible: Boolean,
    val isToDatePickerDialogVisible: Boolean,
    val headingTextStringResourceId: StringResource,
    val fromDatePickerEndLocalDate: MyLocalDate,
    val fromDatePickerSelectedLocalDate: MyLocalDate,
    val fromDatePickerStartLocalDate: MyLocalDate,
    val toDatePickerEndLocalDate: MyLocalDate,
    val toDatePickerSelectedLocalDate: MyLocalDate,
    val toDatePickerStartLocalDate: MyLocalDate,
    val fromDateText: String,
    val toDateText: String,
)
