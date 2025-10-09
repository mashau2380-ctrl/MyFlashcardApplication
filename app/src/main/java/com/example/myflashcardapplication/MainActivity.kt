package com.example.myflashcardapplication


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // setContent defines the UI using Jetpack Compose
        setContent {
            //default colors
            MaterialTheme(
                colorScheme = lightColorScheme(
                    primary = Color(0xFF6366F1),
                    secondary = Color(0xFFEC4899),
                    background = Color(0xFFF8FAFC),
                    surface = Color(0xFFFFFFFF),
                    onPrimary = Color.White,
                    onSecondary = Color.White
                )
            ) {
                // Call our app composable function
                MyFlashcardsApplication()
                
            }
        }
    }
}

@Composable
fun MyFlashcardsApplication() {
    // screenState controls which sceen to show: "welcome", "question", or "score"
    var screenState by remember { mutableStateOf("welcome") }
    var currentQuestionIndex by remember { mutableIntStateOf(0) }
    var score by remember { mutableIntStateOf(0) }
    var feedback by remember { mutableStateOf("") }
    var showFeedback by remember { mutableStateOf(false) }

    val backgroundGradient = Brush.verticalGradient(
        colors = listOf(
            Color(0xFFF8FAFC),
            Color(0xFFE2E8F0)
        )
    )

    //list of questions.
    // Each item is a Pair(questionText, isTrue). true means the correct answer is "True"
    val questions = listOf(
        "2+2x3=8." to true,
        "The pyramids were built by ancient Romans." to false,
        "Nelson Mandela is the first black president of South Africa." to true,
        "If X-3=7 the the value of X is 10." to true,
        "Nelson Mandela is the first president of South Africa." to false,
        "The square root of 64 is 8." to true,
        "The equation Y=2X^2+3X-4 is linear equation." to false,
        "The city of Cape Town is one of the three capital cities of South Africa." to true,
        "Apartheid in South Africa Ended in 1984." to false,
        "10-3x2=4." to true
    )

    Box(
        modifier = Modifier
            .fillMaxSize()                   // take the full screen
            .background(backgroundGradient)  // appl the gradient background
            .padding(24.dp),                 // padding from screen edges
        contentAlignment = Alignment.Center   // center chidren
    ) {
        when (screenState) {
            //Welcome screen
            "welcome" -> {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center,
                    modifier = Modifier.fillMaxSize()
                ) {
                    //A rounded card rectangle that cntains the title and description
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 32.dp)
                            .shadow(16.dp, RoundedCornerShape(24.dp)),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        shape = RoundedCornerShape(24.dp)
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.padding(32.dp)
                        ) {
                            Spacer(modifier = Modifier.height(24.dp))
                            Text(
                                "Flashcard Quiz",
                                style = MaterialTheme.typography.headlineLarge.copy(
                                    color = MaterialTheme.colorScheme.primary,
                                    fontWeight = FontWeight.Bold
                                ),
                                textAlign = TextAlign.Center
                            )
                            Spacer(modifier = Modifier.height(8.dp))

                            Text(
                                "History & Mathematics",
                                style = MaterialTheme.typography.titleMedium.copy(
                                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                                ),
                                textAlign = TextAlign.Center
                            )

                            Spacer(modifier = Modifier.height(24.dp))
                            Text(
                                "Test your knowledge with 10 challenging questions from history and mathematics!",
                                style = MaterialTheme.typography.bodyLarge.copy(
                                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f)
                                ),
                                textAlign = TextAlign.Center,
                                lineHeight = 24.sp
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(32.dp))

                    // Start button, when clicked move to the first question and reset score
                    Button(
                        onClick = {
                            screenState = "question"   // switch to question screen
                            currentQuestionIndex = 0   // start from first question
                            score = 0                  // reset the score
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.primary
                        ),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .fillMaxWidth(0.8f)
                            .height(60.dp),
                        elevation = ButtonDefaults.buttonElevation(
                            defaultElevation = 8.dp,
                            pressedElevation = 4.dp
                        )
                    ) {
                        Icon(Icons.Default.PlayArrow, contentDescription = "Start", modifier = Modifier.size(24.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Start Quiz", style = MaterialTheme.typography.titleMedium)
                    }

                }
            }

            //Question screen
            "question" -> {
                // get current question text and the correct boolean answer
                val (questionText, correctAnswer) = questions[currentQuestionIndex]

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center,
                    modifier = Modifier.fillMaxSize()
                ) {
                    // Small progress bar that shows how many questions have been answered
                    LinearProgressIndicator(
                        progress = { (currentQuestionIndex + 1).toFloat() / questions.size.toFloat() },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(RoundedCornerShape(4.dp)),
                        color = MaterialTheme.colorScheme.primary,
                        trackColor = ProgressIndicatorDefaults.linearTrackColor,
                        strokeCap = ProgressIndicatorDefaults.LinearStrokeCap,
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    // Card containing the question text
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .shadow(16.dp, RoundedCornerShape(20.dp)),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        shape = RoundedCornerShape(20.dp)
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.padding(32.dp)
                        ) {
                            // Display "Question X/Y"
                            Text(
                                "Question ${currentQuestionIndex + 1}/${questions.size}",
                                style = MaterialTheme.typography.labelLarge.copy(
                                    color = MaterialTheme.colorScheme.primary,
                                    fontWeight = FontWeight.SemiBold
                                ),
                                modifier = Modifier.padding(bottom = 16.dp)
                            )

                            // The question itself
                            Text(
                                questionText,
                                style = MaterialTheme.typography.headlineSmall.copy(
                                    fontWeight = FontWeight.Medium,
                                    fontSize = 22.sp,
                                    color = MaterialTheme.colorScheme.onSurface
                                ),
                                textAlign = TextAlign.Center,
                                lineHeight = 28.sp
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(32.dp))

                    // If we are not showing feedback yet, show True/False buttons
                    if (!showFeedback) {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(16.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            // "True" button
                            Button(
                                onClick = {
                                    // Check if the correct answer is true
                                    val isCorrect = correctAnswer
                                    feedback = if (isCorrect) {
                                        score++
                                        "✓ Correct!"
                                    } else {
                                        "✗ Wrong!"
                                    }
                                    showFeedback = true
                                },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Color(0xFF10B981)
                                ),
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier
                                    .weight(1f)
                                    .height(56.dp),
                                elevation = ButtonDefaults.buttonElevation(defaultElevation = 8.dp)
                            ) {
                                Icon(Icons.Default.Check, contentDescription = "True")
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("True", style = MaterialTheme.typography.titleMedium)
                            }

                            // "False" button
                            Button(
                                onClick = {
                                    // For "False", the answer is correct when correctAnswer is false
                                    val isCorrect = !correctAnswer
                                    feedback = if (isCorrect) {
                                        score++
                                        "✓ Correct!"
                                    } else {
                                        "✗ Wrong!"
                                    }
                                    showFeedback = true
                                },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Color(0xFFEF4444)
                                ),
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier
                                    .weight(1f)
                                    .height(56.dp),
                                elevation = ButtonDefaults.buttonElevation(defaultElevation = 8.dp)
                            ) {
                                Icon(Icons.Default.Close, contentDescription = "False")
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("False", style = MaterialTheme.typography.titleMedium)
                            }
                        }
                    } else {
                        //Feedback card shown after answering
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .shadow(8.dp, RoundedCornerShape(16.dp)),
                            // green background when correct, red when wrong
                            colors = CardDefaults.cardColors(
                                containerColor = if (feedback.startsWith("✓")) Color(0xFFECFDF5) else Color(0xFFFEF2F2)
                            ),
                            shape = RoundedCornerShape(16.dp)
                        ) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                modifier = Modifier.padding(24.dp)
                            ) {
                                // Show feedback text
                                Text(
                                    feedback,
                                    style = MaterialTheme.typography.headlineMedium.copy(
                                        fontWeight = FontWeight.Bold,
                                        // text color depends on correctness
                                        color = if (feedback.startsWith("✓")) Color(0xFF065F46) else Color(0xFF991B1B)
                                    )
                                )

                                Spacer(modifier = Modifier.height(24.dp))

                                // Button to move to the next question
                                Button(
                                    onClick = {
                                        // hide feedback and clear it
                                        showFeedback = false
                                        feedback = ""
                                        // move to the next question
                                        if (currentQuestionIndex < questions.lastIndex) {
                                            currentQuestionIndex++
                                        } else {
                                            screenState = "score"
                                        }
                                    },
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = MaterialTheme.colorScheme.primary
                                    ),
                                    shape = RoundedCornerShape(12.dp),
                                    modifier = Modifier
                                        .fillMaxWidth(0.8f)
                                        .height(50.dp)
                                ) {
                                    Text(
                                        if (currentQuestionIndex < questions.size - 1) "Next Question" else "See Results",
                                        style = MaterialTheme.typography.titleMedium
                                    )
                                }
                            }
                        }
                    }
                }
            }

            //Results screen
            "score" -> {
                // calculate percentage to determine message and color
                val percentage = score.toFloat() / questions.size.toFloat()
                val resultColor = when {
                    percentage >= 0.8f -> Color(0xFF10B981)  // green for high score
                    percentage >= 0.6f -> Color(0xFFF59E0B)  // amber for decent score
                    else -> Color(0xFFEF4444)                // red for needs practice
                }

                // choose an icon for the result
                val resultIcon = when {
                    percentage >= 0.8f -> Icons.Default.Star
                    percentage >= 0.6f -> Icons.Default.ThumbUp
                    else -> Icons.Default.Refresh
                }

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center,
                    modifier = Modifier.fillMaxSize()
                ) {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .shadow(16.dp, RoundedCornerShape(24.dp)),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        shape = RoundedCornerShape(24.dp)
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.padding(40.dp)
                        ) {
                            // Result icon
                            Icon(
                                imageVector = resultIcon,
                                contentDescription = "Result",
                                tint = resultColor,
                                modifier = Modifier.size(80.dp)
                            )

                            Spacer(modifier = Modifier.height(24.dp))

                            // Title
                            Text(
                                "Quiz Complete!",
                                style = MaterialTheme.typography.headlineLarge.copy(
                                    color = MaterialTheme.colorScheme.primary,
                                    fontWeight = FontWeight.Bold
                                )
                            )

                            Spacer(modifier = Modifier.height(16.dp))

                            // Numeric score display
                            Text(
                                "$score / ${questions.size}",
                                style = MaterialTheme.typography.displaySmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = resultColor
                                )
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            // Percentage display
                            Text(
                                "${(percentage * 100).toInt()}%",
                                style = MaterialTheme.typography.titleLarge.copy(
                                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                                )
                            )

                            Spacer(modifier = Modifier.height(24.dp))

                            // Short message depending on performance
                            Text(
                                when {
                                    percentage >= 0.8f -> "Outstanding! 🎉"
                                    percentage >= 0.6f -> "Great job! 👍"
                                    else -> "Keep practicing! 💪"
                                },
                                style = MaterialTheme.typography.headlineSmall.copy(
                                    color = MaterialTheme.colorScheme.onSurface,
                                    fontWeight = FontWeight.Medium
                                ),
                                textAlign = TextAlign.Center
                            )

                            Spacer(modifier = Modifier.height(32.dp))

                            // Restart button: go back to welcome screen to play again
                            Button(
                                onClick = { screenState = "welcome" },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MaterialTheme.colorScheme.primary
                                ),
                                shape = RoundedCornerShape(16.dp),
                                modifier = Modifier
                                    .fillMaxWidth(0.8f)
                                    .height(56.dp),
                                elevation = ButtonDefaults.buttonElevation(defaultElevation = 8.dp)
                            ) {
                                Icon(Icons.Default.Refresh, contentDescription = "Restart")
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("Try Again", style = MaterialTheme.typography.titleMedium)
                            }
                        }
                    }
                }
            }
        }
    }
}
