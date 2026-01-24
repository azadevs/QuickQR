package com.azadevs.qrtool.features.history.component

import android.content.Context
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.azadevs.qrtool.R
import com.azadevs.qrtool.data.local.model.HistoryEntity
import com.azadevs.qrtool.features.util.QrUtils
import com.azadevs.qrtool.features.util.QrUtils.formatTime
import com.azadevs.qrtool.features.util.QrUtils.openIfUrl
import com.azadevs.qrtool.features.util.QrUtils.share

/**
 * Created by : Azamat Kalmurzaev
 * 23/01/26
 */
@Composable
fun HistoryItem(item: HistoryEntity, context: Context) {

    Card(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = "${item.type} • ${formatTime(item.timestamp)}",
                style = MaterialTheme.typography.labelMedium
            )

            Text(item.data, style = MaterialTheme.typography.bodyMedium)

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                TextButton(onClick = { QrUtils.copy(context, item.data) }) {
                    Text(stringResource(R.string.copy))
                }
                TextButton(onClick = { openIfUrl(context, item.data) }) {
                    Text(stringResource(R.string.open))
                }
                TextButton(onClick = { share(context, item.data) }) {
                    Text(stringResource(R.string.share))
                }
            }
        }
    }
}