package com.azadevs.qrtool.features.util

import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import androidx.core.content.FileProvider
import com.azadevs.qrtool.R
import java.io.File
import java.io.FileOutputStream
/**
 * Created by : Azamat Kalmurzaev
 * 23/01/26
 */

object ShareUtil {

    fun shareBitmap(context: Context, bitmap: Bitmap) {
        val cacheDir = File(context.cacheDir, "images")
        cacheDir.mkdirs()

        val file = File(cacheDir, "qr_${System.currentTimeMillis()}.png")
        FileOutputStream(file).use { out ->
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, out)
        }

        val uri = FileProvider.getUriForFile(
            context,
            "${context.packageName}.provider",
            file
        )

        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "image/png"
            putExtra(Intent.EXTRA_STREAM, uri)
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }

        context.startActivity(Intent.createChooser(intent, context.getString(R.string.share)))
    }
}
