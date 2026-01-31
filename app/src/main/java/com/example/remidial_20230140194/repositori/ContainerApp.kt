package com.example.remidial_20230140194.repositori

import android.app.Application
import android.content.Context
import com.example.remidial_20230140194.room.DatabaseBuku

interface ContainerApp {
    val repositoriBuku: RepositoriBuku
    val repositoriKategori: RepositoriKategori
}

class ContainerDataApp(private val context: Context) : ContainerApp {

    private val database by lazy {
        DatabaseBuku.getDatabase(context)
    }

    override val repositoriBuku: RepositoriBuku by lazy {
        OfflineRepositoriBuku(database.BukuDao())
    }

    override val repositoriKategori: RepositoriKategori by lazy {
        OfflineRepositoriKategori(database.KategoriDao())
    }
}

class AplikasiBuku : Application() {

    lateinit var container: ContainerApp

    override fun onCreate() {
        super.onCreate()
        container = ContainerDataApp(this)
    }
}
