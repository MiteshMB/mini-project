package com.example.fooddonation.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.fooddonation.data.model.User

@Dao
interface UserDao {
    @Insert
    suspend fun insert(user: User): Long

    @Query("SELECT * FROM users WHERE email = :email LIMIT 1")
    suspend fun getByEmail(email: String): User?

    @Query("SELECT * FROM users WHERE id = :id LIMIT 1")
    suspend fun getById(id: Int): User?

    @Query("SELECT COUNT(*) FROM users")
    suspend fun count(): Int

    @Query("SELECT * FROM users WHERE role = :role")
    suspend fun getByRole(role: String): List<User>
}
