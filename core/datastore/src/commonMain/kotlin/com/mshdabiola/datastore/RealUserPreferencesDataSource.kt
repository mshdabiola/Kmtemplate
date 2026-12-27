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
package com.mshdabiola.datastore

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import com.mshdabiola.datastore.model.UserPreferences
import com.mshdabiola.datastore.model.toUserPreferences
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class RealUserPreferencesDataSource(
    private val userdata: DataStore<Preferences>,
) : UserPreferencesDataSource {

    override val userPreferences: Flow<UserPreferences> =
        userdata.data.map { it.toUserPreferences() }

    override suspend fun setContrast(contrast: Int) =
        setValue(PrefKeys.CONTRAST, contrast)

    override suspend fun setDarkThemeConfig(darkThemeConfig: Int) =
        setValue(PrefKeys.DARK_THEME_CONFIG, darkThemeConfig)

    override suspend fun setDynamicColorPreference(useDynamicColor: Boolean) =
        setValue(PrefKeys.IS_DYNAMIC_COLOR, useDynamicColor)

    override suspend fun setShouldHideOnboarding(shouldHideOnboarding: Boolean) =
        setValue(PrefKeys.SHOW_BOARDING, shouldHideOnboarding)

    override suspend fun setShouldShowGradientBackground(shouldShowGradientBackground: Boolean) =
        setValue(PrefKeys.SHOW_GRADIENT, shouldShowGradientBackground)

    /**
     * Persistently updates the user's preferred language in the DataStore.
     *
     * @param language The language identifier to store for the user preferences (e.g., a language or locale tag).
     */
    override suspend fun setLanguage(language: String) =
        setValue(PrefKeys.LANGUAGE, language)

    /**
     * Persist the user's preference for receiving updates from pre-release channels.
     *
     * This is a suspend function that updates the stored UserPreferences, setting the
     * `updateFromPreRelease` flag to the provided value.
     *
     * @param updateFromPreRelease true to enable receiving pre-release updates; false to disable.
     */
    override suspend fun setUpdateFromPreRelease(updateFromPreRelease: Boolean) =
        setValue(PrefKeys.UPDATE_PRE_RELEASE, updateFromPreRelease)

    /**
     * Persist the user's preference for showing the update dialog.
     *
     * Updates the stored UserPreferences by setting the `showUpdateDialog` flag.
     *
     * @param showUpdateDialog true to show the update dialog to the user; false to hide it.
     */
    override suspend fun setShowUpdateDialog(showUpdateDialog: Boolean) =
        setValue(PrefKeys.SHOW_UPDATE_DIALOG, showUpdateDialog)

    private suspend fun <T> setValue(key: Preferences.Key<T>, value: T) {
        userdata.edit { preferences ->
            preferences[key] = value
        }
    }
}
