package com.example.remidial_20230140194.room

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface BukuDao {

    @Query("SELECT * FROM tblBuku WHERE is_deleted = 0 ORDER BY judul ASC")
    fun getAllBuku(): Flow<List<Buku>>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(buku: Buku)

    @Query("SELECT * FROM tblBuku WHERE id_buku = :id")
    fun getBuku(id: Int): Flow<Buku?>

    @Update
    suspend fun update(buku: Buku)

    @Delete
    suspend fun delete(buku: Buku)

    @Query("UPDATE tblBuku SET is_deleted = 1 WHERE id_buku = :id")
    suspend fun softDeleteBuku(id: Int)

    @Query("SELECT * FROM tblBuku WHERE id_kategori = :idKategori AND status = 'dipinjam'")
    suspend fun cekBukuDipinjam(idKategori: Int): List<Buku>

    @Query("UPDATE tblBuku SET id_kategori = NULL WHERE id_kategori = :idKategori")
    suspend fun setTanpaKategori(idKategori: Int)
}
