package com.example.nutrilog.ui.food

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.example.nutrilog.ui.food.adapter.FoodAdapter
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.nutrilog.data.local.AppDatabase
import com.example.nutrilog.data.local.dao.FoodDao
import com.example.nutrilog.databinding.FragmentFoodDatabaseBinding
import com.example.nutrilog.ui.food.model.FoodItem
import kotlinx.coroutines.launch

class FoodDatabaseFragment : Fragment() {

    private var _binding: FragmentFoodDatabaseBinding? = null
    private val binding get() = _binding!!

    private lateinit var adapter: FoodAdapter
    private val dao by lazy {
        AppDatabase.getInstance(requireContext()).foodDao()
    }


    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFoodDatabaseBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = FoodAdapter()
        binding.rvFoods.layoutManager = LinearLayoutManager(requireContext())
        binding.rvFoods.adapter = adapter
        binding.btnAddNewFood.setOnClickListener {
            val intent = Intent(requireContext(), AddFoodDatabaseActivity::class.java)
            startActivity(intent)
        }
        viewLifecycleOwner.lifecycleScope.launch {
            dao.getAllFoods().collect { foods ->
                adapter.submitList(foods)
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
