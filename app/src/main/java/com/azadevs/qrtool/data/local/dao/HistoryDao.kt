package com.azadevs.qrtool.data.local.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.azadevs.qrtool.data.local.model.HistoryEntity
import kotlinx.coroutines.flow.Flow

/**
 * Created by : Azamat Kalmurzaev
 * 20/01/26
 */
@Dao
interface HistoryDao {

    @Query("SELECT * FROM history ORDER BY timestamp DESC")
    fun getAll(): Flow<List<HistoryEntity>>

    @Query("SELECT * FROM history WHERE id = :id")
    suspend fun getById(id: Int): HistoryEntity

    @Upsert
    suspend fun upsert(historyEntity: HistoryEntity)

    @Query("DELETE FROM history")
    suspend fun clear()

}