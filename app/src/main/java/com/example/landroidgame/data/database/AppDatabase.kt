package com.example.landroidgame.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.landroidgame.data.dao.ScoreDao
import com.example.landroidgame.data.dao.UserDao
import com.example.landroidgame.data.entity.User
import com.example.landroidgame.data.entity.UserScore

@Database(
    entities = [User::class, UserScore::class],
    version = 1
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun userDao(): UserDao
    abstract fun scoreDao(): ScoreDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "landroid_db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}