package com.example.nutrilog.ui.food.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.nutrilog.R
import com.example.nutrilog.data.local.entity.FoodEntity
import com.example.nutrilog.databinding.ItemPickFoodBinding

class PickFoodAdapter :
    ListAdapter<FoodEntity, PickFoodAdapter.ViewHolder>(DiffCallback()) {

    val selectedFoods = mutableSetOf<FoodEntity>()

    inner class ViewHolder(val binding: ItemPickFoodBinding)
        : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemPickFoodBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val food = getItem(position)

        holder.binding.tvName.text = food.name
        holder.binding.checkFood.isChecked = selectedFoods.contains(food)

        holder.binding.checkFood.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) selectedFoods.add(food)
            else selectedFoods.remove(food)
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<FoodEntity>() {
        override fun areItemsTheSame(a: FoodEntity, b: FoodEntity) = a.id == b.id
        override fun areContentsTheSame(a: FoodEntity, b: FoodEntity) = a == b
    }
}
