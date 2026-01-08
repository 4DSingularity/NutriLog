//package com.example.nutrilog
//
//import android.content.Intent
//import android.os.Bundle
//import androidx.appcompat.app.AppCompatActivity
//import androidx.recyclerview.widget.LinearLayoutManager
//import com.example.nutrilog.databinding.ActivityFoodDatabaseBinding
//import com.example.nutrilog.ui.food.model.FoodItem
//import com.example.nutrilog.ui.dashboard.DashboardActivity
//import com.example.nutrilog.ui.food.AddFoodDatabaseActivity
//import com.example.nutrilog.ui.food.adapter.FoodAdapter
//
//class FoodDatabaseActivity : AppCompatActivity() {
//
//    private lateinit var binding: ActivityFoodDatabaseBinding
//
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        binding = ActivityFoodDatabaseBinding.inflate(layoutInflater)
//        setContentView(binding.root)
//
//        // === SET BOTTOM NAV ACTIVE ===
//        binding.bottomNav.selectedItemId = R.id.nav_database
//
//        binding.bottomNav.setOnItemSelectedListener { item ->
//            when (item.itemId) {
//
//                R.id.nav_dashboard -> {
//                    startActivity(Intent(this, DashboardActivity::class.java))
//                    true
//                }
//
//                R.id.nav_database -> true // tetap di sini
//
////                R.id.nav_profile -> {
////                    startActivity(Intent(this, ProfileActivity::class.java))
////                    true
////                }
//
//                else -> false
//            }
//        }
//
//        // === RECYCLER VIEW (DUMMY DATA) ===
//        val allFoods = listOf(
//            FoodItem("Ayam Bakar", 280, 35, 5, 12, R.drawable.ic_food),
//            FoodItem("Telur Rebus", 155, 13, 1, 11, R.drawable.ic_food),
//            FoodItem("Nasi Putih", 205, 4, 45, 1, R.drawable.ic_food)
//        )
//
//        binding.rvFoods.layoutManager = LinearLayoutManager(this)
//        binding.rvFoods.adapter = FoodAdapter(allFoods.toMutableList()) { food ->
//            val intent = Intent(this, AddFoodActivity::class.java)
//            intent.putExtra("name", food.name)
//            intent.putExtra("calories", food.calories)
//            intent.putExtra("protein", food.protein)
//            intent.putExtra("carbs", food.carbs)
//            intent.putExtra("fat", food.fat)
//            startActivity(intent)
//        }
//
//        binding.btnAddNewFood.setOnClickListener {
//            startActivity(Intent(this, AddFoodDatabaseActivity::class.java))
//        }
//    }
//}
//
