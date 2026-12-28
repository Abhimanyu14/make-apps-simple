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

package com.makeappssimple.abhimanyu.finance.manager.android.common.domain.use_case.account

import com.makeappssimple.abhimanyu.core.kotlin.extensions.orZero
import com.makeappssimple.abhimanyu.finance.manager.android.common.domain.repository.account.AccountRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.koin.core.annotation.Single

@Single
internal class GetAllAccountsTotalMinimumBalanceAmountValueUseCase(
    private val accountRepository: AccountRepository,
) {
    operator fun invoke(): Flow<Long> {
        return accountRepository.getAllAccountsFlow().map {
            it.filter { account ->
                !account.isArchived
            }.sumOf { account ->
                account.minimumAccountBalanceAmount?.value.orZero()
            }
        }
    }
}
