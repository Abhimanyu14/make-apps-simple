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

package com.makeappssimple.abhimanyu.finance.manager.android.common.domain.model

internal class Currency private constructor(val currencyCode: String) {
    val symbol: String get() = currencySymbol(currencyCode)

    override fun equals(other: Any?): Boolean =
        other is Currency && currencyCode == other.currencyCode

    override fun hashCode(): Int = currencyCode.hashCode()

    override fun toString(): String = currencyCode

    companion object {
        fun getInstance(currencyCode: String): Currency {
            currencySymbol(currencyCode)
            return Currency(currencyCode)
        }
    }
}

internal expect fun currencySymbol(currencyCode: String): String
