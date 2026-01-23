package com.azadevs.qrtool.app

import android.app.Application
import com.azadevs.qrtool.di.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

/**
 * Created by : Azamat Kalmurzaev
 * 20/01/26
 */
class QrApp : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@QrApp)
            modules(appModule)
        }
    }
}