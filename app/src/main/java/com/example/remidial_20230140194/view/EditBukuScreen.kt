package com.example.remidial_20230140194.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.remidial_20230140194.view.route.DestinasiEditBuku
import com.example.remidial_20230140194.viewmodel.buku.EditBukuViewModel
import com.example.remidial_20230140194.viewmodel.provider.PenyediaViewModel
import com.example.remidial_20230140194.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditBukuScreen(
    navigateBack: () -> Unit,
    onNavigateUp: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: EditBukuViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    Scaffold(
        topBar = {
            BukuTopAppBar(
                title = stringResource(DestinasiEditBuku.titleRes),
                canNavigateBack = true,
                navigateUp = onNavigateUp
            )
        },
        modifier = modifier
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
                    viewModel.update {
                        navigateBack()
                    }
                },
                enabled = viewModel.uiState.isValid
            ) {
                Text(stringResource(R.string.btn_submit))
            }
        }
    }
}
