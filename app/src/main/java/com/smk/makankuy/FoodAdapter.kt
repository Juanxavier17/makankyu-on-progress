package com.smk.makankuy

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.card.MaterialCardView

class FoodAdapter(
    private var foodList: List<FoodModel>,
    private val onItemClick: (FoodModel) -> Unit,
    private val onAddToCart: (FoodModel) -> Unit
) : RecyclerView.Adapter<FoodAdapter.FoodViewHolder>() {

    class FoodViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvFoodName: TextView = itemView.findViewById(R.id.tvFoodName)
        val tvFoodDesc: TextView = itemView.findViewById(R.id.tvFoodDesc)
        val tvPrice: TextView = itemView.findViewById(R.id.tvPrice)
        val btnAddToCart: MaterialCardView = itemView.findViewById(R.id.btnAddToCart)
        val cardView: MaterialCardView = itemView as MaterialCardView
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FoodViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_food, parent, false)
        return FoodViewHolder(view)
    }

    override fun onBindViewHolder(holder: FoodViewHolder, position: Int) {
        val food = foodList[position]

        holder.tvFoodName.text = food.name
        holder.tvFoodDesc.text = food.description
        holder.tvPrice.text = food.price

        holder.cardView.setOnClickListener {
            onItemClick(food)
        }

        holder.btnAddToCart.setOnClickListener {
            onAddToCart(food)
        }
    }

    override fun getItemCount(): Int = foodList.size

    fun updateList(newList: List<FoodModel>) {
        foodList = newList
        notifyDataSetChanged()
    }
}   