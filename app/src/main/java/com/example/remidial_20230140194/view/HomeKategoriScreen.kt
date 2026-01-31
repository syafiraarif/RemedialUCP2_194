package com.example.remidial_20230140194.view

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.remidial_20230140194.view.route.DestinasiHomeKategori
import com.example.remidial_20230140194.viewmodel.kategori.KategoriViewModel
import com.example.remidial_20230140194.viewmodel.provider.PenyediaViewModel
import com.example.remidial_20230140194.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeKategoriScreen(
    navigateToEntry: () -> Unit,
    navigateToDetail: (Int) -> Unit,
    viewModel: KategoriViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            BukuTopAppBar(
                title = stringResource(DestinasiHomeKategori.titleRes),
                canNavigateBack = false
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = navigateToEntry) {
                Icon(Icons.Default.Add, contentDescription = stringResource(R.string.entry_kategori))
            }
        }
    ) { padding ->
        if (uiState.listKategori.isEmpty()) {
            Text(
                text = stringResource(R.string.deskripsi_no_kategori),
                modifier = Modifier.padding(padding)
            )
        } else {
            LazyColumn(modifier = Modifier.padding(padding)) {
                items(uiState.listKategori, key = { it.id_kategori }) { kategori ->
                    Card(
                        modifier = Modifier
                            .padding(8.dp)
                            .clickable { navigateToDetail(kategori.id_kategori) }
                    ) {
                        Column(Modifier.padding(16.dp)) {
                            Text(kategori.nama_kategori, style = MaterialTheme.typography.titleLarge)
                        }
                    }
                }
            }
        }
    }
}
