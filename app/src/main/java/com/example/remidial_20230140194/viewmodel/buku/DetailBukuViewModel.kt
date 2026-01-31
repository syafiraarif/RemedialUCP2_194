package com.example.remidial_20230140194.viewmodel.buku

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.remidial_20230140194.repositori.RepositoriBuku
import com.example.remidial_20230140194.view.route.DestinasiDetailBuku
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class DetailBukuViewModel(
    savedStateHandle: SavedStateHandle,
    private val repo: RepositoriBuku
) : ViewModel() {

    private val idBuku: Int = savedStateHandle[DestinasiDetailBuku.argId] ?: 0

    val uiState: StateFlow<BukuDetailUiState> =
        repo.getBukuStream(idBuku)
            .filterNotNull()
            .map {
                BukuDetailUiState(detail = it.toDetail())
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(TIMEOUT_MILLIS),
                initialValue = BukuDetailUiState()
            )

    fun deleteBuku() = viewModelScope.launch {
        repo.softDeleteBuku(uiState.value.detail.id_buku)
    }


    companion object {
        private const val TIMEOUT_MILLIS = 5_000L
    }
}

data class BukuDetailUiState(
    val detail: BukuDetail = BukuDetail()
)
