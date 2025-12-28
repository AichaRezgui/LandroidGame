package com.example.landroidgame.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.landroidgame.data.entity.User

@Dao
interface UserDao {

    @Insert
    suspend fun insertUser(user: User): Long

    @Query("SELECT * FROM users WHERE username = :username AND password = :password")
    suspend fun login(username: String, password: String): User?

    @Query("SELECT username FROM users WHERE id = :userId")
    suspend fun getUsername(userId: Int): String?

}