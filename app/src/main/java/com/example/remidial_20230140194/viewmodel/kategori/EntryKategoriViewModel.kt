package com.example.remidial_20230140194.viewmodel.kategori

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.remidial_20230140194.repositori.RepositoriKategori
import kotlinx.coroutines.launch

class EntryKategoriViewModel(
    private val repo: RepositoriKategori
) : ViewModel() {

    var uiState by mutableStateOf(KategoriDetail())
        private set

    fun updateState(newState: KategoriDetail) {
        uiState = newState.copy(
            isValid = newState.nama_kategori.isNotBlank()
        )
    }

    fun insert(onDone: () -> Unit = {}) = viewModelScope.launch {
        if (uiState.isValid) {
            repo.insertKategori(uiState.toEntity())
            onDone()
        }
    }
}
