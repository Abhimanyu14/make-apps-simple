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

package com.makeappssimple.abhimanyu.finance.manager.android.common.domain.use_case.account

import com.makeappssimple.abhimanyu.core.date.time.DateTimeKit
import com.makeappssimple.abhimanyu.finance.manager.android.common.domain.repository.account.AccountRepository
import com.makeappssimple.abhimanyu.finance.manager.android.common.domain.repository.preferences.FinanceManagerPreferencesRepository
import org.koin.core.annotation.Single

@Single
internal class UpdateAccountLastTalliedUseCase(
    private val accountRepository: AccountRepository,
    private val dateTimeKit: DateTimeKit,
    private val financeManagerPreferencesRepository: FinanceManagerPreferencesRepository,
) {
    suspend operator fun invoke(
        id: Int,
    ): Boolean {
        val timestamp = dateTimeKit.getCurrentTimeMillis()
        val isUpdated = accountRepository.updateLastTalliedTimestamp(
            id = id,
            timestamp = timestamp,
        ) > 0
        if (isUpdated) {
            financeManagerPreferencesRepository.updateLastDataChangeTimestamp()
        }
        return isUpdated
    }
}
