package com.azadevs.qrtool.features.main.component

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.QrCodeScanner
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hasRoute
import com.azadevs.qrtool.R
import com.azadevs.qrtool.features.main.model.BottomItem
import com.azadevs.qrtool.features.util.CreateScreenRoute
import com.azadevs.qrtool.features.util.HistoryScreenRoute
import com.azadevs.qrtool.features.util.ScanScreenRoute
import com.azadevs.qrtool.features.util.SettingsScreenRoute

/**
 * Created by : Azamat Kalmurzaev
 * 23/01/26
 */
@Composable
fun AppBottomBar(
    destination: NavDestination?, onNavigate: (Any) -> Unit
) {
    val items = listOf(
        BottomItem(ScanScreenRoute, stringResource(R.string.scan), Icons.Default.QrCodeScanner),
        BottomItem(CreateScreenRoute, stringResource(R.string.create), Icons.Default.Add),
        BottomItem(HistoryScreenRoute, stringResource(R.string.history), Icons.Default.History),
        BottomItem(SettingsScreenRoute, stringResource(R.string.settings), Icons.Default.Settings)
    )

    NavigationBar(
        containerColor = MaterialTheme.colorScheme.background,
        contentColor = MaterialTheme.colorScheme.onBackground
    ) {
        items.forEach { item ->
            val selected = when (item.route) {
                ScanScreenRoute -> destination?.hasRoute<ScanScreenRoute>() == true
                CreateScreenRoute -> destination?.hasRoute<CreateScreenRoute>() == true
                HistoryScreenRoute -> destination?.hasRoute<HistoryScreenRoute>() == true
                SettingsScreenRoute -> destination?.hasRoute<SettingsScreenRoute>() == true
                else -> false
            }

            NavigationBarItem(
                selected = selected,
                onClick = { onNavigate(item.route) },
                icon = { Icon(item.icon, contentDescription = item.label) },
                label = { Text(item.label) })
        }
    }
}
