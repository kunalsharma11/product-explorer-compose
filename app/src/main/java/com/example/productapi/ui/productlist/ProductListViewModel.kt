package com.example.productapi.ui.productlist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.productapi.data.repository.ProductRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ProductListViewModel (
    private val repository: ProductRepository
): ViewModel(){

    private val _uiState =
        MutableStateFlow<ProductListUiState>(ProductListUiState.Loading)
    val uiState: StateFlow<ProductListUiState> = _uiState.asStateFlow()

    init {
        loadProducts()
    }

    internal fun loadProducts() {
        viewModelScope.launch {
            _uiState.value = ProductListUiState.Loading

            val result = repository.getProducts()

            _uiState.value = result.fold(
                onSuccess = { products ->
                    ProductListUiState.Success(products)
                },
                onFailure = {
                    ProductListUiState.Error(
                        "Unable to load products. Please try again."
                    )
                }
            )
        }
    }

}