
package fr.stageacademy.quiz

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import fr.stageacademy.quiz.ui.theme.QuizTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            QuizTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    WelcomeScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

// Vérifie si la réponse choisie est correcte.
fun isCorrectAnswer(
    selectedAnswer: String,
    correctAnswer: String,
): Boolean {
    val result: Boolean = selectedAnswer == correctAnswer
    return result
}

fun showHelp(): Unit {
    println("Choisis une réponse pour continuer.")
}

fun main(): Unit {
    val questionText: String = "Quel outil garde l’historique du code ?"
    val firstChoice: String = "Git"
    val secondChoice: String = "Android"
    val thirdChoice: String = "Compose"
    val correctAnswer: String = "Git"

    val isFirstChoiceCorrect: Boolean = isCorrectAnswer(firstChoice, correctAnswer)
    val isSecondChoiceCorrect: Boolean = isCorrectAnswer(secondChoice, correctAnswer)
    val isThirdChoiceCorrect: Boolean = isCorrectAnswer(thirdChoice, correctAnswer)

    println(questionText)
    showHelp()
    println(isFirstChoiceCorrect)
    println(isSecondChoiceCorrect)
    println(isThirdChoiceCorrect)
}

@Composable
fun WelcomeScreen(modifier: Modifier = Modifier) {

    // QUESTION 1

    val questionText: String = "Quel outil garde l’historique du code ?"
    val firstQuestionChoices: List<String> = listOf(
        "Logcat",
        "Android",
        "Compose",
        "Git",
    )
    val correctAnswer: String = "Git"

    var feedbackText: String by remember {
        mutableStateOf("Choisis une réponse.")
    }

    fun checkAnswer(selectedAnswer: String): Unit {
        val isAnswerCorrect: Boolean = isCorrectAnswer(
            selectedAnswer,
            correctAnswer,
        )

        if (isAnswerCorrect) {
            feedbackText = "Bonne réponse !"
        } else {
            feedbackText = "Essaie encore."
        }
    }

    // QUESTION 2

    val secondQuestionText: String = "Quel composant Compose affiche du texte ?"
    val secondQuestionChoices: List<String> = listOf(
        "Button",
        "Text",
        "Column",
    )
    val secondQuestionCorrectAnswer: String = "Text"

    var secondFeedbackText: String by remember {
        mutableStateOf("Choisis une réponse pour la question 2.")
    }

    fun checkSecondAnswer(selectedAnswer: String): Unit {
        val isAnswerCorrect: Boolean = isCorrectAnswer(
            selectedAnswer,
            secondQuestionCorrectAnswer,
        )

        if (isAnswerCorrect) {
            secondFeedbackText = "Bonne réponse !"
        } else {
            secondFeedbackText = "Essaie encore."
        }
    }

    // AFFICHAGE DES DEUX QUESTIONS

    // QUESTION 3

    val thirdQuestionText: String = "Qu'est-ce que le camelCase ?"
    val thirdQuestionFirstChoice: String = "commeÇa"
    val thirdQuestionSecondChoice: String = "Commeça"
    val thirdQuestionThirdChoice: String = "CommeÇa"
    val thirdQuestionCorrectAnswer: String = "commeÇa"

    var thirdFeedbackText: String by remember {
        mutableStateOf("Choisis une réponse.")
    }

    fun checkThirdAnswer(selectedAnswer: String): Unit {
        val isAnswerCorrect: Boolean = isCorrectAnswer(
            selectedAnswer,
            thirdQuestionCorrectAnswer
        )

        if (isAnswerCorrect) {
            thirdFeedbackText = "Bonne réponse !"
        } else {
            thirdFeedbackText = "Essaie encore."
        }
    }
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(
            16.dp,
            Alignment.CenterVertically
        ),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {

        Text(
            text = stringResource(R.string.welcome_title),
            style = MaterialTheme.typography.headlineMedium,
        )

        // Affichage question 1

        Text(text = questionText)

        for (choice: String in firstQuestionChoices) {
            Button(onClick = { checkAnswer(choice) }) {
                Text(text = choice)
            }
        }


        Text(text = feedbackText)

        // Affichage question 2

        Text(text = secondQuestionText)

        for (choice: String in secondQuestionChoices) {
            Button(onClick = { checkSecondAnswer(choice) }) {
                Text(text = choice)
            }
        }

        Text(text = secondFeedbackText)
        // AFFICHAGE QUESTION 3

        Text(text = thirdQuestionText)

        Button(onClick = { checkThirdAnswer(thirdQuestionFirstChoice) }) {
            Text(text = thirdQuestionFirstChoice)
        }

        Button(onClick = { checkThirdAnswer(thirdQuestionSecondChoice) }) {
            Text(text = thirdQuestionSecondChoice)
        }

        Button(onClick = { checkThirdAnswer(thirdQuestionThirdChoice) }) {
            Text(text = thirdQuestionThirdChoice)
        }

        Text(text = thirdFeedbackText)
    }
}

@Preview(showBackground = true, locale = "fr")
@Composable
private fun WelcomeScreenPreview() {
    QuizTheme {
        WelcomeScreen()
    }
//Question 3

val thirdQuestionText: String = "Qu'est-ce que le camelCase ?"
val thirdQuestionFirstChoice: String = "commeÇa"
val thirdQuestionSecondChoice: String = "Commeça"
val thirdQuestionThirdChoice: String = "CommeÇa"
val thirdQuestionCorrectAnswer: String = "commeÇa"

var thirdFeedbackText: String by remember {
    mutableStateOf("Choisis une réponse.")}

    fun checkThirdAnswer(selectedAnswer: String): Unit {

        val isAnswerCorrect: Boolean = isCorrectAnswer(
            selectedAnswer,
            thirdQuestionCorrectAnswer
        )

        if (isAnswerCorrect) {
            thirdFeedbackText = "Bonne réponse !"
        } else {
            thirdFeedbackText = "Essaie encore."
        }
    }
    Text(text = thirdQuestionText)

    Button(onClick = { checkThirdAnswer(thirdQuestionFirstChoice) }) {
        Text(text = thirdQuestionFirstChoice)
    }

    Button(onClick = { checkThirdAnswer(thirdQuestionSecondChoice) }) {
        Text(text = thirdQuestionSecondChoice)
    }

    Button(onClick = { checkThirdAnswer(thirdQuestionThirdChoice) }) {
        Text(text = thirdQuestionThirdChoice)
    }

    Text(text = thirdFeedbackText)

    fun isCorrectAnswer(
        selectedAnswer: String,
        correctAnswer: String
    ): Boolean {
        val result: Boolean = selectedAnswer == correctAnswer
        return result
    }}
