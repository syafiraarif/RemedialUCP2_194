package com.example.remidial_20230140194.view.route

import com.example.remidial_20230140194.R

object DestinasiEditKategori : DestinasiNavigasi {
    override val route = "edit_kategori"
    override val titleRes = R.string.edit_kategori

    const val argId = "idKategori"
    val routeWithArgs = "$route/{$argId}"
}
