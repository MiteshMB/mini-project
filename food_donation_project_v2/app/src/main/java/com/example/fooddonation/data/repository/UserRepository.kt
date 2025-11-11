package com.example.fooddonation.data.repository

import com.example.fooddonation.data.dao.UserDao
import com.example.fooddonation.data.model.User

class UserRepository(private val userDao: UserDao) {
    suspend fun insert(user: User) = userDao.insert(user)
    suspend fun getByEmail(email: String) = userDao.getByEmail(email)
    suspend fun getById(id: Int) = userDao.getById(id)
    suspend fun getByRole(role: String) = userDao.getByRole(role)
}
