package com.example.landroidgame.ui.home

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.landroidgame.data.database.AppDatabase
import com.example.landroidgame.data.entity.UserScore
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class HomeViewModel(application: Application) : AndroidViewModel(application) {

    private val scoreDao = AppDatabase.getDatabase(application).scoreDao()

    private val _score = MutableStateFlow(0)
    val score: StateFlow<Int> = _score

    private var currentUserId: Int? = null

    private val userDao = AppDatabase.getDatabase(application).userDao()

    private val _username = MutableStateFlow("")
    val username: StateFlow<String> = _username


    fun loadScore(userId: Int) {
        viewModelScope.launch {
            currentUserId = userId

            _username.value = userDao.getUsername(userId) ?: "Player"

            val userScore = scoreDao.getScore(userId)
            _score.value = userScore?.score ?: 0

            if (userScore == null) {
                scoreDao.insertOrUpdate(UserScore(userId, 0))
            }
        }
    }


    fun increaseScore(userId: Int) {
        viewModelScope.launch {
            val newScore = _score.value + 3
            _score.value = newScore

            scoreDao.insertOrUpdate(
                UserScore(userId = userId, score = newScore)
            )
        }
    }


    fun resetScore() {
        _score.value = 0
        currentUserId = null
    }

    fun spendPoints(userId: Int, cost: Int, onResult: (Boolean) -> Unit) {
        viewModelScope.launch {
            if (_score.value >= cost) {
                val newScore = _score.value - cost
                _score.value = newScore

                scoreDao.insertOrUpdate(
                    UserScore(userId = userId, score = newScore)
                )

                onResult(true)
            } else {
                onResult(false)
            }
        }
    }

}
