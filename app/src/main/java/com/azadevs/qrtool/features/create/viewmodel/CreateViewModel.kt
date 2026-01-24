package com.azadevs.qrtool.features.create.viewmodel

import android.graphics.Bitmap
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.azadevs.qrtool.core.model.DocumentType
import com.azadevs.qrtool.core.util.QrUtil
import com.azadevs.qrtool.data.local.model.HistoryEntity
import com.azadevs.qrtool.data.repository.HistoryRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
/**
 * Created by : Azamat Kalmurzaev
 * 23/01/26
 */
class CreateViewModel(
    private val historyRepository: HistoryRepository
) : ViewModel() {

    private val _input = MutableStateFlow("")
    val input: StateFlow<String> = _input.asStateFlow()

    private val _bitmap = MutableStateFlow<Bitmap?>(null)
    val bitmap: StateFlow<Bitmap?> = _bitmap.asStateFlow()

    fun onInputChange(text: String) {
        _input.value = text
    }

    fun generate() {
        if (_input.value.isBlank()) return
        _bitmap.value = QrUtil.generateQrBitmap(_input.value)
    }

    fun saveToHistory() {
        val value = _input.value
        if (value.isBlank()) return

        val now = System.currentTimeMillis()
        viewModelScope.launch {
            historyRepository.upsert(
                HistoryEntity(
                    type = DocumentType.CREATE.name,
                    data = value,
                    timestamp = now
                )
            )
        }
    }

    fun clear() {
        _bitmap.value = null
        _input.value = ""
    }
}
