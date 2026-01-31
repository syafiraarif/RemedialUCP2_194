package com.example.remidial_20230140194.room

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tblKategori")
data class Kategori_buku(
    @PrimaryKey(autoGenerate = true)
    val id_kategori: Int = 0,

    val nama_kategori: String,

    val parent_id: Int? = null,

    val is_deleted: Boolean = false
)
