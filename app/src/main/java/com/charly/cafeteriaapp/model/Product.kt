package com.charly.cafeteriaapp.model

// Data class to represent a menu product
data class Product(
    val id: String,
    val name: String,
    val description: String,
    val price: Double,
    val imageResId: Int
)
