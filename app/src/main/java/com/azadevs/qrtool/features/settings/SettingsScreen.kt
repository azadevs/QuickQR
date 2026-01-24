package com.azadevs.qrtool.features.settings

import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.scrollable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.DividerDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.azadevs.qrtool.R
import com.azadevs.qrtool.features.settings.components.SettingSwitch
import com.azadevs.qrtool.features.settings.components.ThemeSelector
import com.azadevs.qrtool.features.settings.viewmodel.SettingsViewModel
import org.koin.androidx.compose.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    viewModel: SettingsViewModel = koinViewModel()
) {
    val vibration by viewModel.vibration.collectAsState()
    val sound by viewModel.sound.collectAsState()
    val autoOpen by viewModel.autoOpenLinks.collectAsState()
    val theme by viewModel.theme.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.settings)) },
                windowInsets = WindowInsets(0),
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp)
                .scrollable(rememberScrollState(), orientation = Orientation.Vertical),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            Text("General", style = MaterialTheme.typography.titleMedium)

            SettingSwitch(
                title = stringResource(R.string.vibration_on_scan),
                checked = vibration,
                onCheckedChange = viewModel::setVibration
            )

            SettingSwitch(
                title = stringResource(R.string.sound_on_scan),
                checked = sound,
                onCheckedChange = viewModel::setSound
            )

            HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)

            Text(
                text = stringResource(R.string.appearance),
                style = MaterialTheme.typography.titleMedium
            )

            ThemeSelector(
                current = theme,
                onSelect = { mode ->
                    viewModel.setTheme(mode)
                }
            )

            HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)

            Text(
                text = stringResource(R.string.scan_behavior),
                style = MaterialTheme.typography.titleMedium
            )

            SettingSwitch(
                title = stringResource(R.string.auto_open_links),
                checked = autoOpen,
                onCheckedChange = viewModel::setAutoOpenLinks
            )
        }
    }
}

