package com.smk.makankuy

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton
import com.google.android.material.card.MaterialCardView

class OrderAdapter(
    private var orderList: List<OrderModel>,
    private val onTrackClick: (OrderModel) -> Unit,
    private val onItemClick: (OrderModel) -> Unit
) : RecyclerView.Adapter<OrderAdapter.OrderViewHolder>() {

    class OrderViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvRestaurantName: TextView = itemView.findViewById(R.id.tvRestaurantName)
        val tvOrderNumber: TextView = itemView.findViewById(R.id.tvOrderNumber)
        val tvStatus: TextView = itemView.findViewById(R.id.tvStatus)
        val tvTotalAmount: TextView = itemView.findViewById(R.id.tvTotalAmount)
        val btnTrackOrder: MaterialButton = itemView.findViewById(R.id.btnTrackOrder)
        val cardView: MaterialCardView = itemView as MaterialCardView
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OrderViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_order, parent, false)
        return OrderViewHolder(view)
    }

    override fun onBindViewHolder(holder: OrderViewHolder, position: Int) {
        val order = orderList[position]

        holder.tvRestaurantName.text = order.restaurantName
        holder.tvOrderNumber.text = order.orderNumber
        holder.tvStatus.text = order.status
        holder.tvTotalAmount.text = order.totalAmount

        // Set warna status berdasarkan status
        when (order.status) {
            "On the way" -> holder.tvStatus.setTextColor(holder.itemView.context.getColor(R.color.green))
            "Preparing" -> holder.tvStatus.setTextColor(holder.itemView.context.getColor(R.color.orange_primary))
            "Delivered" -> holder.tvStatus.setTextColor(holder.itemView.context.getColor(R.color.gray))
            else -> holder.tvStatus.setTextColor(holder.itemView.context.getColor(R.color.green))
        }

        holder.btnTrackOrder.setOnClickListener {
            onTrackClick(order)
        }

        holder.cardView.setOnClickListener {
            onItemClick(order)
        }
    }

    override fun getItemCount(): Int = orderList.size

    fun updateList(newList: List<OrderModel>) {
        orderList = newList
        notifyDataSetChanged()
    }
}