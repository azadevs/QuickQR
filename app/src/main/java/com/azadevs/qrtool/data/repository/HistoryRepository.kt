package com.azadevs.qrtool.data.repository

import com.azadevs.qrtool.data.local.dao.HistoryDao
import com.azadevs.qrtool.data.local.model.HistoryEntity
import kotlinx.coroutines.flow.Flow

/**
 * Created by : Azamat Kalmurzaev
 * 20/01/26
 */
class HistoryRepository(
    private val dao: HistoryDao
) {
    suspend fun upsert(entity: HistoryEntity) = dao.upsert(entity)

    fun getAll(): Flow<List<HistoryEntity>> = dao.getAll()

    suspend fun clear() = dao.clear()

}