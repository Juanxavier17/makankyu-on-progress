package com.smk.makankuy.onwner

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton
import com.google.android.material.card.MaterialCardView
import com.smk.makankuy.R

class OwnerMenuAdapter(
    private var menuList: List<OwnerMenuModel>,
    private val onEditClick: (OwnerMenuModel) -> Unit,
    private val onDeleteClick: (OwnerMenuModel) -> Unit,
    private val onItemClick: (OwnerMenuModel) -> Unit
) : RecyclerView.Adapter<OwnerMenuAdapter.MenuViewHolder>() {

    class MenuViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvCategory: TextView = itemView.findViewById(R.id.tvCategory)
        val tvStatus: TextView = itemView.findViewById(R.id.tvStatus)
        val tvMenuName: TextView = itemView.findViewById(R.id.tvMenuName)
        val tvPrice: TextView = itemView.findViewById(R.id.tvPrice)
        val tvRating: TextView = itemView.findViewById(R.id.tvRating)
        val btnEdit: MaterialButton = itemView.findViewById(R.id.btnEdit)
        val btnDelete: MaterialButton = itemView.findViewById(R.id.btnDelete)
        val cardView: MaterialCardView = itemView as MaterialCardView
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MenuViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_owner_menu, parent, false)
        return MenuViewHolder(view)
    }

    override fun onBindViewHolder(holder: MenuViewHolder, position: Int) {
        val menu = menuList[position]

        holder.tvCategory.text = menu.category
        holder.tvMenuName.text = menu.name
        holder.tvPrice.text = menu.price
        holder.tvRating.text = "⭐ ${menu.rating}"

        if (menu.isAvailable) {
            holder.tvStatus.text = "Tersedia"
            holder.tvStatus.setTextColor(holder.itemView.context.getColor(R.color.green))
        } else {
            holder.tvStatus.text = "Habis"
            holder.tvStatus.setTextColor(holder.itemView.context.getColor(R.color.gra))
        }

        // Warna kategori
        when (menu.category) {
            "Food" -> holder.tvCategory.setBackgroundColor(holder.itemView.context.getColor(R.color.food_bg))
            "Drink" -> holder.tvCategory.setBackgroundColor(holder.itemView.context.getColor(R.color.drink_bg))
            "Snack" -> holder.tvCategory.setBackgroundColor(holder.itemView.context.getColor(R.color.snack_bg))
        }

        holder.btnEdit.setOnClickListener {
            onEditClick(menu)
        }

        holder.btnDelete.setOnClickListener {
            onDeleteClick(menu)
        }

        holder.cardView.setOnClickListener {
            onItemClick(menu)
        }
    }

    override fun getItemCount(): Int = menuList.size

    fun updateList(newList: List<OwnerMenuModel>) {
        menuList = newList
        notifyDataSetChanged()
    }
}