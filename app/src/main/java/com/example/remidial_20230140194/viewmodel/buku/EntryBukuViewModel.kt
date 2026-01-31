package com.example.remidial_20230140194.viewmodel.buku

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.remidial_20230140194.repositori.RepositoriBuku
import kotlinx.coroutines.launch

class EntryBukuViewModel(
    private val repo: RepositoriBuku
) : ViewModel() {

    var uiState by mutableStateOf(BukuDetail())
        private set

    fun updateState(newState: BukuDetail) {
        uiState = newState.copy(
            isValid = newState.judul.isNotBlank() &&
                    newState.pengarang.isNotBlank() &&
                    newState.status.isNotBlank()
        )
    }

    fun insert(onDone: () -> Unit = {}) = viewModelScope.launch {
        if (uiState.isValid) {
            repo.insertBuku(uiState.toEntity())
            onDone()
        }
    }
}
