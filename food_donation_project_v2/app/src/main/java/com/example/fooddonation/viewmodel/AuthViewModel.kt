package com.example.fooddonation.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.example.fooddonation.data.db.AppDatabase
import com.example.fooddonation.data.model.User
import com.example.fooddonation.data.repository.UserRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class AuthViewModel(application: Application) : AndroidViewModel(application) {
    private val userRepo: UserRepository

    init {
        val db = AppDatabase.getDatabase(application)
        userRepo = UserRepository(db.userDao())
    }

    suspend fun register(name: String, email: String, password: String, role: String): Long {
        val u = User(name = name, email = email, password = password, role = role)
        return withContext(Dispatchers.IO) { userRepo.insert(u) }
    }

    suspend fun login(email: String, password: String): User? {
        return withContext(Dispatchers.IO) {
            val user = userRepo.getByEmail(email)
            if (user != null && user.password == password) user else null
        }
    }
}
