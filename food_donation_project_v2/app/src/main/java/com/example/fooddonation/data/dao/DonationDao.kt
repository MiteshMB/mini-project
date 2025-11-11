package com.example.fooddonation.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.fooddonation.data.model.Donation

@Dao
interface DonationDao {
    @Insert
    suspend fun insert(donation: Donation): Long

    @Query("SELECT * FROM donations ORDER BY id DESC")
    suspend fun getAll(): List<Donation>

    @Query("SELECT SUM(quantity) FROM donations")
    suspend fun totalDonated(): Int?

    @Query("SELECT * FROM donations WHERE donorId = :donorId")
    suspend fun getByDonor(donorId: Int): List<Donation>
}
