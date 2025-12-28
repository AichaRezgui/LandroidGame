package com.example.landroidgame.ui.games

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.landroidgame.data.api.RetrofitInstance
import kotlinx.coroutines.launch

class QuizViewModel : ViewModel() {

    val questionsMap = mapOf(
        "Culture" to listOf(
            Question("La France est en Europe", true),
            Question("La tour Eiffel est en Allemagne", false),
            Question("Le Soleil est une planète", false),
            Question("L’eau bout à 100°C", true),
            Question("Shakespeare est un écrivain anglais", true),
            Question("Le Japon a 3 capitales", false),
            Question("La Chine est le pays le plus peuplé", true),
            Question("L’Antarctique est un désert", true)
        ),
        "Animaux" to listOf(
            Question("Le dauphin est un mammifère", true),
            Question("Le chat est herbivore", false),
            Question("Les pingouins volent", false),
            Question("L’éléphant est le plus grand mammifère terrestre", true),
            Question("Les tortues peuvent respirer sous l’eau", false),
            Question("Le requin est un poisson", true),
            Question("Le koala vit en Afrique", false),
            Question("Les abeilles produisent du miel", true)
        ),
        "Musique" to listOf(
            Question("Beethoven était un compositeur allemand", true),
            Question("La guitare est un instrument à cordes", true),
            Question("Le piano est un instrument à vent", false),
            Question("Le rap est né aux USA", true),
            Question("Mozart a écrit la symphonie n°40", true),
            Question("Le rock est apparu dans les années 1800", false),
            Question("Le violon a 4 cordes", true),
            Question("La batterie est un instrument de percussion", true)
        ),
        "Sport" to listOf(
            Question("Le football se joue à 11 joueurs par équipe", true),
            Question("Le basket se joue avec un ballon rond", true),
            Question("Le tennis se joue sur un ring", false),
            Question("La natation est un sport olympique", true),
            Question("Le marathon fait 42 km", true),
            Question("Le rugby se joue avec 15 joueurs par équipe", true),
            Question("Le volley se joue sans filet", false),
            Question("Le cyclisme a le Tour de France comme compétition célèbre", true)
        )
    )

    fun loadImage(onImageReady: (String) -> Unit) {
        viewModelScope.launch {
            try {
                val response = RetrofitInstance.api.getRandomImage()
                if (response.isSuccessful) {
                    onImageReady("https://picsum.photos/400/200")
                }
            } catch (_: Exception) {}
        }
    }
}
