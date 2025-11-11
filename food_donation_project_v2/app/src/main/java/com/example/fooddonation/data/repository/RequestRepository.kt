package com.example.fooddonation.data.repository

import com.example.fooddonation.data.dao.RequestDao
import com.example.fooddonation.data.model.DonationRequest

class RequestRepository(private val requestDao: RequestDao) {
    suspend fun insert(request: DonationRequest) = requestDao.insert(request)
    suspend fun getAll() = requestDao.getAll()
    suspend fun getById(id: Int) = requestDao.getById(id)
    suspend fun update(request: DonationRequest) = requestDao.update(request)
}
