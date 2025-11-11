package com.example.fooddonation.data.dao

import androidx.room.*
import com.example.fooddonation.data.model.DonationRequest

@Dao
interface RequestDao {
    @Insert
    suspend fun insert(request: DonationRequest): Long

    @Query("SELECT * FROM requests ORDER BY id DESC")
    suspend fun getAll(): List<DonationRequest>

    @Query("SELECT * FROM requests WHERE id = :id LIMIT 1")
    suspend fun getById(id: Int): DonationRequest?

    @Update
    suspend fun update(request: DonationRequest)

    @Query("SELECT * FROM requests WHERE location = :location")
    suspend fun getByLocation(location: String): List<DonationRequest>
}
