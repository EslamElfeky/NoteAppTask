package com.example.noteapp.utils

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map


private val Context.dataStore by preferencesDataStore("settings")


object ThemePreferences {
    private val KEY_DARK = booleanPreferencesKey("dark_mode")


    suspend fun setDarkMode(context: Context, dark: Boolean) {
        context.dataStore.edit { prefs ->
            prefs[KEY_DARK] = dark
        }
    }


    fun isDarkMode(context: Context): Flow<Boolean> =
        context.dataStore.data.map { prefs -> prefs[KEY_DARK] ?: false }
}