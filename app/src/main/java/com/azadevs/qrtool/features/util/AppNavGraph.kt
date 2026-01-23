package com.azadevs.qrtool.features.util

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.azadevs.qrtool.features.scan.ScanScreen

/**
 * Created by : Azamat Kalmurzaev
 * 20/01/26
 */
@Composable
fun AppNavGraph() {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = ScanScreenRoute,
    ) {
        composable<ScanScreenRoute> {
            ScanScreen(
                onGoCreate = {  },
                onGoHistory = {  },
                onGoSettings = {  }
            )
        }
    }
}