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

import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey

object PrefKeys {
    val DARK_THEME_CONFIG = intPreferencesKey("dark_theme_config")
    val IS_DYNAMIC_COLOR = booleanPreferencesKey("is_dynamic_color")
    val CONTRAST = intPreferencesKey("contrast")
    val SHOW_GRADIENT = booleanPreferencesKey("show_gradient")
    val LANGUAGE = stringPreferencesKey("language")
    val UPDATE_PRE_RELEASE = booleanPreferencesKey("update_pre_release")
    val SHOW_UPDATE_DIALOG = booleanPreferencesKey("show_update_dialog")
    val SHOW_BOARDING = booleanPreferencesKey("show_boarding")
    val LEGACY_ANDROID_SETTINGS_MIGRATED =
        booleanPreferencesKey("legacy_android_settings_migrated")
}
