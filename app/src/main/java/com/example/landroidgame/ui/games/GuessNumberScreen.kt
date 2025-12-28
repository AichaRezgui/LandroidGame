package com.example.landroidgame.ui.games

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.landroidgame.ui.home.HomeViewModel
import kotlin.random.Random

@Composable
fun GuessNumberScreen(
    userId: Int,
    homeViewModel: HomeViewModel,
    padding: PaddingValues
) {
    var secretNumber by remember { mutableStateOf(Random.nextInt(1, 51)) }
    var userInput by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("Devine un nombre entre 1 et 50") }
    var attempts by remember { mutableStateOf(0) }
    var gameOver by remember { mutableStateOf(false) }

    val maxAttempts = 5

    Column(
        modifier = Modifier
            .padding(padding)
            .padding(24.dp)
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            "🎯 Guess The Number",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(12.dp))

        Card(
            shape = RoundedCornerShape(20.dp),
            elevation = CardDefaults.cardElevation(6.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .background(MaterialTheme.colorScheme.surface)
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text(
                    message,
                    style = MaterialTheme.typography.bodyLarge
                )

                Spacer(Modifier.height(16.dp))

                OutlinedTextField(
                    value = userInput,
                    onValueChange = { userInput = it },
                    label = { Text("Votre nombre") },
                    enabled = !gameOver,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true
                )

                Spacer(Modifier.height(16.dp))

                Button(
                    enabled = !gameOver,
                    onClick = {
                        val guess = userInput.toIntOrNull()

                        if (guess == null || guess !in 1..50) {
                            message = "❌ Entrez un nombre valide (1-50)"
                            return@Button
                        }

                        attempts++

                        when {
                            guess == secretNumber -> {
                                message = "🏆 Bravo ! +3 ⭐"
                                homeViewModel.increaseScore(userId)
                                gameOver = true
                            }

                            attempts == maxAttempts -> {
                                message = "💀 Perdu ! Le nombre était $secretNumber"
                                gameOver = true
                            }

                            guess < secretNumber -> {
                                message = "⬆️ Plus grand ! (${maxAttempts - attempts} essais restants)"
                            }

                            else -> {
                                message = "⬇️ Plus petit ! (${maxAttempts - attempts} essais restants)"
                            }
                        }

                        userInput = ""
                    }
                ) {
                    Text("Valider")
                }

                Spacer(Modifier.height(12.dp))

                if (gameOver) {
                    OutlinedButton(
                        onClick = {
                            secretNumber = Random.nextInt(1, 51)
                            attempts = 0
                            gameOver = false
                            message = "Devine un nombre entre 1 et 50"
                            userInput = ""
                        }
                    ) {
                        Icon(Icons.Default.Refresh, contentDescription = null)
                        Spacer(Modifier.width(8.dp))
                        Text("Rejouer")
                    }
                }
            }
        }

        Spacer(Modifier.height(16.dp))

        Text(
            "Essais : $attempts / $maxAttempts",
            style = MaterialTheme.typography.bodyMedium,
            color = Color.Gray
        )
    }
}
