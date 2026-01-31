package com.example.remidial_20230140194.view.route

import com.example.remidial_20230140194.R

object DestinasiDetailBuku : DestinasiNavigasi {
    override val route = "detail_buku"
    override val titleRes = R.string.detail_buku

    const val argId = "idBuku"
    val routeWithArgs = "$route/{$argId}"
}
