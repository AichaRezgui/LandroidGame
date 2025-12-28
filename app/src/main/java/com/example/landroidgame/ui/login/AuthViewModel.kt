package com.example.landroidgame.ui.login

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.landroidgame.data.database.AppDatabase
import com.example.landroidgame.data.entity.User
import com.example.landroidgame.data.entity.UserScore
import kotlinx.coroutines.launch

class AuthViewModel(application: Application) : AndroidViewModel(application) {

    private val db = AppDatabase.getDatabase(application)
    private val userDao = db.userDao()
    private val scoreDao = db.scoreDao()

    fun register(
        username: String,
        password: String,
        onSuccess: () -> Unit = {}
    ) {
        viewModelScope.launch {
            val user = User(username = username, password = password)
            val userId = userDao.insertUser(user).toInt()
            scoreDao.insertOrUpdate(
                UserScore(userId = userId, score = 0)
            )

            onSuccess()
        }
    }

    fun login(
        username: String,
        password: String,
        onSuccess: (Int) -> Unit
    ) {
        viewModelScope.launch {
            val user = userDao.login(username, password)
            user?.let {
                onSuccess(it.id)
            }
        }
    }
}
