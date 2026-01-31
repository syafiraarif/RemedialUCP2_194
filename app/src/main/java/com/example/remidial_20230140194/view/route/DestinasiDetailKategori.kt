package com.example.remidial_20230140194.view.route

import com.example.remidial_20230140194.R

object DestinasiDetailKategori : DestinasiNavigasi {
    override val route = "detail_kategori"
    override val titleRes = R.string.detail_kategori

    const val argId = "idKategori"
    val routeWithArgs = "$route/{$argId}"
}
