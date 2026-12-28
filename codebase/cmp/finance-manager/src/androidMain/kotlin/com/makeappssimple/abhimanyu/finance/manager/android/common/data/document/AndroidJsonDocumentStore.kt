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

package com.makeappssimple.abhimanyu.finance.manager.android.common.data.document

import androidx.core.net.toUri
import com.makeappssimple.abhimanyu.core.json.kit.JsonReaderKit
import com.makeappssimple.abhimanyu.core.json.kit.JsonWriterKit
import org.koin.core.annotation.Single

@Single(
    binds = [
        JsonDocumentStore::class,
    ],
)
internal class AndroidJsonDocumentStore(
    private val reader: JsonReaderKit,
    private val writer: JsonWriterKit,
) : JsonDocumentStore {
    override fun readJsonFromAssets(
        fileName: String,
    ): String? {
        return reader.readJsonFromAssets(
            fileName = fileName,
        )
    }

    override fun readJsonFromFile(
        uri: String,
    ): String? {
        return reader.readJsonFromFile(
            uri = uri.toUri(),
        )
    }

    override fun writeJsonToFile(
        uri: String,
        jsonString: String,
    ): Boolean {
        return writer.writeJsonToFile(
            jsonString = jsonString,
            uri = uri.toUri(),
        )
    }
}
