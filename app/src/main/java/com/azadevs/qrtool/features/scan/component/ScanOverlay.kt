package com.azadevs.qrtool.features.scan.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.azadevs.qrtool.R

@Composable
fun ScanOverlay(modifier: Modifier = Modifier) {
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