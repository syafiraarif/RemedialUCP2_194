package com.example.remidial_20230140194.room

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "tblBuku",
    foreignKeys = [
        ForeignKey(
            entity = Kategori_buku::class,
            parentColumns = ["id_kategori"],
            childColumns = ["id_kategori"],
            onDelete = ForeignKey.SET_NULL
        )
    ]
)
data class Buku(
    @PrimaryKey(autoGenerate = true)
    val id_buku: Int = 0,

    val judul: String,
    val pengarang: String,
    val tahun_terbit: Int,
    val status: String,

    val id_kategori: Int?,
    val is_deleted: Boolean = false
)
