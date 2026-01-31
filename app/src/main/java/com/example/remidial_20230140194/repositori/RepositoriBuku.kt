package com.example.remidial_20230140194.repositori

import com.example.remidial_20230140194.room.Buku
import com.example.remidial_20230140194.room.BukuDao
import kotlinx.coroutines.flow.Flow

interface RepositoriBuku {

    fun getAllBukuStream(): Flow<List<Buku>>

    suspend fun insertBuku(buku: Buku)

    fun getBukuStream(id: Int): Flow<Buku?>

    suspend fun deleteBuku(buku: Buku)

    suspend fun updateBuku(buku: Buku)

    suspend fun softDeleteBuku(id: Int)
}

class OfflineRepositoriBuku(
    private val bukuDao: BukuDao
) : RepositoriBuku {

    override fun getAllBukuStream(): Flow<List<Buku>> =
        bukuDao.getAllBuku()

    override suspend fun insertBuku(buku: Buku) =
        bukuDao.insert(buku)

    override fun getBukuStream(id: Int): Flow<Buku?> =
        bukuDao.getBuku(id)

    override suspend fun deleteBuku(buku: Buku) =
        bukuDao.delete(buku)

    override suspend fun updateBuku(buku: Buku) =
        bukuDao.update(buku)

    override suspend fun softDeleteBuku(id: Int) =
        bukuDao.softDeleteBuku(id)
}
