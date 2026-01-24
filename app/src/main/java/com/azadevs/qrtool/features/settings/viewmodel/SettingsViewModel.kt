package com.azadevs.qrtool.features.settings.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.azadevs.qrtool.data.preference.AppPreferences
import com.azadevs.qrtool.features.util.AppThemeMode
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
/**
 * Created by : Azamat Kalmurzaev
 * 23/01/26
 */
class SettingsViewModel(
    private val prefs: AppPreferences
) : ViewModel() {

    val vibration = prefs.vibration.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(), true
    )

    val sound = prefs.sound.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(), true
    )

    val autoOpenLinks = prefs.autoOpen.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(), false
    )

    val theme = prefs.theme
        .map { AppThemeMode.valueOf(it) }
        .stateIn(
            viewModelScope, SharingStarted.WhileSubscribed(), AppThemeMode.SYSTEM
        )

    fun setVibration(value: Boolean) =
        viewModelScope.launch { prefs.setVibration(value) }

    fun setSound(value: Boolean) =
        viewModelScope.launch { prefs.setSound(value) }

    fun setAutoOpenLinks(value: Boolean) =
        viewModelScope.launch { prefs.setAutoOpen(value) }

    fun setTheme(value: AppThemeMode) =
        viewModelScope.launch { prefs.setTheme(value.name) }
}
