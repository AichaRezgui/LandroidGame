package com.example.landroidgame.ui.home

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun HomeScreen(
    padding: PaddingValues,
    homeViewModel: HomeViewModel
) {
    val username by homeViewModel.username.collectAsState()
    val score by homeViewModel.score.collectAsState()

    Column(
        modifier = Modifier
            .padding(padding)
            .padding(20.dp)
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {

        Text(
            text = "Bienvenue 👋 $username",
            style = MaterialTheme.typography.headlineLarge
        )

        Spacer(Modifier.height(6.dp))

        Text(
            text = "Notre application vous propose des jeux amusants 🎮 pour se divertir et gagner de vrais cadeaux grâce aux points ⭐",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(Modifier.height(20.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer
            ),
            elevation = CardDefaults.cardElevation(6.dp)
        ) {
            Column(Modifier.padding(16.dp)) {
                Text("🎯 Votre score", style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(6.dp))
                Text(
                    "$score ⭐",
                    style = MaterialTheme.typography.headlineMedium
                )
            }
        }

        Spacer(Modifier.height(24.dp))

        Text(
            "🎮 Jeux disponibles",
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(Modifier.height(12.dp))

        GameCard(
            title = "Guess Number 🎲",
            description = "Devinez un nombre entre 1 et 50 en 5 tentatives.",
            reward = "+3 ⭐ si vous gagnez"
        )

        GameCard(
            title = "Quiz ❓",
            description = "Répondez par Vrai ou Faux aux questions.",
            reward = "+3 ⭐ par bonne réponse"
        )

        GameCard(
            title = "Devinette 🧠",
            description = "Lisez la question et trouvez la bonne réponse.",
            reward = "+3 ⭐ par bonne réponse"
        )

        Spacer(Modifier.height(20.dp))
    }
}

@Composable
fun GameCard(
    title: String,
    description: String,
    reward: String
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Text(title, style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(4.dp))
            Text(description, style = MaterialTheme.typography.bodyMedium)
            Spacer(Modifier.height(6.dp))
            Text(
                reward,
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}



