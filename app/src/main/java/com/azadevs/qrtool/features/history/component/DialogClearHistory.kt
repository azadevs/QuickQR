package com.azadevs.qrtool.features.history.component

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.azadevs.qrtool.R

/**
 * Created by : Azamat Kalmurzaev
 * 23/01/26
 */
@Composable
fun DialogClearHistory(
    onDismiss: () -> Unit, onClear: () -> Unit,
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(text = stringResource(R.string.clear))
        },
        text = {
            Text(text = stringResource(R.string.clear_history_desc))
        },
        confirmButton = {
            TextButton(onClick = onClear) {
                Text(stringResource(R.string.clear))
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(stringResource(R.string.cancel))
            }
        }
    )
}