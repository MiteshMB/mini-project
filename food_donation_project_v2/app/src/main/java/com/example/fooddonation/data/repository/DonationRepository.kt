package com.example.fooddonation.data.repository

import com.example.fooddonation.data.dao.DonationDao
import com.example.fooddonation.data.model.Donation

class DonationRepository(private val donationDao: DonationDao) {
    suspend fun insert(donation: Donation) = donationDao.insert(donation)
    suspend fun getAll() = donationDao.getAll()
    suspend fun totalDonated() = donationDao.totalDonated() ?: 0
}
