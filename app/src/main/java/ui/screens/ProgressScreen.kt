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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.academicwrite.data.local.entity.ActivityEntity
import com.example.academicwrite.data.local.entity.CourseEntity
import com.example.academicwrite.viewmodel.ActivityViewModel
import com.example.academicwrite.viewmodel.CourseViewModel

@Composable
fun ProgressScreen(
    courseViewModel: CourseViewModel,
    activityViewModel: ActivityViewModel
) {

    // Observe Room course data
    val courses by courseViewModel.courses.collectAsState()

    // Observe Room activity data
    val activities by activityViewModel.activities.collectAsState()
    val activityCount by activityViewModel.activityCount.collectAsState()
    val totalScore by activityViewModel.totalScore.collectAsState()
    val totalQuestions by activityViewModel.totalQuestions.collectAsState()

    // Initialize courses if the database is empty
    LaunchedEffect(Unit) {
        courseViewModel.initializeCoursesIfEmpty()
    }

    // Calculate statistics
    val completedCourses = courses.count { it.isCompleted }

    val overallProgress = if (courses.isNotEmpty()) {
        courses.map { it.progress }.average().toInt()
    } else {
        0
    }

    val accuracy = if (totalQuestions != null && totalQuestions!! > 0) {
        ((totalScore ?: 0).toFloat() / totalQuestions!! * 100).toInt()
    } else {
        0
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {

        // Page heading
        Column(
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = "Your Progress",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "Track your academic writing development.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        // Learning overview
        Text(
            text = "Learning Overview",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            StatisticCard(
                title = "Courses",
                value = "$completedCourses/${courses.size}",
                description = "Completed",
                modifier = Modifier.weight(1f)
            )

            StatisticCard(
                title = "Activities",
                value = activityCount.toString(),
                description = "Completed",
                modifier = Modifier.weight(1f)
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            StatisticCard(
                title = "Accuracy",
                value = "$accuracy%",
                description = "Practice score",
                modifier = Modifier.weight(1f)
            )

            StatisticCard(
                title = "Overall",
                value = "$overallProgress%",
                description = "Learning progress",
                modifier = Modifier.weight(1f)
            )
        }

        // Course completion
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer
            )
        ) {
            Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "Course Completion",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Completed courses")

                    Text(
                        text = "$completedCourses / ${courses.size}",
                        fontWeight = FontWeight.Bold
                    )
                }

                LinearProgressIndicator(
                    progress = {
                        if (courses.isNotEmpty()) {
                            completedCourses.toFloat() / courses.size
                        } else {
                            0f
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                )

                Text(
                    text = "Continue learning to complete your remaining courses.",
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }

        // Writing skills
        Text(
            text = "Writing Skills",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )

        courses.forEach { course ->
            SkillProgressCard(skill = course)
        }

        // Recent activity
        Text(
            text = "Recent Activity",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )

        if (activities.isEmpty()) {
            Text(
                text = "No learning activities yet. Complete a practice activity to see your records here.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        } else {
            activities.take(5).forEach { activity ->
                ActivityCard(activity = activity)
            }
        }

        Spacer(modifier = Modifier.height(8.dp))
    }
}

@Composable
private fun StatisticCard(
    title: String,
    value: String,
    description: String,
    modifier: Modifier = Modifier
) {

    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Text(
                text = value,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )

            Text(
                text = description,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun SkillProgressCard(
    skill: CourseEntity
) {

    val progressValue = skill.progress.coerceIn(0, 100)

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = skill.title,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f)
                )

                Text(
                    text = "$progressValue%",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            LinearProgressIndicator(
                progress = { progressValue / 100f },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(7.dp)
            )
        }
    }
}

@Composable
private fun ActivityCard(
    activity: ActivityEntity
) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {

            Text(
                text = activity.activityName,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "Score: ${activity.score} / ${activity.totalQuestions}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
