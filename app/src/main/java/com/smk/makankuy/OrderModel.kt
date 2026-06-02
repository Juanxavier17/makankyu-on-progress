package com.smk.makankuy

data class OrderModel(
    val id: Int,
    val restaurantName: String,
    val orderNumber: String,
    val status: String,  // "On the way", "Preparing", "Delivered", etc.
    val totalAmount: String,
    val isOngoing: Boolean  // true = Ongoing, false = History
)