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
import com.example.remidial_20230140194.view.route.DestinasiEntryBuku
import com.example.remidial_20230140194.viewmodel.buku.EntryBukuViewModel
import com.example.remidial_20230140194.viewmodel.provider.PenyediaViewModel
import com.example.remidial_20230140194.R
import com.example.remidial_20230140194.viewmodel.buku.BukuDetail

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EntryBukuScreen(navigateBack: () -> Unit, viewModel: EntryBukuViewModel = viewModel(factory = PenyediaViewModel.Factory)) {
    Scaffold(
        topBar = {
            BukuTopAppBar(
                title = stringResource(DestinasiEntryBuku.titleRes),
                canNavigateBack = true,
                navigateUp = navigateBack
            )
        }
    ) { padding ->
        Column(
            Modifier.padding(padding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            FormInputBuku(
                detail = viewModel.uiState,
                onValueChange = viewModel::updateState
            )
            Button(
                onClick = {
                    viewModel.insert { navigateBack() }
                },
                enabled = viewModel.uiState.isValid
            ) {
                Text(stringResource(R.string.btn_submit))
            }
        }
    }
}

@Composable
fun FormInputBuku(
    detail: BukuDetail,
    onValueChange: (BukuDetail) -> Unit
) {
    OutlinedTextField(
        value = detail.judul,
        onValueChange = { onValueChange(detail.copy(judul = it)) },
        label = { Text(stringResource(R.string.judul_buku)) }
    )
    OutlinedTextField(
        value = detail.pengarang,
        onValueChange = { onValueChange(detail.copy(pengarang = it)) },
        label = { Text(stringResource(R.string.pengarang)) }
    )
    OutlinedTextField(
        value = detail.tahun_terbit.toString(),
        onValueChange = { onValueChange(detail.copy(tahun_terbit = it.toIntOrNull() ?: 0)) },
        label = { Text(stringResource(R.string.tahun_terbit)) }
    )
    OutlinedTextField(
        value = detail.status,
        onValueChange = { onValueChange(detail.copy(status = it)) },
        label = { Text(stringResource(R.string.status_buku)) }
    )
}
