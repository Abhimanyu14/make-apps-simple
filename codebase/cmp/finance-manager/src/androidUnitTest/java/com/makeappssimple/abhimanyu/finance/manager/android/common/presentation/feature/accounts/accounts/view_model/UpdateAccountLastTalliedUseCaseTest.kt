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

import com.makeappssimple.abhimanyu.finance.manager.android.common.data.database.model.AccountEntity
import com.makeappssimple.abhimanyu.finance.manager.android.common.domain.use_case.account.UpdateAccountLastTalliedUseCase
import com.makeappssimple.abhimanyu.finance.manager.android.test.TestDependencies
import kotlinx.coroutines.cancel
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.decodeFromJsonElement
import kotlinx.serialization.json.encodeToJsonElement
import org.junit.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

internal class UpdateAccountLastTalliedUseCaseTest {
    @Test
    fun marksOnlySelectedAccountUsingCurrentTime() {
        val dependencies = TestDependencies()
        try {
            dependencies.runTestWithTimeout {
                val update = UpdateAccountLastTalliedUseCase(
                    accountRepository = dependencies.accountRepository,
                    dateTimeKit = dependencies.dateTimeKit,
                    financeManagerPreferencesRepository = dependencies.financeManagerPreferencesRepository,
                )
                val id = dependencies.testAccountEntity1.id
                val otherId = dependencies.testAccountEntity2.id
                assertTrue(
                    actual = update(
                        id = id,
                    ),
                )
                assertEquals(
                    expected = dependencies.dateTimeKit.getCurrentTimeMillis(),
                    actual = dependencies.accountRepository.getAccountById(
                        id = id,
                    )?.lastTalliedTimestamp,
                )
                assertNull(
                    actual = dependencies.accountRepository.getAccountById(
                        id = otherId,
                    )?.lastTalliedTimestamp,
                )
                assertTrue(
                    actual = update(
                        id = id,
                    ),
                )
                assertFalse(
                    actual = update(
                        id = 99999,
                    ),
                )
            }
        } finally {
            dependencies.testScope.cancel()
        }
    }

    @Test
    fun oldBackupWithoutTimestampDefaultsToNeverTallied() {
        val entity = AccountEntity(
            name = "Cash",
            lastTalliedTimestamp = 123L,
        )
        val encoded = Json.encodeToJsonElement(
            serializer = AccountEntity.serializer(),
            value = entity,
        ).jsonObject
        val oldRecord = JsonObject(
            content = encoded - "last_tallied_timestamp",
        )
        assertNull(
            actual = Json.decodeFromJsonElement(
                deserializer = AccountEntity.serializer(),
                element = oldRecord,
            ).lastTalliedTimestamp,
        )
        assertEquals(
            expected = entity,
            actual = Json.decodeFromJsonElement(
                deserializer = AccountEntity.serializer(),
                element = encoded,
            ),
        )
    }
}
