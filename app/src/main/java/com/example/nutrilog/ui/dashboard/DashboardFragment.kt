package com.example.nutrilog.ui.dashboard

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.nutrilog.R
import com.example.nutrilog.databinding.FragmentDashboardBinding
import com.example.nutrilog.ui.food.adapter.FoodAdapter
import com.example.nutrilog.data.local.AppDatabase
import com.example.nutrilog.ui.food.PickDailyFoodFragment
import kotlinx.coroutines.launch
import java.time.LocalDate

class DashboardFragment : Fragment(R.layout.fragment_dashboard) {

    private lateinit var binding: FragmentDashboardBinding
    private lateinit var adapter: FoodAdapter

    private val dailyFoodDao by lazy {
        AppDatabase.getInstance(requireContext()).dailyFoodDao()
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding = FragmentDashboardBinding.bind(view)

        // 1️⃣ INIT ADAPTER DULU (INI YANG KEMARIN BIKIN CRASH)
        adapter = FoodAdapter()
        binding.rvTodayFoods.layoutManager = LinearLayoutManager(requireContext())
        binding.rvTodayFoods.adapter = adapter

        // 2️⃣ FAB +
        binding.fabAdd.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, PickDailyFoodFragment())
                .addToBackStack(null)
                .commit()
        }

        // 3️⃣ Load data hari ini
        val today = LocalDate.now().toString()

        viewLifecycleOwner.lifecycleScope.launch {
            dailyFoodDao.getFoodsByDate(today).collect { foods ->

                adapter.submitList(foods)

                val totalCalories = foods.sumOf { it.calories }
                val totalProtein = foods.sumOf { it.protein }
                val totalCarbs = foods.sumOf { it.carbs }
                val totalFat = foods.sumOf { it.fat }

                binding.tvCalories.text = "$totalCalories / 2000 kkal"
                binding.pbProtein.progress = totalProtein
                binding.pbCarbs.progress = totalCarbs
                binding.pbFat.progress = totalFat
            }
        }
    }
}
