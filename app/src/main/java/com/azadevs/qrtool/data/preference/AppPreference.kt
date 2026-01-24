package com.azadevs.qrtool.data.preference

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

/**
 * Created by : Azamat Kalmurzaev
 * 23/01/26
 */
private val Context.dataStore by preferencesDataStore(name = "settings")

class AppPreferences(private val context: Context) {

    val vibration: Flow<Boolean> =
        context.dataStore.data.map { it[VIBRATION] ?: true }

    val sound: Flow<Boolean> =
        context.dataStore.data.map { it[SOUND] ?: true }

    val autoOpen: Flow<Boolean> =
        context.dataStore.data.map { it[AUTO_OPEN] ?: false }

    val theme: Flow<String> =
        context.dataStore.data.map { it[THEME] ?: "SYSTEM" }

    suspend fun setVibration(value: Boolean) {
        context.dataStore.edit { it[VIBRATION] = value }
    }

    suspend fun setSound(value: Boolean) {
        context.dataStore.edit { it[SOUND] = value }
    }

    suspend fun setAutoOpen(value: Boolean) {
        context.dataStore.edit { it[AUTO_OPEN] = value }
    }

    suspend fun setTheme(value: String) {
        context.dataStore.edit { it[THEME] = value }
    }

    companion object {
        private val VIBRATION = booleanPreferencesKey("vibration")
        private val SOUND = booleanPreferencesKey("sound")
        private val AUTO_OPEN = booleanPreferencesKey("auto_open")
        private val THEME = stringPreferencesKey("theme")
    }

}
