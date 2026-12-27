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
package com.mshdabiola.datastore.model

import androidx.datastore.preferences.core.MutablePreferences
import androidx.datastore.preferences.core.Preferences
import com.mshdabiola.datastore.PrefKeys

/**
 * Class summarizing user interest data
 */
data class UserPreferences(
    val contrast: Int = 0,
    val darkThemeConfig: Int = 0,
    val useDynamicColor: Boolean = false,
    val shouldHideOnboarding: Boolean = false,
    val shouldShowGradientBackground: Boolean = false,
    val language: String = "en-US",
    val updateFromPreRelease: Boolean = false,
    val showUpdateDialog: Boolean = false,
)
fun Preferences.toUserPreferences(): UserPreferences = UserPreferences(
    contrast = this[PrefKeys.CONTRAST] ?: 0,
    darkThemeConfig = this[PrefKeys.DARK_THEME_CONFIG] ?: 0,
    useDynamicColor = this[PrefKeys.IS_DYNAMIC_COLOR] ?: false,
    // Verify whether SHOW_BOARDING means "hide onboarding" or needs !this[PrefKeys.SHOW_BOARDING]
    shouldHideOnboarding = this[PrefKeys.SHOW_BOARDING] ?: false,
    shouldShowGradientBackground = this[PrefKeys.SHOW_GRADIENT] ?: false,
    language = this[PrefKeys.LANGUAGE] ?: "en-US",
    updateFromPreRelease = this[PrefKeys.UPDATE_PRE_RELEASE] ?: false,
    showUpdateDialog = this[PrefKeys.SHOW_UPDATE_DIALOG] ?: false,
)

fun UserPreferences.toPreferences(base: Preferences? = null): Preferences =
    base?.toMutablePreferences()?.apply { writeTo(this) }
        ?: androidx.datastore.preferences.core.mutablePreferencesOf().apply {
            writeTo(this)
        }

fun UserPreferences.writeTo(target: MutablePreferences) {
    target[PrefKeys.CONTRAST] = contrast
    target[PrefKeys.DARK_THEME_CONFIG] = darkThemeConfig
    target[PrefKeys.IS_DYNAMIC_COLOR] = useDynamicColor
    target[PrefKeys.SHOW_BOARDING] = shouldHideOnboarding
    target[PrefKeys.SHOW_GRADIENT] = shouldShowGradientBackground
    target[PrefKeys.LANGUAGE] = language
    target[PrefKeys.UPDATE_PRE_RELEASE] = updateFromPreRelease
    target[PrefKeys.SHOW_UPDATE_DIALOG] = showUpdateDialog
}
