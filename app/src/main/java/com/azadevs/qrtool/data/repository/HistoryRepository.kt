package com.azadevs.qrtool.data.repository

import com.azadevs.qrtool.data.local.dao.HistoryDao
import com.azadevs.qrtool.data.local.model.HistoryEntity

/**
 * Created by : Azamat Kalmurzaev
 * 20/01/26
 */
class HistoryRepository(
    private val dao: HistoryDao
) {
    suspend fun upsert(entity: HistoryEntity) = dao.upsert(entity)

    suspend fun getAll(): List<HistoryEntity> = dao.getAll()

    suspend fun getById(id: Int): HistoryEntity = dao.getById(id)
}