/*
 * Designed and developed by 2024 mshdabiola (lawal abiola)
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.mshdabiola.datastore.di

import androidx.datastore.core.FileStorage
import androidx.datastore.preferences.core.PreferencesFileSerializer
import com.mshdabiola.datastore.DATA_STORE_FILE_NAME
import com.mshdabiola.datastore.RealUserPreferencesDataSource
import com.mshdabiola.datastore.UserPreferencesDataSource
import com.mshdabiola.datastore.createDataStore
import org.koin.core.module.Module
import org.koin.core.qualifier.qualifier
import org.koin.dsl.bind
import org.koin.dsl.module
import java.io.File

val datastorePath = System.getProperty("java.io.tmpdir") + "/kmtemplate"
actual val datastoreModule: Module
    get() =
        module {
            single(qualifier = qualifier("userdata")) {
                createDataStore(
                    storage = FileStorage(
                        serializer = PreferencesFileSerializer,
                        produceFile = {
                            File(datastorePath, DATA_STORE_FILE_NAME).apply {
                                parentFile?.mkdirs()
                            }
                        },
                    ),
                )
            }
            single {
                RealUserPreferencesDataSource(
                    userdata = get(qualifier = qualifier("userdata")),
                )
            } bind UserPreferencesDataSource::class
        }
