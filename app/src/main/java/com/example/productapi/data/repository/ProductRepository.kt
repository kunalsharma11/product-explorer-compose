package com.example.productapi.data.repository

import com.example.productapi.data.api.ProductApiService
import com.example.productapi.data.mapper.toDomain
import com.example.productapi.domain.model.Product

class ProductRepository (
    private val apiService: ProductApiService
) {
    suspend fun getProducts(): Result<List<Product>> {
        return try {
            val response = apiService.getProducts()
            val products = response.products.map { it.toDomain() }
            Result.success(products)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}