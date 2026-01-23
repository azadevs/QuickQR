package com.azadevs.qrtool.di

/**
 * Created by : Azamat Kalmurzaev
 * 20/01/26
 */
import androidx.room.Room
import com.azadevs.qrtool.data.local.AppDatabase
import com.azadevs.qrtool.data.repository.HistoryRepository
import com.azadevs.qrtool.features.create.viewmodel.CreateViewModel
import com.azadevs.qrtool.features.scan.viewmodel.ScanViewModel
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val appModule = module {

    single {
        Room.databaseBuilder(
            androidContext(),
            AppDatabase::class.java,
            "qr_db"
        ).build()
    }

    single { get<AppDatabase>().historyDao() }

    single { HistoryRepository(get()) }

    viewModel { ScanViewModel(get()) }

    viewModel { CreateViewModel(get()) }
}
