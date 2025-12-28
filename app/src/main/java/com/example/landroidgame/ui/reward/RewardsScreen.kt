package com.example.landroidgame.ui.reward

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.landroidgame.ui.home.HomeViewModel

@Composable
fun RewardsScreen(
    userId: Int,
    homeViewModel: HomeViewModel,
    padding: PaddingValues
) {
    val score by homeViewModel.score.collectAsState()
    val context = LocalContext.current

    val rewards = listOf(
        Reward(
            title = "🎬 2 Tickets Cinéma",
            description = "Valable dans toutes les salles partenaires",
            cost = 200
        ),
        Reward(
            title = "🛍️ Bon d'achat FATALE",
            description = "Valeur 70 DT",
            cost = 600
        ),
        Reward(
            title = "☕ Carte Café",
            description = "1 boisson gratuite",
            cost = 120
        ),
        Reward(
            title = "🎧 Casque Bluetooth",
            description = "Livraison gratuite",
            cost = 1200
        )
    )

    Column(
        modifier = Modifier
            .padding(padding)
            .padding(20.dp)
            .verticalScroll(rememberScrollState())
    ) {

        Text(
            "🎁 Récompenses",
            style = MaterialTheme.typography.headlineLarge
        )

        Spacer(Modifier.height(6.dp))

        Text(
            "Échangez vos points ⭐ contre des cadeaux réels",
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(Modifier.height(16.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.secondaryContainer
            )
        ) {
            Column(Modifier.padding(16.dp)) {
                Text("Votre solde")
                Text(
                    "$score ⭐",
                    style = MaterialTheme.typography.headlineMedium
                )
            }
        }

        Spacer(Modifier.height(20.dp))

        rewards.forEach { reward ->
            RewardCard(
                reward = reward,
                onBuy = {
                    homeViewModel.spendPoints(userId, reward.cost) { success ->
                        if (success) {
                            Toast
                                .makeText(
                                    context,
                                    "🎉 Achat réussi : ${reward.title}",
                                    Toast.LENGTH_LONG
                                )
                                .show()
                        } else {
                            Toast
                                .makeText(
                                    context,
                                    "❌ Points insuffisants",
                                    Toast.LENGTH_SHORT
                                )
                                .show()
                        }
                    }
                }
            )
        }
    }
}
@Composable
fun RewardCard(
    reward: Reward,
    onBuy: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        elevation = CardDefaults.cardElevation(6.dp)
    ) {
        Column(Modifier.padding(16.dp)) {

            Text(reward.title, style = MaterialTheme.typography.titleMedium)

            Spacer(Modifier.height(4.dp))

            Text(
                reward.description,
                style = MaterialTheme.typography.bodyMedium
            )

            Spacer(Modifier.height(8.dp))

            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    "${reward.cost} ⭐",
                    color = MaterialTheme.colorScheme.primary,
                    style = MaterialTheme.typography.labelLarge
                )

                Button(onClick = onBuy) {
                    Text("Acheter")
                }
            }
        }
    }
}
