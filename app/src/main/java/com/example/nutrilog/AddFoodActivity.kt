package com.example.nutrilog

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.nutrilog.databinding.ActivityAddFoodBinding

class AddFoodActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddFoodBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddFoodBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.etFoodName.setText(intent.getStringExtra("name"))
        binding.etCalories.setText(intent.getIntExtra("calories", 0).toString())
        binding.etProtein.setText(intent.getIntExtra("protein", 0).toString())
        binding.etCarbs.setText(intent.getIntExtra("carbs", 0).toString())
        binding.etFat.setText(intent.getIntExtra("fat", 0).toString())
    }
}
