package com.example.remidial_20230140194.view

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
import com.example.remidial_20230140194.view.route.DestinasiDetailBuku
import com.example.remidial_20230140194.viewmodel.buku.DetailBukuViewModel
import com.example.remidial_20230140194.viewmodel.provider.PenyediaViewModel
import com.example.remidial_20230140194.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailBukuScreen(
    navigateToEdit: (Int) -> Unit,
    navigateBack: () -> Unit,
    viewModel: DetailBukuViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val uiState by viewModel.uiState.collectAsState()
    var deleteConfirmationRequired by rememberSaveable { mutableStateOf(false) }

    Scaffold(
        topBar = {
            BukuTopAppBar(
                title = stringResource(DestinasiDetailBuku.titleRes),
                canNavigateBack = true,
                navigateUp = navigateBack
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = {
                navigateToEdit(uiState.detail.id_buku)
            }) {
                Icon(Icons.Default.Edit, contentDescription = stringResource(R.string.update))
            }
        }
    ) { padding ->
        Column(
            Modifier
                .padding(padding)
                .padding(16.dp)
        ) {
            Text("Judul: ${uiState.detail.judul}")
            Text("Pengarang: ${uiState.detail.pengarang}")
            Text("Tahun: ${uiState.detail.tahun_terbit}")
            Text("Status: ${uiState.detail.status}")

            Button(
                onClick = { deleteConfirmationRequired = true },
                modifier = Modifier.padding(top = 16.dp)
            ) {
                Text(stringResource(R.string.delete))
            }

            if (deleteConfirmationRequired) {
                DeleteConfirmationDialog(
                    onDeleteConfirm = {
                        deleteConfirmationRequired = false
                        viewModel.deleteBuku()
                        navigateBack()
                    },
                    onDeleteCancel = {
                        deleteConfirmationRequired = false
                    }
                )
            }
        }
    }
}

@Composable
fun DeleteConfirmationDialog(
    onDeleteConfirm: () -> Unit,
    onDeleteCancel: () -> Unit,
    modifier: Modifier = Modifier
) {
    androidx.compose.material3.AlertDialog(
        onDismissRequest = { },
        title = { Text(stringResource(R.string.attention)) },
        text = { Text(stringResource(R.string.tanya)) },
        modifier = modifier,
        dismissButton = {
            androidx.compose.material3.TextButton(onClick = onDeleteCancel) {
                Text(stringResource(R.string.no))
            }
        },
        confirmButton = {
            androidx.compose.material3.TextButton(onClick = onDeleteConfirm) {
                Text(stringResource(R.string.yes))
            }
        }
    )
}

