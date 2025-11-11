package com.example.fooddonation.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "donations")
data class Donation(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val donorId: Int,
    val requestId: Int,
    val quantity: Int,
    val note: String?,
    val imageUri: String? = null // optional local URI string for an attached photo
)
