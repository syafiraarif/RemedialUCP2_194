package com.example.remidial_20230140194.room

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [Buku::class, Kategori_buku::class],
    version = 1,
    exportSchema = false
)
abstract class DatabaseBuku : RoomDatabase() {

    abstract fun BukuDao(): BukuDao
    abstract fun KategoriDao(): KategoriDao

    companion object {
        @Volatile
        private var Instance: DatabaseBuku? = null

        fun getDatabase(context: Context): DatabaseBuku {
            return Instance ?: synchronized(this) {
                Room.databaseBuilder(
                    context,
                    DatabaseBuku::class.java,
                    "buku_database"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                    .also { Instance = it }
            }
        }
    }
}
