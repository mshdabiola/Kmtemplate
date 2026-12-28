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

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.core.FileStorage
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.PreferencesFileSerializer
import androidx.datastore.preferences.core.edit
import com.mshdabiola.datastore.DATA_STORE_FILE_NAME
import com.mshdabiola.datastore.PrefKeys
import com.mshdabiola.datastore.RealUserPreferencesDataSource
import com.mshdabiola.datastore.UserPreferencesDataSource
import com.mshdabiola.datastore.createDataStore
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import org.json.JSONObject
import org.koin.core.module.Module
import org.koin.core.qualifier.qualifier
import org.koin.dsl.bind
import org.koin.dsl.module

actual val datastoreModule: Module
    get() =
        module {

            single(qualifier = qualifier("userdata")) {
                val context: Context = get()
                createDataStore(
                    storage = FileStorage(
                        serializer = PreferencesFileSerializer,
                        produceFile = { context.filesDir.resolve(DATA_STORE_FILE_NAME) },
                    ),
                )
            }
            single {
                val context: Context = get()
                val dataStore: DataStore<Preferences> =
                    get(qualifier = qualifier("userdata"))
                CoroutineScope(SupervisorJob() + Dispatchers.IO).launch {
                    migrateLegacyUserPreferences(context, dataStore)
                }
                RealUserPreferencesDataSource(userdata = dataStore)
            } bind UserPreferencesDataSource::class
        }

private suspend fun migrateLegacyUserPreferences(
    context: Context,
    dataStore: DataStore<Preferences>,
) {
    val alreadyMigrated = dataStore.data.first()[PrefKeys.LEGACY_ANDROID_SETTINGS_MIGRATED] == true
    if (alreadyMigrated) return

    val legacyFile = context.filesDir.resolve("userdata")
    if (legacyFile.isFile) {
        runCatching {
            val json = JSONObject(legacyFile.readText())
            dataStore.edit { preferences ->
                if (json.has("contrast")) {
                    preferences[PrefKeys.CONTRAST] = json.optInt("contrast")
                }
                if (json.has("darkThemeConfig")) {
                    preferences[PrefKeys.DARK_THEME_CONFIG] = json.optInt("darkThemeConfig")
                }
                if (json.has("useDynamicColor")) {
                    preferences[PrefKeys.IS_DYNAMIC_COLOR] = json.optBoolean("useDynamicColor")
                }
                if (json.has("shouldHideOnboarding")) {
                    preferences[PrefKeys.SHOW_BOARDING] = json.optBoolean("shouldHideOnboarding")
                }
                if (json.has("shouldShowGradientBackground")) {
                    preferences[PrefKeys.SHOW_GRADIENT] =
                        json.optBoolean("shouldShowGradientBackground")
                }
                if (json.has("language")) {
                    preferences[PrefKeys.LANGUAGE] = json.optString("language")
                }
                if (json.has("updateFromPreRelease")) {
                    preferences[PrefKeys.UPDATE_PRE_RELEASE] =
                        json.optBoolean("updateFromPreRelease")
                }
                if (json.has("showUpdateDialog")) {
                    preferences[PrefKeys.SHOW_UPDATE_DIALOG] =
                        json.optBoolean("showUpdateDialog")
                }
                preferences[PrefKeys.LEGACY_ANDROID_SETTINGS_MIGRATED] = true
            }
            legacyFile.delete()
        }
    } else {
        dataStore.edit { preferences ->
            preferences[PrefKeys.LEGACY_ANDROID_SETTINGS_MIGRATED] = true
        }
    }
}
