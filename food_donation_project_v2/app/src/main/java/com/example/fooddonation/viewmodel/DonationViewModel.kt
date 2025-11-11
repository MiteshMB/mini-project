package com.example.fooddonation.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.example.fooddonation.data.db.AppDatabase
import com.example.fooddonation.data.model.Donation
import com.example.fooddonation.data.repository.DonationRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class DonationViewModel(application: Application) : AndroidViewModel(application) {
    private val repo: DonationRepository
    init {
        val db = AppDatabase.getDatabase(application)
        repo = DonationRepository(db.donationDao())
    }

    suspend fun donate(donation: Donation) = withContext(Dispatchers.IO) { repo.insert(donation) }
    suspend fun totalDonated() = withContext(Dispatchers.IO) { repo.totalDonated() }
}
