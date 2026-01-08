package com.example.nutrilog.data.local.dao

import androidx.room.Query
import androidx.room.Insert
import androidx.room.Dao
import com.example.nutrilog.data.local.entity.DailyFoodEntity
import com.example.nutrilog.data.local.entity.FoodEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface DailyFoodDao {

    @Insert
    suspend fun insert(dailyFood: DailyFoodEntity)

    @Query("""
        SELECT f.* FROM foods f
        INNER JOIN daily_foods d ON f.id = d.foodId
        WHERE d.date = :date
    """)
    fun getFoodsByDate(date: String): Flow<List<FoodEntity>>

    @Query("DELETE FROM daily_foods WHERE date = :date")
    suspend fun clearByDate(date: String)
}
