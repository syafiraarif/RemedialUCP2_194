package com.example.remidial_20230140194.viewmodel.kategori

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.remidial_20230140194.repositori.RepositoriKategori
import com.example.remidial_20230140194.room.Kategori_buku
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class KategoriViewModel(
    private val repo: RepositoriKategori
) : ViewModel() {

    companion object {
        private const val TIMEOUT = 5000L
    }

    val uiState: StateFlow<KategoriListUiState> =
        repo.getAllKategoriStream()
            .map { KategoriListUiState(listKategori = it) }
            .stateIn(
                viewModelScope,
                SharingStarted.WhileSubscribed(TIMEOUT),
                KategoriListUiState()
            )

    fun delete(kategori: Kategori_buku) = viewModelScope.launch {
        repo.deleteKategori(kategori)
    }
}

data class KategoriListUiState(
    val listKategori: List<Kategori_buku> = emptyList()
)
