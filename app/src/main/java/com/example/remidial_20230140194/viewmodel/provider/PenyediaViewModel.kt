package com.example.remidial_20230140194.viewmodel.provider

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.remidial_20230140194.repositori.AplikasiBuku
import com.example.remidial_20230140194.viewmodel.buku.BukuViewModel
import com.example.remidial_20230140194.viewmodel.buku.EntryBukuViewModel
import com.example.remidial_20230140194.viewmodel.buku.EditBukuViewModel
import com.example.remidial_20230140194.viewmodel.buku.DetailBukuViewModel
import com.example.remidial_20230140194.viewmodel.kategori.KategoriViewModel
import com.example.remidial_20230140194.viewmodel.kategori.EntryKategoriViewModel
import com.example.remidial_20230140194.viewmodel.kategori.EditKategoriViewModel
import com.example.remidial_20230140194.viewmodel.kategori.DetailKategoriViewModel

object PenyediaViewModel {

    val Factory = viewModelFactory {

        // ===== BUKU =====
        initializer {
            BukuViewModel(
                aplikasiBuku().container.repositoriBuku
            )
        }

        initializer {
            EntryBukuViewModel(
                aplikasiBuku().container.repositoriBuku
            )
        }

        initializer {
            EditBukuViewModel(
                aplikasiBuku().container.repositoriBuku
            )
        }

        initializer {
            DetailBukuViewModel(
                this.createSavedStateHandle(),
                aplikasiBuku().container.repositoriBuku
            )
        }

        // ===== KATEGORI =====
        initializer {
            KategoriViewModel(
                aplikasiBuku().container.repositoriKategori
            )
        }

        initializer {
            EntryKategoriViewModel(
                aplikasiBuku().container.repositoriKategori
            )
        }

        initializer {
            EditKategoriViewModel(
                aplikasiBuku().container.repositoriKategori
            )
        }

        initializer {
            DetailKategoriViewModel(
                this.createSavedStateHandle(),
                aplikasiBuku().container.repositoriKategori
            )
        }
    }
}

fun CreationExtras.aplikasiBuku(): AplikasiBuku =
    (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as AplikasiBuku)
