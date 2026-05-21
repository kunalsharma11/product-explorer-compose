package com.example.productapi.ui.productlist

import com.example.productapi.domain.model.Product

sealed interface ProductListUiState {
    data object Loading : ProductListUiState
    data class Success(
        val products: List<Product>
    ) : ProductListUiState
    data class Error(
        val message: String
    ) : ProductListUiState
}