package com.example.productapi.data.api

import com.example.productapi.data.model.ProductResponseDto
import retrofit2.http.GET

interface ProductApiService {

    @GET("products")
    suspend fun getProducts(): ProductResponseDto
}