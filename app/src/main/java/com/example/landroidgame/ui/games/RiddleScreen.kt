package com.example.landroidgame.ui.games

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.landroidgame.ui.home.HomeViewModel

@Composable
fun RiddleScreen(
    userId: Int,
    homeViewModel: HomeViewModel,
    padding: PaddingValues
) {
    val riddles = listOf(
        Pair("Je suis toujours devant toi mais tu ne peux jamais me voir. Qui suis-je ?", "avenir"),
        Pair("Plus je grandis, moins on me voit. Qui suis-je ?", "obscurité"),
        Pair("Je peux être brisé sans être touché. Qui suis-je ?", "promesse"),
        Pair("Je tombe mais je ne me fais jamais mal. Qui suis-je ?", "pluie"),
        Pair("Je commence la nuit et finis le matin. Qui suis-je ?", "nuit"),
        Pair("Je suis pris avant de vous être donné. Qui suis-je ?", "photo"),
        Pair("Je n’ai ni bouche ni voix, mais je réponds quand on m’appelle. Qui suis-je ?", "écho"),
        Pair("Plus je suis chaud, plus je disparais. Qui suis-je ?", "glace"),
        Pair("Je peux remplir une pièce mais ne pèse rien. Qui suis-je ?", "lumière"),
        Pair("Je cours sans jamais me fatiguer. Qui suis-je ?", "rivière")
    )


    var index by remember { mutableStateOf(0) }
    var answer by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }

    val current = riddles[index]

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(padding)
            .padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {

        Card(
            modifier = Modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(6.dp)
        ) {
            Column(
                modifier = Modifier.padding(24.dp)
            ) {

                Text(
                    "💡 Devinette",
                    style = MaterialTheme.typography.headlineMedium
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    current.first,
                    style = MaterialTheme.typography.titleMedium
                )

                Spacer(modifier = Modifier.height(16.dp))

                OutlinedTextField(
                    value = answer,
                    onValueChange = { answer = it },
                    label = { Text("Votre réponse") },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = {
                        if (answer.lowercase().trim() == current.second) {
                            message = "Bonne réponse +3 ⭐"
                            homeViewModel.increaseScore(userId)
                            index = (index + 1) % riddles.size
                            answer = ""
                        } else {
                            message = "Essaie encore ❌"
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Valider")
                }

                if (message.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        message,
                        color = if (message.contains("Bonne"))
                            MaterialTheme.colorScheme.primary
                        else
                            MaterialTheme.colorScheme.error
                    )
                }
            }
        }
    }
}
