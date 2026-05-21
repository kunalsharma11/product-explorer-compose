package com.example.productapi.ui.productlist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.productapi.data.repository.ProductRepository
import com.example.productapi.di.NetworkModule

class ProductListViewModelFactory : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val repository = ProductRepository(
            apiService = NetworkModule.apiService
        )

        @Suppress("UNCHECKED_CAST")
        return ProductListViewModel(repository) as T
    }
}