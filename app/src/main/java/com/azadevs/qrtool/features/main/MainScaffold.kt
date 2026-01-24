package com.azadevs.qrtool.features.main

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.azadevs.qrtool.features.create.CreateScreen
import com.azadevs.qrtool.features.history.HistoryScreen
import com.azadevs.qrtool.features.main.component.AppBottomBar
import com.azadevs.qrtool.features.scan.ScanScreen
import com.azadevs.qrtool.features.settings.SettingsScreen
import com.azadevs.qrtool.features.util.CreateScreenRoute
import com.azadevs.qrtool.features.util.HistoryScreenRoute
import com.azadevs.qrtool.features.util.ScanScreenRoute
import com.azadevs.qrtool.features.util.SettingsScreenRoute

/**
 * Created by : Azamat Kalmurzaev
 * 23/01/26
 */
@Composable
fun MainScaffold() {
    val navController = rememberNavController()
    Scaffold(
        bottomBar = {
            AppBottomBar(
                destination = navController.currentBackStackEntryAsState().value?.destination,
                onNavigate = { route ->
                    navController.navigate(route) {
                        popUpTo(ScanScreenRoute) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                }
            )
        }
    ) { padding ->

        NavHost(
            navController = navController,
            startDestination = ScanScreenRoute,
            modifier = Modifier.padding(padding)
        ) {
            composable<ScanScreenRoute> {
                ScanScreen()
            }
            composable<CreateScreenRoute> {
                CreateScreen()
            }
            composable<HistoryScreenRoute> {
                HistoryScreen()
            }
            composable<SettingsScreenRoute> {
                SettingsScreen()
            }
        }
    }
}
