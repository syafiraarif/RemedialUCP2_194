package com.example.remidial_20230140194.viewmodel.kategori

import com.example.remidial_20230140194.room.Kategori_buku

data class KategoriDetail(
    val id_kategori: Int = 0,
    val nama_kategori: String = "",
    val parent_id: Int? = null,
    val isValid: Boolean = false
)

fun Kategori_buku.toDetail() = KategoriDetail(
    id_kategori = id_kategori,
    nama_kategori = nama_kategori,
    parent_id = parent_id,
    isValid = true
)

fun KategoriDetail.toEntity() = Kategori_buku(
    id_kategori = id_kategori,
    nama_kategori = nama_kategori,
    parent_id = parent_id,
    is_deleted = false
)
