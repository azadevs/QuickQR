package com.azadevs.qrtool.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.azadevs.qrtool.data.local.dao.HistoryDao
import com.azadevs.qrtool.data.local.model.HistoryEntity

/**
 * Created by : Azamat Kalmurzaev
 * 20/01/26
 */
@Database(entities = [HistoryEntity::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun historyDao(): HistoryDao
}