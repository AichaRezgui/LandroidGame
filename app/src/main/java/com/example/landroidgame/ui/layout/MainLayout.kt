package com.example.landroidgame.ui.layout

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.landroidgame.ui.home.HomeViewModel
import kotlinx.coroutines.launch
import androidx.compose.material3.TopAppBarDefaults

data class GameItem(
    val route: String,
    val title: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainLayout(
    navController: NavController,
    userId: Int,
    homeViewModel: HomeViewModel,
    content: @Composable (PaddingValues) -> Unit
) {
    val score by homeViewModel.score.collectAsState()
    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    val games = listOf(
        GameItem("home/$userId", "🏠 Accueil"),
        GameItem("guess/$userId", "🎲 Guess Number"),
        GameItem("quiz/$userId", "❓ Quiz"),
        GameItem("riddle/$userId", "💡 Devinette"),
        GameItem("rewards/$userId", "🎁 Récompenses")
    )

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet(
                modifier = Modifier
                    .background(MaterialTheme.colorScheme.primary)
            ) {
                Spacer(Modifier.height(24.dp))

                Text(
                    "🎮 Landroid Game",
                    style = MaterialTheme.typography.titleLarge,
                    color = Color.Black,
                    modifier = Modifier.padding(16.dp)
                )

                Divider(color = Color.White.copy(alpha = 0.3f))

                games.forEach { item ->
                    NavigationDrawerItem(
                        label = { Text(item.title, color = Color.Black) },
                        selected = false,
                        onClick = {
                            navController.navigate(item.route)
                            scope.launch { drawerState.close() }
                        },
                        colors = NavigationDrawerItemDefaults.colors(
                            selectedTextColor = Color.Black,
                            unselectedTextColor = Color.Black,
                            selectedContainerColor = Color.White.copy(alpha = 0.2f)
                        )
                    )
                }

                Spacer(Modifier.weight(1f))
                Divider(color = Color.White.copy(alpha = 0.3f))

                NavigationDrawerItem(
                    label = { Text("🚪 Logout", color = Color.Black) },
                    selected = false,
                    onClick = {
                        homeViewModel.resetScore()
                        navController.navigate("login") {
                            popUpTo(0)
                        }
                    },
                    colors = NavigationDrawerItemDefaults.colors(
                        unselectedTextColor = Color.White
                    )
                )
            }
        }
    ) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Score : $score ⭐", color = Color.White) },
                    navigationIcon = {
                        IconButton(onClick = { scope.launch { drawerState.open() } }) {
                            Icon(
                                Icons.Default.Menu,
                                contentDescription = "Menu",
                                tint = Color.White
                            )
                        }
                    },
                    colors = TopAppBarDefaults.mediumTopAppBarColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        titleContentColor = Color.White,
                        navigationIconContentColor = Color.White
                    )
                )
            }
        ) { padding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                MaterialTheme.colorScheme.primary.copy(alpha = 0.1f),
                                MaterialTheme.colorScheme.background
                            )
                        )
                    )
            ) {
                content(padding)
            }
        }
    }
}