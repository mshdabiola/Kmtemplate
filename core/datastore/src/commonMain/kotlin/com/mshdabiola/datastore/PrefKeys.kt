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

}
