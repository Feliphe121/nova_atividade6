package com.example.atividadehj.core.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.atividadehj.core.user.UserDao
import com.example.atividadehj.core.product.ProductDao
import com.example.atividadehj.core.product.Product
import com.example.atividadehj.core.user.User

@Database(entities = [User::class, Product::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun productDao(): ProductDao

    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "atividade_room_db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
