package com.example.nutrilog.ui.food

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.nutrilog.R
import com.example.nutrilog.data.local.AppDatabase
import com.example.nutrilog.data.local.entity.FoodEntity
import com.example.nutrilog.databinding.ActivityAddFoodDatabaseBinding
import com.example.nutrilog.databinding.ActivityFoodDatabaseBinding
import kotlinx.coroutines.launch

class AddFoodDatabaseActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddFoodDatabaseBinding
    private var selectedIcon = R.drawable.ic_food

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddFoodDatabaseBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val dao = AppDatabase.getInstance(this).foodDao()

        binding.iconChicken.setOnClickListener {
            selectedIcon = R.drawable.ic_chicken
        }

        binding.iconEgg.setOnClickListener {
            selectedIcon = R.drawable.ic_egg
        }

        binding.iconRice.setOnClickListener {
            selectedIcon = R.drawable.ic_rice
        }

        binding.btnSaveFood.setOnClickListener {
            val food = FoodEntity(
                name = binding.etName.text.toString(),
                calories = binding.etCalories.text.toString().toInt(),
                protein = binding.etProtein.text.toString().toInt(),
                carbs = binding.etCarbs.text.toString().toInt(),
                fat = binding.etFat.text.toString().toInt(),
                iconRes = selectedIcon
            )

            lifecycleScope.launch {
                dao.insertFood(food)
                finish()
            }
        }
    }
}

