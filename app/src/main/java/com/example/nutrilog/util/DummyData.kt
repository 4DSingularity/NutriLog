package com.example.nutrilog.util

import com.example.nutrilog.R
import com.example.nutrilog.ui.food.model.FoodItem

object DummyData {

    fun foodList(): List<FoodItem> {
        return listOf(
            FoodItem("Ayam Bakar", 280, 35, 5, 12, R.drawable.ic_food),
            FoodItem("Telur Rebus", 155, 13, 1, 11, R.drawable.ic_food),
            FoodItem("Nasi Putih", 205, 4, 45, 1, R.drawable.ic_food)
        )
    }
}
