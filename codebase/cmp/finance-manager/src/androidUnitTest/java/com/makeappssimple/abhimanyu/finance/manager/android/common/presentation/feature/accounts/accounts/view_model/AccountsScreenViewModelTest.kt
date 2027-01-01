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

package com.makeappssimple.abhimanyu.finance.manager.android.common.presentation.feature.accounts.accounts.view_model

import com.makeappssimple.abhimanyu.finance.manager.android.common.domain.use_case.account.ArchiveAccountUseCase
import com.makeappssimple.abhimanyu.finance.manager.android.common.domain.use_case.account.UnarchiveAccountUseCase
import app.cash.turbine.test
import com.makeappssimple.abhimanyu.finance.manager.android.common.presentation.feature.accounts.accounts.bottom_sheet.AccountsScreenBottomSheetType
import com.makeappssimple.abhimanyu.finance.manager.android.test.TestDependencies
import io.kotest.matchers.booleans.shouldBeFalse
import io.kotest.matchers.collections.shouldBeEmpty
import io.kotest.matchers.longs.shouldBeZero
import io.kotest.matchers.shouldBe
import kotlinx.coroutines.cancel
import org.junit.After
import org.junit.Before
import org.junit.Test

internal class AccountsScreenViewModelTest {
    // region test setup
    private lateinit var accountsScreenViewModel: AccountsScreenViewModel
    private lateinit var testDependencies: TestDependencies

    @Before
    fun setUp() {
        testDependencies = TestDependencies()
        accountsScreenViewModel = AccountsScreenViewModel(
            archiveAccountUseCase = ArchiveAccountUseCase(testDependencies.accountRepository),
            updateAccountLastTalliedUseCase = com.makeappssimple.abhimanyu.finance.manager.android.common.domain.use_case.account.UpdateAccountLastTalliedUseCase(
                accountRepository = testDependencies.accountRepository,
                dateTimeKit = testDependencies.dateTimeKit,
                financeManagerPreferencesRepository = testDependencies.financeManagerPreferencesRepository,
            ),
            unarchiveAccountUseCase = UnarchiveAccountUseCase(testDependencies.accountRepository),
            navigationKit = testDependencies.navigationKit,
            coroutineScope = testDependencies.testScope.backgroundScope,
            deleteAccountByIdUseCase = testDependencies.deleteAccountByIdUseCase,
            financeManagerPreferencesRepository = testDependencies.financeManagerPreferencesRepository,
            getAllAccountsTotalBalanceAmountValueUseCase = testDependencies.getAllAccountsTotalBalanceAmountValueUseCase,
            getAllAccountsTotalMinimumBalanceAmountValueUseCase = testDependencies.getAllAccountsTotalMinimumBalanceAmountValueUseCase,
            getAllAccountsFlowUseCase = testDependencies.getAllAccountsFlowUseCase,
            getAllAccountsListItemDataListUseCase = testDependencies.getAllAccountsListItemDataListUseCase,
            getDefaultAccountIdFlowUseCase = testDependencies.getDefaultAccountIdFlowUseCase,
            logKit = testDependencies.logKit,
        )
        accountsScreenViewModel.initViewModel()
    }

    @After
    fun tearDown() {
        testDependencies.testScope.cancel()
    }
    // endregion

    @Test
    fun markAccountTallied_updatesSelectedAccount() = testDependencies.runTestWithTimeout {
        accountsScreenViewModel.uiState.test {
            awaitItem()
            val accountId = testDependencies.testAccountEntity1.id
            accountsScreenViewModel.uiStateEvents.markAccountTallied(
                accountId,
            ).join()
            testDependencies.accountRepository.getAccountById(
                id = accountId,
            )?.lastTalliedTimestamp.shouldBe(
                expected = testDependencies.dateTimeKit.getCurrentTimeMillis(),
            )
            testDependencies.accountRepository.getAccountById(
                id = testDependencies.testAccountEntity2.id,
            )
                ?.lastTalliedTimestamp.shouldBe(
                    expected = null,
                )
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun markAccountTallied_missingAccountShowsFailure() = testDependencies.runTestWithTimeout {
        accountsScreenViewModel.uiState.test {
            awaitItem()
            accountsScreenViewModel.uiStateEvents.markAccountTallied(
                99999,
            ).join()
            var state = awaitItem()
            while (!state.isTallyUpdateFailed) {
                state = awaitItem()
            }
            state.isBottomSheetVisible.shouldBeFalse()
        }
    }

    // region initial state
    @Test
    fun uiState_initialState() = testDependencies.runTestWithTimeout {
        accountsScreenViewModel.uiState.test {
            val result = awaitItem()

            result.screenBottomSheetType.shouldBe(
                expected = AccountsScreenBottomSheetType.None,
            )
            result.isBottomSheetVisible.shouldBeFalse()
            result.isLoading.shouldBeFalse()
            result.accountsListItemDataList.shouldBeEmpty()
            result.accountsTotalBalanceAmountValue.shouldBeZero()
            result.allAccountsTotalMinimumBalanceAmountValue.shouldBeZero()
        }
    }
    // endregion
}
