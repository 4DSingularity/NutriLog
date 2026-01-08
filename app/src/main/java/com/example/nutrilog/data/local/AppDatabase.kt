package com.example.nutrilog.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.nutrilog.data.local.dao.DailyFoodDao
import com.example.nutrilog.data.local.dao.FoodDao
import com.example.nutrilog.data.local.entity.DailyFoodEntity
import com.example.nutrilog.data.local.entity.FoodEntity

@Database(
    entities = [
        FoodEntity::class,
        DailyFoodEntity::class
               ],
    version = 2,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun foodDao(): FoodDao
    abstract fun dailyFoodDao(): DailyFoodDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "nutrilog_db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
