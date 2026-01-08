package com.example.nutrilog.ui.food

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.nutrilog.R
import com.example.nutrilog.data.local.AppDatabase
import com.example.nutrilog.data.local.entity.DailyFoodEntity
import com.example.nutrilog.databinding.FragmentPickDailyFoodBinding
import com.example.nutrilog.ui.food.adapter.PickFoodAdapter
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class PickDailyFoodFragment : Fragment(R.layout.fragment_pick_daily_food) {

    private lateinit var binding: FragmentPickDailyFoodBinding
    private lateinit var adapter: PickFoodAdapter

    private val foodDao by lazy {
        AppDatabase.getInstance(requireContext()).foodDao()
    }

    private val dailyFoodDao by lazy {
        AppDatabase.getInstance(requireContext()).dailyFoodDao()
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding = FragmentPickDailyFoodBinding.bind(view)

        // Adapter WAJIB diinisialisasi sebelum dipakai
        adapter = PickFoodAdapter()

        binding.rvPickFood.layoutManager = LinearLayoutManager(requireContext())
        binding.rvPickFood.adapter = adapter

        // Ambil semua makanan
        viewLifecycleOwner.lifecycleScope.launch {
            foodDao.getAllFoods().collect { foods ->
                adapter.submitList(foods)
            }
        }

        // Tombol konfirmasi
        binding.btnConfirm.setOnClickListener {
            saveSelectedFoods()
        }
    }

    private fun saveSelectedFoods() {
        val selectedFoods = adapter.selectedFoods

        if (selectedFoods.isEmpty()) return

        val today = getTodayString()

        viewLifecycleOwner.lifecycleScope.launch {
            selectedFoods.forEach { food ->
                dailyFoodDao.insert(
                    DailyFoodEntity(
                        foodId = food.id,
                        date = today
                    )
                )
            }

            findNavController().popBackStack()
        }
    }

    private fun getTodayString(): String {
        val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
        return sdf.format(Date())
    }
}
