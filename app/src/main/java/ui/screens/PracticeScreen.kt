
package com.example.academicwrite.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.academicwrite.data.local.entity.ActivityEntity
import com.example.academicwrite.viewmodel.ActivityViewModel

private data class PracticeQuestion(
    val topic: String,
    val question: String,
    val options: List<String>,
    val correctAnswer: Int,
    val explanation: String
)

private val practiceQuestions = listOf(
    PracticeQuestion(
        topic = "Essay Structure",
        question = "Which section of an academic essay usually presents the main argument?",
        options = listOf(
            "Reference list",
            "Introduction",
            "Appendix",
            "Acknowledgements"
        ),
        correctAnswer = 1,
        explanation = "The introduction introduces the topic, provides context and presents the main argument or thesis statement."
    ),
    PracticeQuestion(
        topic = "Academic Language",
        question = "Which sentence is most suitable for formal academic writing?",
        options = listOf(
            "This result is really cool.",
            "A lot of people think this is true.",
            "The findings suggest a significant relationship.",
            "The research was kind of interesting."
        ),
        correctAnswer = 2,
        explanation = "Academic writing uses precise, formal and objective language. The third option is the most appropriate."
    ),
    PracticeQuestion(
        topic = "Paragraph Development",
        question = "What is the main purpose of supporting evidence in a body paragraph?",
        options = listOf(
            "To make the paragraph longer",
            "To support and explain the main point",
            "To introduce an unrelated topic",
            "To repeat the essay title"
        ),
        correctAnswer = 1,
        explanation = "Supporting evidence helps explain and justify the paragraph's main point using relevant examples, research or facts."
    )
)

@Composable
fun PracticeScreen(activityViewModel: ActivityViewModel) {

    var currentQuestionIndex by remember {
        mutableIntStateOf(0)
    }

    var selectedAnswer by remember {
        mutableIntStateOf(-1)
    }

    var score by remember {
        mutableIntStateOf(0)
    }

    // Prevent the same quiz attempt from being saved twice
    var hasSavedResult by remember {
        mutableStateOf(false)
    }

    val totalQuestions = practiceQuestions.size
    val isCompleted = currentQuestionIndex >= totalQuestions

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {

        Text(
            text = "Practice",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "Test your academic writing knowledge with short activities.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        if (!isCompleted) {

            val question = practiceQuestions[currentQuestionIndex]

            Text(
                text = "Academic Writing Quiz",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Question ${currentQuestionIndex + 1} of $totalQuestions",
                    style = MaterialTheme.typography.labelLarge
                )

                Text(
                    text = "Score: $score",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            LinearProgressIndicator(
                progress = {
                    (currentQuestionIndex + 1).toFloat() / totalQuestions
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
            )

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = question.topic,
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = question.question,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Text(
                text = "Choose your answer",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            question.options.forEachIndexed { index, option ->

                OutlinedButton(
                    onClick = {
                        if (selectedAnswer == -1) {
                            selectedAnswer = index

                            if (index == question.correctAnswer) {
                                score++
                            }
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = selectedAnswer == -1
                ) {
                    Text(
                        text = "${'A' + index}. $option",
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }

            if (selectedAnswer != -1) {

                val isCorrect =
                    selectedAnswer == question.correctAnswer

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = if (isCorrect) {
                            MaterialTheme.colorScheme.primaryContainer
                        } else {
                            MaterialTheme.colorScheme.errorContainer
                        }
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {

                        Text(
                            text = if (isCorrect) {
                                "Correct answer!"
                            } else {
                                "Not quite. Try to remember this explanation."
                            },
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = "Correct answer: ${question.options[question.correctAnswer]}"
                        )

                        Text(
                            text = question.explanation,
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }

                Button(
                    onClick = {
                        if (currentQuestionIndex == totalQuestions - 1) {

                            // Save the quiz result to Room
                            if (!hasSavedResult) {
                                activityViewModel.insertActivity(
                                    ActivityEntity(
                                        activityName = "Academic Writing Quiz",
                                        score = score,
                                        totalQuestions = totalQuestions
                                    )
                                )

                                hasSavedResult = true
                            }
                        }

                        currentQuestionIndex++
                        selectedAnswer = -1
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        if (currentQuestionIndex == totalQuestions - 1) {
                            "View Results"
                        } else {
                            "Next Question"
                        }
                    )
                }
            }

        } else {

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            ) {
                Column(
                    modifier = Modifier.padding(22.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {

                    Text(
                        text = "Quiz Completed!",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = "$score / $totalQuestions",
                        style = MaterialTheme.typography.displaySmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )

                    Text(
                        text = "You answered $score out of $totalQuestions questions correctly."
                    )

                    Text(
                        text = when (score) {
                            totalQuestions -> "Excellent work! You answered every question correctly."
                            0 -> "Keep practising. Review the explanations and try again."
                            else -> "Good effort! Review the explanations to strengthen your knowledge."
                        }
                    )

                    Text(
                        text = "Your result has been saved.",
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Button(
                onClick = {
                    currentQuestionIndex = 0
                    selectedAnswer = -1
                    score = 0
                    hasSavedResult = false
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Try Again")
            }
        }

        Spacer(modifier = Modifier.height(8.dp))
    }
}


