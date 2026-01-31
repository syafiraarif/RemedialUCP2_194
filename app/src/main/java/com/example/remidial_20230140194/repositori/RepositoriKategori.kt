package com.example.remidial_20230140194.repositori

import com.example.remidial_20230140194.room.KategoriDao
import com.example.remidial_20230140194.room.Kategori_buku
import kotlinx.coroutines.flow.Flow

interface RepositoriKategori {

    fun getAllKategoriStream(): Flow<List<Kategori_buku>>

    fun getKategoriStream(id: Int): Flow<Kategori_buku?>

    suspend fun insertKategori(kategori: Kategori_buku)

    suspend fun updateKategori(kategori: Kategori_buku)

    suspend fun deleteKategori(kategori: Kategori_buku)

    suspend fun softDeleteKategori(id: Int)
}

class OfflineRepositoriKategori(
    private val kategoriDao: KategoriDao
) : RepositoriKategori {

    override fun getAllKategoriStream(): Flow<List<Kategori_buku>> =
        kategoriDao.getAllKategori()

    override fun getKategoriStream(id: Int): Flow<Kategori_buku?> =
        kategoriDao.getKategori(id)

    override suspend fun insertKategori(kategori: Kategori_buku) =
        kategoriDao.insert(kategori)

    override suspend fun updateKategori(kategori: Kategori_buku) =
        kategoriDao.update(kategori)

    override suspend fun deleteKategori(kategori: Kategori_buku) =
        kategoriDao.delete(kategori)

    override suspend fun softDeleteKategori(id: Int) =
        kategoriDao.softDeleteKategori(id)
}
