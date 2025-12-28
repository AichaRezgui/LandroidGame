package com.example.landroidgame.data.entity

import androidx.room.Entity

@Entity(
    tableName = "scores",
    primaryKeys = ["userId"]
)
data class UserScore(
    val userId: Int,
    val score: Int
)
