package com.example.remidial_20230140194.room

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface KategoriDao {

    @Query("SELECT * FROM tblKategori WHERE is_deleted = 0 ORDER BY nama_kategori ASC")
    fun getAllKategori(): Flow<List<Kategori_buku>>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(kategori: Kategori_buku)

    @Query("SELECT * FROM tblKategori WHERE id_kategori = :id")
    fun getKategori(id: Int): Flow<Kategori_buku?>

    @Update
    suspend fun update(kategori: Kategori_buku)

    @Delete
    suspend fun delete(kategori: Kategori_buku)

    @Query("UPDATE tblKategori SET is_deleted = 1 WHERE id_kategori = :id")
    suspend fun softDeleteKategori(id: Int)
}
