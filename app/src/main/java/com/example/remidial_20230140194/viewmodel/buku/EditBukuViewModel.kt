package com.example.remidial_20230140194.viewmodel.buku

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.remidial_20230140194.repositori.RepositoriBuku
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class EditBukuViewModel(
    private val repo: RepositoriBuku
) : ViewModel() {

    var uiState by mutableStateOf(BukuDetail())
        private set

    // ✅ TAMBAHKAN INI (sama seperti EntryBukuViewModel)
    fun updateState(newState: BukuDetail) {
        uiState = newState.copy(
            isValid = newState.judul.isNotBlank() &&
                    newState.pengarang.isNotBlank() &&
                    newState.status.isNotBlank() &&
                    newState.tahun_terbit > 0
        )
    }

    fun load(id: Int) = viewModelScope.launch {
        repo.getBukuStream(id)
            .filterNotNull()
            .first()
            .let { buku ->
                uiState = buku.toDetail()
            }
    }

    fun update(onDone: () -> Unit = {}) = viewModelScope.launch {
        if (uiState.isValid) {
            repo.updateBuku(uiState.toEntity())
            onDone()
        }
    }
}
