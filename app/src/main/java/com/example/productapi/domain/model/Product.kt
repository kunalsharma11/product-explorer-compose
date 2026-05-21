package com.example.productapi.domain.model

import com.example.productapi.data.model.ProductDto

data class Product(
    val id: Int,
    val title: String,
    val description: String,
    val priceText: String,
    val ratingText: String,
    val brandText: String,
    val category: String,
    val imageUrl: String
)