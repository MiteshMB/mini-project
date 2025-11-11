package com.example.fooddonation.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.example.fooddonation.data.db.AppDatabase
import com.example.fooddonation.data.model.DonationRequest
import com.example.fooddonation.data.repository.RequestRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class RequestViewModel(application: Application) : AndroidViewModel(application) {
    private val repo: RequestRepository
    init {
        val db = AppDatabase.getDatabase(application)
        repo = RequestRepository(db.requestDao())
    }

    suspend fun createRequest(req: DonationRequest) = withContext(Dispatchers.IO) { repo.insert(req) }
    suspend fun allRequests() = withContext(Dispatchers.IO) { repo.getAll() }
    suspend fun updateRequest(request: DonationRequest) = withContext(Dispatchers.IO) { repo.update(request) }
}
