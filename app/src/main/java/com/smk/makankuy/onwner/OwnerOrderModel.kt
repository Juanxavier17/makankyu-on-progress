package com.smk.makankuy.onwner

data class OwnerOrderModel(
    val id: Int,
    val customerName: String,
    val orderNumber: String,
    val time: String,
    val status: String,  // "Pending", "Proses", "Selesai"
    val statusBadge: String,  // "Baru", "Sedang Dimasak", "Selesai"
    val items: String,
    val subtotal: String,
    val shippingFee: String,
    val totalPayment: String
)