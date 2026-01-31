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
import com.example.remidial_20230140194.view.route.DestinasiHomeBuku
import com.example.remidial_20230140194.viewmodel.buku.BukuViewModel
import com.example.remidial_20230140194.viewmodel.provider.PenyediaViewModel
import com.example.remidial_20230140194.R
import com.example.remidial_20230140194.room.Buku

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeBukuScreen(
    navigateToEntry: () -> Unit,
    navigateToDetail: (Int) -> Unit,
    viewModel: BukuViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            BukuTopAppBar(
                title = stringResource(DestinasiHomeBuku.titleRes),
                canNavigateBack = false
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = navigateToEntry) {
                Icon(Icons.Default.Add, contentDescription = stringResource(R.string.entry_buku))
            }
        }
    ) { padding ->
        if (uiState.listBuku.isEmpty()) {
            Text(
                text = stringResource(R.string.deskripsi_no_buku),
                modifier = Modifier.padding(padding)
            )
        } else {
            ListBuku(
                itemBuku = uiState.listBuku,
                onBukuClick = { navigateToDetail(it.id_buku) },
                modifier = Modifier.padding(padding)
            )
        }
    }
}

@Composable
fun ListBuku(
    itemBuku: List<Buku>,
    onBukuClick: (Buku) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(modifier) {
        items(itemBuku, key = { it.id_buku }) { buku ->
            DataBuku(
                buku = buku,
                modifier = Modifier
                    .padding(8.dp)
                    .clickable { onBukuClick(buku) }
            )
        }
    }
}

@Composable
fun DataBuku(buku: Buku, modifier: Modifier = Modifier) {
    Card(modifier) {
        Column(Modifier.padding(16.dp)) {
            Text(buku.judul, style = MaterialTheme.typography.titleLarge)
            Text("Pengarang: ${buku.pengarang}")
            Text("Status: ${buku.status}")
        }
    }
}
