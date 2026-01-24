package com.azadevs.qrtool.features.settings.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.azadevs.qrtool.R
import com.azadevs.qrtool.features.util.AppThemeMode

@Composable
fun ThemeSelector(
    current: AppThemeMode,
    onSelect: (AppThemeMode) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        ThemeOption(stringResource(R.string.system), current == AppThemeMode.SYSTEM) {
            onSelect(AppThemeMode.SYSTEM)
        }
        ThemeOption(
            text = stringResource(R.string.light),
            selected = current == AppThemeMode.LIGHT
        ) {
            onSelect(AppThemeMode.LIGHT)
        }
        ThemeOption(text = stringResource(R.string.dark), selected = current == AppThemeMode.DARK) {
            onSelect(AppThemeMode.DARK)
        }
    }
}
