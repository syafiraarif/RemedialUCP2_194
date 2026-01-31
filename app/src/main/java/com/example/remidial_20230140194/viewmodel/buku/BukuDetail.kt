package com.example.remidial_20230140194.viewmodel.buku


import com.example.remidial_20230140194.room.Buku

data class BukuDetail(
    val id_buku: Int = 0,
    val judul: String = "",
    val pengarang: String = "",
    val tahun_terbit: Int = 0,
    val status: String = "",
    val id_kategori: Int? = null,
    val isValid: Boolean = false
)

fun Buku.toDetail() = BukuDetail(
    id_buku = id_buku,
    judul = judul,
    pengarang = pengarang,
    tahun_terbit = tahun_terbit,
    status = status,
    id_kategori = id_kategori,
    isValid = true
)

fun BukuDetail.toEntity() = Buku(
    id_buku = id_buku,
    judul = judul,
    pengarang = pengarang,
    tahun_terbit = tahun_terbit,
    status = status,
    id_kategori = id_kategori,
    is_deleted = false
)
