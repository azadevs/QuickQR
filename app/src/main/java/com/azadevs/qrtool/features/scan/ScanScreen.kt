package com.azadevs.qrtool.features.scan

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.azadevs.qrtool.R
import com.azadevs.qrtool.features.scan.component.CameraPreview
import com.azadevs.qrtool.features.scan.component.ResultCard
import com.azadevs.qrtool.features.scan.component.rememberCameraPermissionState
import com.azadevs.qrtool.features.scan.viewmodel.ScanViewModel
import org.koin.androidx.compose.koinViewModel

/**
 * Created by : Azamat Kalmurzaev
 * 20/01/26
 */

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScanScreen(
    onGoCreate: () -> Unit,
    onGoHistory: () -> Unit,
    onGoSettings: () -> Unit,
    viewModel: ScanViewModel = koinViewModel()
) {
    val (hasPermission, requestPermission) = rememberCameraPermissionState()
    val result by viewModel.result.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.scan_qr)) },
                actions = {
                    TextButton(onClick = onGoHistory) { Text(stringResource(R.string.history)) }
                    TextButton(onClick = onGoSettings) { Text(stringResource(R.string.settings)) }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onGoCreate) { Text("+") }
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
                .padding(padding)
                .fillMaxSize()
        ) {
            val analyzer = remember {
                QrAnalyzer { value ->
                    viewModel.onQrDetected(value)
                }
            }

            CameraPreview(
                modifier = Modifier.fillMaxSize(),
                analyzer = analyzer
            )

            ScanOverlay(modifier = Modifier.fillMaxSize())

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

@Composable
private fun PermissionUi(
    modifier: Modifier = Modifier,
    onRequest: () -> Unit
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(stringResource(R.string.camera_permission_required), style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(8.dp))
        Text(stringResource(R.string.please_grant_camera_permission_to_scan_qr_codes))
        Spacer(Modifier.height(16.dp))
        Button(onClick = onRequest) {
            Text("Allow Camera")
        }
    }
}

@Composable
private fun ScanOverlay(modifier: Modifier = Modifier) {
    Box(modifier) {
        Box(
            modifier = Modifier
                .align(Alignment.Center)
                .size(240.dp)
                .background(
                    color = MaterialTheme.colorScheme.surface.copy(alpha = 0.08f),
                    shape = RoundedCornerShape(24.dp)
                )
        )
        Text(
            text = stringResource(R.string.scan_qr_code),
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 24.dp),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onBackground
        )
    }
}



