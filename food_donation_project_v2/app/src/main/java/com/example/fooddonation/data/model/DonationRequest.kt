package com.example.fooddonation.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "requests")
data class DonationRequest(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val description: String,
    val location: String,
    val neededQuantity: Int,
    val donatedQuantity: Int = 0,
    val createdByAreaAdminId: Int
)
