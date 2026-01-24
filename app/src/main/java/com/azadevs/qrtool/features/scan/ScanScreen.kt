package com.azadevs.qrtool.features.scan

import android.content.Context
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FlashOff
import androidx.compose.material.icons.filled.FlashOn
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.azadevs.qrtool.R
import com.azadevs.qrtool.features.scan.component.CameraPreview
import com.azadevs.qrtool.features.scan.component.PermissionUi
import com.azadevs.qrtool.features.scan.component.ResultCard
import com.azadevs.qrtool.features.scan.component.ScanOverlay
import com.azadevs.qrtool.features.scan.component.rememberCameraPermissionState
import com.azadevs.qrtool.features.scan.viewmodel.ScanViewModel
import com.azadevs.qrtool.features.settings.viewmodel.SettingsViewModel
import com.azadevs.qrtool.features.util.QrAnalyzer
import com.azadevs.qrtool.features.util.QrUtils.openIfUrl
import com.azadevs.qrtool.features.util.QrUtils.playBeep
import com.azadevs.qrtool.features.util.QrUtils.vibrate
import org.koin.androidx.compose.koinViewModel

/**
 * Created by : Azamat Kalmurzaev
 * 20/01/26
 */

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScanScreen(
    viewModel: ScanViewModel = koinViewModel(),
    viewModelSettings: SettingsViewModel = koinViewModel()
) {
    val vibration by viewModelSettings.vibration.collectAsState()
    val sound by viewModelSettings.sound.collectAsState()
    val autoOpen by viewModelSettings.autoOpenLinks.collectAsState()
    val (hasPermission, requestPermission) = rememberCameraPermissionState()
    val result by viewModel.result.collectAsState()
    val context = LocalContext.current
    var flashOn by remember {
        mutableStateOf(false)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.scan_qr)) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                ),
                windowInsets = WindowInsets(0)
            )
        }
    ) { padding ->
        if (!hasPermission) {
            PermissionUi(
                modifier = Modifier.padding(padding),
                onRequest = requestPermission
            )
            return@Scaffold
        }
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    top = padding.calculateTopPadding()
                )
        ) {
            val analyzer = remember {
                QrAnalyzer { value ->
                    onQrDetected(value, viewModel, vibration, sound, autoOpen, context)
                }
            }

            CameraPreview(
                modifier = Modifier.fillMaxSize(),
                analyzer = analyzer,
                flashOn
            )

            ScanOverlay(modifier = Modifier.fillMaxSize())

            Box(
                modifier = Modifier
                    .padding(12.dp)
                    .clip(CircleShape)
                    .clickable(
                        onClick = {
                            flashOn = !flashOn
                        }
                    )
                    .background(
                        color = MaterialTheme.colorScheme.surfaceContainerHighest,
                        shape = CircleShape
                    )
                    .padding(8.dp)
                    .align(Alignment.TopEnd),
            ) {
                Icon(
                    imageVector = if (flashOn)
                        Icons.Filled.FlashOn
                    else
                        Icons.Filled.FlashOff,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier.size(16.dp)
                )
            }

            if (result != null) {
                ResultCard(
                    modifier = Modifier.align(Alignment.BottomCenter),
                    value = result!!,
                    onDismiss = { viewModel.clearResult() }
                )
            }
        }
    }
}

fun onQrDetected(
    value: String,
    viewModel: ScanViewModel,
    vibration: Boolean,
    sound: Boolean,
    autoOpen: Boolean,
    context: Context
) {
    viewModel.onQrDetected(value)

    if (vibration) vibrate(context)
    if (sound) playBeep(context)

    if (autoOpen && value.startsWith("http")) {
        openIfUrl(context, value)
    }
}






