package com.example.landroidgame.ui.games

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.rememberAsyncImagePainter
import com.example.landroidgame.ui.home.HomeViewModel

@Composable
fun QuizScreen(
    userId: Int,
    homeViewModel: HomeViewModel,
    padding: PaddingValues
) {
    val quizViewModel: QuizViewModel = viewModel()

    var imageUrl by remember { mutableStateOf("") }
    var showDomains by remember { mutableStateOf(true) }
    var selectedDomain by remember { mutableStateOf("") }
    var index by remember { mutableStateOf(0) }
    var message by remember { mutableStateOf("") }

    val currentQuestion = if (selectedDomain.isNotEmpty())
        quizViewModel.questionsMap[selectedDomain]?.get(index) else null

    LaunchedEffect(Unit) {
        quizViewModel.loadImage { imageUrl = it }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(padding)
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (imageUrl.isNotEmpty()) {
            Image(
                painter = rememberAsyncImagePainter(imageUrl),
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
                    .shadow(8.dp, RoundedCornerShape(12.dp))
            )
            Spacer(Modifier.height(16.dp))
        }

        if (showDomains) {
            Text(
                "Choisis un domaine",
                style = MaterialTheme.typography.headlineMedium
            )
            Spacer(Modifier.height(12.dp))

            val domains = listOf("Culture", "Animaux", "Musique", "Sport")
            domains.forEach { domain ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp)
                        .clickable {
                            selectedDomain = domain
                            showDomains = false
                            index = 0
                            message = ""
                        },
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer
                    ),
                    elevation = CardDefaults.cardElevation(6.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            domain,
                            fontSize = 18.sp,
                            style = MaterialTheme.typography.titleMedium
                        )
                        Spacer(Modifier.weight(1f))
                        Text(
                            "+3 ⭐ / bonne réponse",
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }
        } else {
            currentQuestion?.let { question ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.secondaryContainer
                    ),
                    elevation = CardDefaults.cardElevation(6.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            "Domaine : $selectedDomain",
                            style = MaterialTheme.typography.titleMedium
                        )
                        Spacer(Modifier.height(12.dp))
                        Text(
                            question.text,
                            style = MaterialTheme.typography.headlineSmall
                        )
                        Spacer(Modifier.height(16.dp))

                        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                            Button(onClick = {
                                if (question.answer) {
                                    message = "Bonne réponse +3 ⭐"
                                    homeViewModel.increaseScore(userId)
                                } else message = "Mauvaise réponse ❌"

                                if (index < 7) index++ else {
                                    showDomains = true
                                    selectedDomain = ""
                                }
                            }) {
                                Text("Vrai")
                            }

                            OutlinedButton(onClick = {
                                if (!question.answer) {
                                    message = "Bonne réponse +3 ⭐"
                                    homeViewModel.increaseScore(userId)
                                } else message = "Mauvaise réponse ❌"

                                if (index < 7) index++ else {
                                    showDomains = true
                                    selectedDomain = ""
                                }
                            }) {
                                Text("Faux")
                            }
                        }

                        if (message.isNotEmpty()) {
                            Spacer(Modifier.height(12.dp))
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
    }
}
