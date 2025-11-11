package com.example.fooddonation.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.fooddonation.data.dao.DonationDao
import com.example.fooddonation.data.dao.RequestDao
import com.example.fooddonation.data.dao.UserDao
import com.example.fooddonation.data.model.Donation
import com.example.fooddonation.data.model.DonationRequest
import com.example.fooddonation.data.model.User

@Database(entities = [User::class, DonationRequest::class, Donation::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun requestDao(): RequestDao
    abstract fun donationDao(): DonationDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "fooddonation_db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
