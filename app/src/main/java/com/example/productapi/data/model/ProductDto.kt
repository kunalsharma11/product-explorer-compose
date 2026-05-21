package com.example.productapi.data.model

data class ProductDto(
    val id: Int,
    val title: String,
    val description: String,
    val price: Double,
    val rating: Double,
    val brand: String?,
    val category: String,
    val thumbnail: String
)