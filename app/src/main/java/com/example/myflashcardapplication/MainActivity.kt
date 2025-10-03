package com.example.myflashcardapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FlashcardsApp()
        }
    }
}

@Composable
fun FlashcardsApp() {
    // App State
    var screenState by remember { mutableStateOf("welcome") } // welcome, question, score
    var currentQuestionIndex by remember { mutableIntStateOf(0) }
    var score by remember { mutableIntStateOf(0) }
    var feedback by remember { mutableStateOf("") }

    // History & Maths Questions (10)
    val questions = listOf(
        "2+2x3=8." to true,
        "The pyramids were built by ancient Romans." to false,
        "Nelson Mandela is the first black president of South Africa." to true,
        "If X-3=7 the the value of X is 10." to true,
        "Nelson Mandela is the first president of South Africa." to false,
        "The square root of 64 is 8." to true,
        "The equestion Y=2X^2+3X-4 is linear equestion." to false,
        "The city of Cape Town is one of the three capital cities of South Africa." to true,
        "Apartheid in South Africa Ended in 1984." to false,
        "10-3x2=4." to true
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFFFFF3E0), // light orange
                        Color(0xFFFFEBB5)  // light yellow
                    )
                )
            )
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        when (screenState) {
            // Welcome Screen
            "welcome" -> {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        "Flashcard Quiz: History & Maths",
                        style = MaterialTheme.typography.headlineMedium.copy(
                            color = Color(0xFF0D47A1), // dark blue
                            fontWeight = FontWeight.Bold,
                            fontSize = 30.sp
                        ),
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(bottom = 24.dp)
                    )
                    Text(
                        "Test your knowledge with history and maths questions!",
                        style = MaterialTheme.typography.bodyLarge.copy(
                            color = Color(0xFF3E2723) // dark brown
                        ),
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(bottom = 32.dp)
                    )
                    Button(
                        onClick = {
                            screenState = "question"
                            currentQuestionIndex = 0
                            score = 0
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1976D2)),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("Start Quiz", color = Color.White)
                    }
                }
            }

            // Question Screen
            "question" -> {
                val (questionText, correctAnswer) = questions[currentQuestionIndex]
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        "Question ${currentQuestionIndex + 1} of ${questions.size}",
                        style = MaterialTheme.typography.bodyLarge.copy(
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF0D47A1)
                        ),
                        modifier = Modifier.padding(bottom = 16.dp)
                    )

                    Text(
                        questionText,
                        style = MaterialTheme.typography.headlineSmall.copy(
                            fontWeight = FontWeight.Medium,
                            fontSize = 24.sp,
                            color = Color(0xFF1B1B1B)
                        ),
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(bottom = 32.dp)
                    )

                    Row(
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Button(
                            onClick = {
                                feedback =
                                    if (correctAnswer) {
                                        score++
                                        "Correct!"
                                    } else {
                                        "Wrong!"
                                    }
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E7D32)),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("True", color = Color.White)
                        }

                        Spacer(modifier = Modifier.width(16.dp))

                        Button(
                            onClick = {
                                feedback =
                                    if (!correctAnswer) {
                                        score++
                                        "Correct!"
                                    } else {
                                        "Wrong!"
                                    }
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD32F2F)),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("False", color = Color.White)
                        }
                    }

                    if (feedback.isNotEmpty()) {
                        Text(
                            feedback,
                            style = MaterialTheme.typography.bodyLarge.copy(
                                fontWeight = FontWeight.SemiBold,
                                color = if (feedback == "Correct!") Color(0xFF388E3C) else Color(
                                    0xFFC62828
                                )
                            ),
                            modifier = Modifier.padding(top = 16.dp)
                        )

                        Button(
                            onClick = {
                                feedback = ""
                                if (currentQuestionIndex < questions.lastIndex) {
                                    currentQuestionIndex++
                                } else {
                                    screenState = "score"
                                }
                            },
                            modifier = Modifier.padding(top = 24.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1976D2))
                        ) {
                            Text(
                                if (currentQuestionIndex < questions.lastIndex) "Next" else "Finish",
                                color = Color.White
                            )
                        }
                    }
                }
            }

            // Score Screen
            "score" -> {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        "Quiz Complete!",
                        style = MaterialTheme.typography.headlineMedium.copy(
                            color = Color(0xFF0D47A1),
                            fontWeight = FontWeight.Bold
                        ),
                        modifier = Modifier.padding(bottom = 24.dp)
                    )

                    Text(
                        "Your Score: $score / ${questions.size}",
                        style = MaterialTheme.typography.headlineSmall.copy(
                            fontWeight = FontWeight.Medium,
                            color = Color(0xFF1B1B1B)
                        ),
                        modifier = Modifier.padding(bottom = 16.dp)
                    )

                    val feedbackText = when {
                        score == questions.size -> "Excellent!"
                        score >= questions.size / 2 -> "Great job!"
                        else -> "Keep practising!"
                    }

                    Text(
                        feedbackText,
                        style = MaterialTheme.typography.bodyLarge.copy(
                            color = Color(0xFF3E2723),
                            fontWeight = FontWeight.SemiBold
                        ),
                        modifier = Modifier.padding(bottom = 32.dp)
                    )

                    Button(
                        onClick = { screenState = "welcome" },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1976D2)),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("Restart Quiz", color = Color.White)
                    }
                }
            }
        }
    }
}
