package com.example.nutrilog.ui.food.adapter

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.nutrilog.R
import com.example.nutrilog.data.local.entity.FoodEntity
import com.example.nutrilog.databinding.ItemFoodBinding
import com.example.nutrilog.ui.food.model.FoodItem

class FoodAdapter : RecyclerView.Adapter<FoodAdapter.FoodViewHolder>() {

    private val items = mutableListOf<FoodEntity>()

    fun submitList(newItems: List<FoodEntity>) {
        items.clear()
        items.addAll(newItems)
        notifyDataSetChanged()
    }

    inner class FoodViewHolder(val view: View) : RecyclerView.ViewHolder(view) {
        val imgIcon: ImageView = view.findViewById(R.id.imgIcon)
        val tvName: TextView = view.findViewById(R.id.tvName)
        val tvMacros: TextView = view.findViewById(R.id.tvMacros)
        val tvCalories: TextView = view.findViewById(R.id.tvCalories)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FoodViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_food_card, parent, false)
        return FoodViewHolder(view)
    }

    override fun onBindViewHolder(holder: FoodViewHolder, position: Int) {
        val food = items[position]

        holder.tvName.text = food.name
        holder.tvCalories.text = "${food.calories} Kkal"
        holder.tvMacros.text =
            "P: ${food.protein}g • C: ${food.carbs}g • F: ${food.fat}g"

        holder.imgIcon.setImageResource(food.iconRes)
    }

    override fun getItemCount(): Int = items.size
}
