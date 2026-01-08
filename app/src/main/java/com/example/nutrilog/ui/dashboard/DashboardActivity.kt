//package com.example.nutrilog.ui.dashboard
//
//import com.example.nutrilog.R
//import android.content.Intent
//import android.os.Bundle
//import androidx.appcompat.app.AppCompatActivity
//import com.example.nutrilog.databinding.ActivityDashboardBinding
//
//
//class DashboardActivity : AppCompatActivity() {
//
//    private lateinit var binding: ActivityDashboardBinding
//
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        binding = ActivityDashboardBinding.inflate(layoutInflater)
//        setContentView(binding.root)
//
//        binding.bottomNav.selectedItemId = R.id.nav_dashboard
//
//        binding.bottomNav.setOnItemSelectedListener { item ->
//            when (item.itemId) {
//                R.id.nav_dashboard -> true
//
//                R.id.nav_database -> {
//                    startActivity(Intent(this, FoodDatabaseActivity::class.java))
//                    true
//                }
//
////                R.id.nav_profile -> {
////                    startActivity(Intent(this, ProfileActivity::class.java))
////                    true
////                }
//
//                else -> false
//            }
//        }
//    }
//}
