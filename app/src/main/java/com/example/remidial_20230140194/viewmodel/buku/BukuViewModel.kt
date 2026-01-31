package com.example.remidial_20230140194.viewmodel.buku

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.remidial_20230140194.repositori.RepositoriBuku
import com.example.remidial_20230140194.room.Buku
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class BukuViewModel(
    private val repo: RepositoriBuku
) : ViewModel() {

    companion object {
        private const val TIMEOUT = 5000L
    }

    val uiState: StateFlow<BukuListUiState> =
        repo.getAllBukuStream()
            .map { BukuListUiState(listBuku = it) }
            .stateIn(
                viewModelScope,
                SharingStarted.WhileSubscribed(TIMEOUT),
                BukuListUiState()
            )

    fun delete(buku: Buku) = viewModelScope.launch {
        repo.deleteBuku(buku)
    }
}

data class BukuListUiState(
    val listBuku: List<Buku> = emptyList()
)
