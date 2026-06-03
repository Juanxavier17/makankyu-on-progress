package com.smk.makankuy.onwner

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton
import com.google.android.material.card.MaterialCardView
import com.smk.makankuy.R

class OwnerOrderAdapter(
    private var orderList: List<OwnerOrderModel>,
    private val onAcceptClick: (OwnerOrderModel) -> Unit,
    private val onItemClick: (OwnerOrderModel) -> Unit
) : RecyclerView.Adapter<OwnerOrderAdapter.OrderViewHolder>() {

    class OrderViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvCustomerName: TextView = itemView.findViewById(R.id.tvCustomerName)
        val tvStatusBadge: TextView = itemView.findViewById(R.id.tvStatusBadge)
        val tvOrderInfo: TextView = itemView.findViewById(R.id.tvOrderInfo)
        val tvItems: TextView = itemView.findViewById(R.id.tvItems)
        val tvSubtotal: TextView = itemView.findViewById(R.id.tvSubtotal)
        val tvShippingFee: TextView = itemView.findViewById(R.id.tvShippingFee)
        val tvTotalPayment: TextView = itemView.findViewById(R.id.tvTotalPayment)
        val btnTerimaPesanan: MaterialButton = itemView.findViewById(R.id.btnTerimaPesanan)
        val cardView: MaterialCardView = itemView as MaterialCardView
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OrderViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_owner_order, parent, false)
        return OrderViewHolder(view)
    }

    override fun onBindViewHolder(holder: OrderViewHolder, position: Int) {
        val order = orderList[position]

        holder.tvCustomerName.text = order.customerName
        holder.tvStatusBadge.text = order.statusBadge
        holder.tvOrderInfo.text = "${order.orderNumber} • ${order.time}"
        holder.tvItems.text = order.items
        holder.tvSubtotal.text = order.subtotal
        holder.tvShippingFee.text = order.shippingFee
        holder.tvTotalPayment.text = order.totalPayment

        // Warna badge berdasarkan status
        when (order.status) {
            "Pending" -> {
                holder.tvStatusBadge.setTextColor(holder.itemView.context.getColor(R.color.orange_primary))
                holder.btnTerimaPesanan.text = "Terima Pesanan"
                holder.btnTerimaPesanan.setBackgroundColor(holder.itemView.context.getColor(R.color.orange_primary))
            }
            "Proses" -> {
                holder.tvStatusBadge.setTextColor(holder.itemView.context.getColor(R.color.blue))
                holder.btnTerimaPesanan.text = "Update Status"
                holder.btnTerimaPesanan.setBackgroundColor(holder.itemView.context.getColor(R.color.blue))
            }
            "Selesai" -> {
                holder.tvStatusBadge.setTextColor(holder.itemView.context.getColor(R.color.green))
                holder.btnTerimaPesanan.visibility = View.GONE
            }
        }

        holder.btnTerimaPesanan.setOnClickListener {
            onAcceptClick(order)
        }

        holder.cardView.setOnClickListener {
            onItemClick(order)
        }
    }

    override fun getItemCount(): Int = orderList.size

    fun updateList(newList: List<OwnerOrderModel>) {
        orderList = newList
        notifyDataSetChanged()
    }
}