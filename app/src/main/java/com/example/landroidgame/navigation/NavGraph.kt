package com.example.landroidgame.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.landroidgame.ui.games.GuessNumberScreen
import com.example.landroidgame.ui.games.QuizScreen
import com.example.landroidgame.ui.games.RiddleScreen
import com.example.landroidgame.ui.home.HomeScreen
import com.example.landroidgame.ui.home.HomeViewModel
import com.example.landroidgame.ui.layout.MainLayout
import com.example.landroidgame.ui.login.LoginScreen
import com.example.landroidgame.ui.login.RegisterScreen
import com.example.landroidgame.ui.reward.RewardsScreen

@Composable
fun NavGraph(homeViewModel: HomeViewModel) {

    val navController = rememberNavController()

    NavHost(navController, startDestination = "login") {

        composable("login") {
            LoginScreen(navController)
        }

        composable("register") {
            RegisterScreen(navController)
        }

        composable("home/{userId}") {
            val userId = it.arguments!!.getString("userId")!!.toInt()

            LaunchedEffect(userId) {
                homeViewModel.loadScore(userId)
            }

            MainLayout(navController, userId, homeViewModel) { padding ->
                HomeScreen(padding,homeViewModel)
            }
        }


        composable("guess/{userId}") {
            val userId = it.arguments!!.getString("userId")!!.toInt()
            MainLayout(navController, userId, homeViewModel) { padding ->
                GuessNumberScreen(userId, homeViewModel, padding)
            }
        }

        composable("quiz/{userId}") {
            val userId = it.arguments!!.getString("userId")!!.toInt()
            MainLayout(navController, userId, homeViewModel) { padding ->
                QuizScreen(userId, homeViewModel, padding)
            }
        }

        composable("riddle/{userId}") {
            val userId = it.arguments!!.getString("userId")!!.toInt()
            MainLayout(navController, userId, homeViewModel) { padding ->
                RiddleScreen(userId, homeViewModel, padding)
            }
        }

        composable("rewards/{userId}") {
            val userId = it.arguments!!.getString("userId")!!.toInt()
            MainLayout(navController, userId, homeViewModel) { padding ->
                RewardsScreen(userId, homeViewModel, padding)
            }
        }

    }
}
