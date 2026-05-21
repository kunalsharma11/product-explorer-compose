package com.example.productapi.ui.productlist

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun ProductListRoute() {
    val viewModel: ProductListViewModel = viewModel(
        factory = ProductListViewModelFactory()
    )

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    ProductListScreen(
        uiState = uiState,
        onRetry = viewModel::loadProducts
    )
}