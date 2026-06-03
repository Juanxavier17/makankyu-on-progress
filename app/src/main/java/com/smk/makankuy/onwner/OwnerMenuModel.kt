package com.smk.makankuy.onwner

data class OwnerMenuModel(
    val id: Int,
    val name: String,
    val category: String,  // "Food", "Drink", "Snack"
    val price: String,
    val rating: Double,
    val isAvailable: Boolean = true
)