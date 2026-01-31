package com.example.remidial_20230140194.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.remidial_20230140194.view.route.DestinasiDetailKategori
import com.example.remidial_20230140194.viewmodel.kategori.DetailKategoriViewModel
import com.example.remidial_20230140194.viewmodel.provider.PenyediaViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailKategoriScreen(
    navigateToEdit: (Int) -> Unit,
    navigateBack: () -> Unit,
    viewModel: DetailKategoriViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val uiState by viewModel.uiState.collectAsState()
    var deleteConfirmationRequired by rememberSaveable { mutableStateOf(false) }

    Scaffold(
        topBar = {
            BukuTopAppBar(
                title = stringResource(DestinasiDetailKategori.titleRes),
                canNavigateBack = true,
                navigateUp = navigateBack
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = {
                navigateToEdit(uiState.detail.id_kategori)
            }) {
                Icon(Icons.Default.Edit, contentDescription = stringResource(R.string.update))
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier.padding(padding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text("Nama Kategori: ${uiState.detail.nama_kategori}")
            Text("Parent ID: ${uiState.detail.parent_id ?: "-"}")

            Button(onClick = { deleteConfirmationRequired = true }) {
                Text(stringResource(R.string.delete))
            }

            if (deleteConfirmationRequired) {
                DeleteConfirmationDialog(
                    onDeleteConfirm = {
                        deleteConfirmationRequired = false
                        viewModel.deleteKategori()
                        navigateBack()
                    },
                    onDeleteCancel = { deleteConfirmationRequired = false }
                )
            }
        }
    }
}
