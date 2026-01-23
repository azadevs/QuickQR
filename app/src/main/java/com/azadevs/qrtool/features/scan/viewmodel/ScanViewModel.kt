package com.azadevs.qrtool.features.scan.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.azadevs.qrtool.core.model.DocumentType
import com.azadevs.qrtool.data.local.model.HistoryEntity
import com.azadevs.qrtool.data.repository.HistoryRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * Created by : Azamat Kalmurzaev
 * 20/01/26
 */
class ScanViewModel(
    private val historyRepository: HistoryRepository
) : ViewModel() {

    private val _result = MutableStateFlow<String?>(null)
    val result: StateFlow<String?> = _result.asStateFlow()
    private var lastSavedValue: String? = null
    private var lastSavedAt: Long = 0L

    fun onQrDetected(value: String) {
        _result.value = value
        val now = System.currentTimeMillis()
        val sameAsLast = (value == lastSavedValue)
        val tooSoon = (now - lastSavedAt) < 1200
        if (sameAsLast && tooSoon) return
        lastSavedValue = value
        lastSavedAt = now
        viewModelScope.launch {
            historyRepository.upsert(
                HistoryEntity(
                    type = DocumentType.SCAN.name,
                    data = value,
                    timestamp = now
                )
            )
        }
    }

    fun clearResult() {
        _result.value = null
    }
}
