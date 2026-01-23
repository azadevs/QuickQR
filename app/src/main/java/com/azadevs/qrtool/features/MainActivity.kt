package com.azadevs.qrtool.features

import android.app.Activity
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.core.view.WindowCompat
import com.azadevs.qrtool.core.ui.theme.AppTheme
import com.azadevs.qrtool.core.ui.theme.DarkBackground
import com.azadevs.qrtool.core.ui.theme.LightBackground
import com.azadevs.qrtool.features.main.MainScaffold
import com.azadevs.qrtool.features.settings.viewmodel.SettingsViewModel
import com.azadevs.qrtool.features.util.AppThemeMode
import org.koin.androidx.compose.koinViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        val splash = installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val settings: SettingsViewModel = koinViewModel()
            val themeState = settings.theme.collectAsState(initial = null)

            splash.setKeepOnScreenCondition {
                themeState.value == null
            }
            val theme = themeState.value ?: AppThemeMode.SYSTEM

            val isDark = when (theme) {
                AppThemeMode.DARK -> true
                AppThemeMode.LIGHT -> false
                AppThemeMode.SYSTEM -> isSystemInDarkTheme()
            }

            val view = LocalView.current
            SideEffect {
                val window = (view.context as Activity).window
                val controller = WindowCompat.getInsetsController(window, view)

                controller.isAppearanceLightStatusBars = !isDark
                controller.isAppearanceLightNavigationBars = !isDark

                window.statusBarColor = if (isDark) {
                    DarkBackground.toArgb()
                } else {
                    LightBackground.toArgb()
                }

                window.navigationBarColor = if (isDark) {
                    DarkBackground.toArgb()
                } else {
                    LightBackground.toArgb()
                }
            }

            AppTheme(darkTheme = isDark) {
                MainScaffold()
            }
        }
    }

}