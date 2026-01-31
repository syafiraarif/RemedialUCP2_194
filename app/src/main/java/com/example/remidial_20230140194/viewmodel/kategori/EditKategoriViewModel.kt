package com.example.remidial_20230140194.viewmodel.kategori

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.remidial_20230140194.repositori.RepositoriKategori
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class EditKategoriViewModel(
    private val repo: RepositoriKategori
) : ViewModel() {

    var uiState by mutableStateOf(KategoriDetail())
        private set

    fun updateState(newState: KategoriDetail) {
        uiState = newState.copy(
            isValid = newState.nama_kategori.isNotBlank()
        )
    }

    fun load(id: Int) = viewModelScope.launch {
        repo.getKategoriStream(id)
            .filterNotNull()
            .first()
            .let { kategori ->
                uiState = kategori.toDetail()
            }
    }

    fun update(onDone: () -> Unit = {}) = viewModelScope.launch {
        if (uiState.isValid) {
            repo.updateKategori(uiState.toEntity())
            onDone()
        }
    }
}
