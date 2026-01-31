package com.example.remidial_20230140194.view.route

import com.example.remidial_20230140194.R

object DestinasiEditBuku : DestinasiNavigasi {
    override val route = "edit_buku"
    override val titleRes = R.string.edit_buku

    const val argId = "idBuku"
    val routeWithArgs = "$route/{$argId}"
}
