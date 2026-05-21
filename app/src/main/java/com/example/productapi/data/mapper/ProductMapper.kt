package com.example.productapi.data.mapper

import com.example.productapi.data.model.ProductDto
import com.example.productapi.domain.model.Product


fun ProductDto.toDomain(): Product {
    return Product(
        id = id,
        title = title,
        description = description,
        priceText = "$${"%.2f".format(price)}",
        ratingText = "⭐ ${"%.1f".format(rating)}",
        brandText = brand ?: "Unknown Brand",
        category = category.replaceFirstChar { it.uppercase() },
        imageUrl = thumbnail
    )
}