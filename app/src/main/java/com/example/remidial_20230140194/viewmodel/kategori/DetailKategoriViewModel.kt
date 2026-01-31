package com.example.remidial_20230140194.viewmodel.kategori

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.remidial_20230140194.repositori.RepositoriKategori
import com.example.remidial_20230140194.view.route.DestinasiDetailKategori
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class DetailKategoriViewModel(
    savedStateHandle: SavedStateHandle,
    private val repo: RepositoriKategori
) : ViewModel() {

    private val idKategori: Int = savedStateHandle[DestinasiDetailKategori.argId] ?: 0

    val uiState: StateFlow<KategoriDetailUiState> =
        repo.getKategoriStream(idKategori)
            .filterNotNull()
            .map {
                KategoriDetailUiState(detail = it.toDetail())
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(TIMEOUT_MILLIS),
                initialValue = KategoriDetailUiState()
            )

    fun deleteKategori() = viewModelScope.launch {
        repo.deleteKategori(uiState.value.detail.toEntity())

    }

    companion object {
        private const val TIMEOUT_MILLIS = 5_000L
    }
}

data class KategoriDetailUiState(
    val detail: KategoriDetail = KategoriDetail()
)
