package com.example.landroidgame.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.landroidgame.data.entity.UserScore

@Dao
interface ScoreDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOrUpdate(score: UserScore): Long

    @Query("SELECT * FROM scores WHERE userId = :userId LIMIT 1")
    suspend fun getScore(userId: Int): UserScore?
}


