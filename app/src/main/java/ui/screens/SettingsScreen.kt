package com.example.academicwrite.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.academicwrite.viewmodel.SettingsViewModel

@Composable
fun SettingsScreen(
    viewModel: SettingsViewModel
) {
    val soundEnabled by viewModel.soundEnabled.collectAsState()
    val difficulty by viewModel.difficulty.collectAsState()
    val largeText by viewModel.largeText.collectAsState()

    var showAboutDialog by remember { mutableStateOf(false) }
    var showPrivacyDialog by remember { mutableStateOf(false) }
    var showClearDialog by remember { mutableStateOf(false) }

    Scaffold { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Text(
                    text = "Settings",
                    style = MaterialTheme.typography.headlineMedium
                )
            }

            item {
                SettingsCard(title = "Sound") {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Sound Effects",
                                style = MaterialTheme.typography.titleMedium
                            )
                            Text(
                                text = "Enable or disable sound effects",
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }

                        Switch(
                            checked = soundEnabled,
                            onCheckedChange = {
                                viewModel.updateSoundEnabled(it)
                            }
                        )
                    }
                }
            }

            item {
                SettingsCard(title = "Learning Difficulty") {
                    Text(
                        text = "Choose your preferred learning level",
                        style = MaterialTheme.typography.bodyMedium
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    val levels = listOf(
                        "Beginner",
                        "Intermediate",
                        "Advanced"
                    )

                    levels.forEach { level ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(
                                selected = difficulty == level,
                                onClick = {
                                    viewModel.updateDifficulty(level)
                                }
                            )

                            Text(
                                text = level,
                                modifier = Modifier
                                    .weight(1f)
                                    .padding(start = 8.dp)
                            )
                        }
                    }
                }
            }

            item {
                SettingsCard(title = "Accessibility") {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Large Text",
                                style = MaterialTheme.typography.titleMedium
                            )
                            Text(
                                text = "Enable the large text preference",
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }

                        Switch(
                            checked = largeText,
                            onCheckedChange = {
                                viewModel.updateLargeText(it)
                            }
                        )
                    }
                }
            }

            item {
                SettingsCard(title = "Information") {
                    TextButton(
                        onClick = { showAboutDialog = true }
                    ) {
                        Text("About AcademicWrite")
                    }

                    TextButton(
                        onClick = { showPrivacyDialog = true }
                    ) {
                        Text("Privacy Information")
                    }
                }
            }

            item {
                SettingsCard(title = "Learning Records") {
                    Text(
                        text = "Manage your learning records.",
                        style = MaterialTheme.typography.bodyMedium
                    )

                    TextButton(
                        onClick = { showClearDialog = true }
                    ) {
                        Text("Clear Learning Records")
                    }
                }
            }
        }
    }

    if (showAboutDialog) {
        AlertDialog(
            onDismissRequest = {
                showAboutDialog = false
            },
            title = {
                Text("About AcademicWrite")
            },
            text = {
                Text(
                    "AcademicWrite is an educational application " +
                            "designed to help university students improve " +
                            "their academic writing skills."
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        showAboutDialog = false
                    }
                ) {
                    Text("OK")
                }
            }
        )
    }

    if (showPrivacyDialog) {
        AlertDialog(
            onDismissRequest = {
                showPrivacyDialog = false
            },
            title = {
                Text("Privacy Information")
            },
            text = {
                Text(
                    "AcademicWrite stores learning records locally " +
                            "using Room Database and saves application " +
                            "preferences using DataStore."
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        showPrivacyDialog = false
                    }
                ) {
                    Text("OK")
                }
            }
        )
    }

    if (showClearDialog) {
        AlertDialog(
            onDismissRequest = {
                showClearDialog = false
            },
            title = {
                Text("Clear Learning Records")
            },
            text = {
                Text(
                    "This feature is not connected to the database yet. " +
                            "Your learning records will not be deleted."
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        showClearDialog = false
                    }
                ) {
                    Text("OK")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        showClearDialog = false
                    }
                ) {
                    Text("Cancel")
                }
            }
        )
    }
}

@Composable
fun SettingsCard(
    title: String,
    content: @Composable () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge
            )

            content()
        }
    }
}


