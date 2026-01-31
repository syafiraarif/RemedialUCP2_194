package com.example.remidial_20230140194.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.remidial_20230140194.view.route.DestinasiEntryKategori
import com.example.remidial_20230140194.viewmodel.kategori.EntryKategoriViewModel
import com.example.remidial_20230140194.viewmodel.provider.PenyediaViewModel
import com.example.remidial_20230140194.R
import com.example.remidial_20230140194.viewmodel.kategori.KategoriDetail

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EntryKategoriScreen(
    navigateBack: () -> Unit,
    viewModel: EntryKategoriViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    Scaffold(
        topBar = {
            BukuTopAppBar(
                title = stringResource(DestinasiEntryKategori.titleRes),
                canNavigateBack = true,
                navigateUp = navigateBack
            )
        }
    ) { padding ->
        Column(
            Modifier.padding(padding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            FormInputKategori(
                detail = viewModel.uiState,
                onValueChange = viewModel::updateState
            )

            Button(
                onClick = { viewModel.insert { navigateBack() } },
                enabled = viewModel.uiState.isValid
            ) {
                Text(stringResource(R.string.btn_submit))
            }
        }
    }
}

@Composable
fun FormInputKategori(
    detail: KategoriDetail,
    onValueChange: (KategoriDetail) -> Unit
) {
    OutlinedTextField(
        value = detail.nama_kategori,
        onValueChange = { onValueChange(detail.copy(nama_kategori = it)) },
        label = { Text(stringResource(R.string.nama_kategori)) }
    )

    OutlinedTextField(
        value = detail.parent_id?.toString() ?: "",
        onValueChange = {
            onValueChange(detail.copy(parent_id = it.toIntOrNull()))
        },
        label = { Text(stringResource(R.string.parent_kategori)) }
    )
}
