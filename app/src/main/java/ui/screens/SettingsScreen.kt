
package com.example.academicwrite.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun SettingsScreen() {

    var soundEnabled by remember { mutableStateOf(true) }
    var difficulty by remember { mutableStateOf("Beginner") }
    var largeText by remember { mutableStateOf(false) }
    var showClearDialog by remember { mutableStateOf(false) }
    var showAboutDialog by remember { mutableStateOf(false) }
    var showPrivacyDialog by remember { mutableStateOf(false) }

    Scaffold { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {

            Text(
                text = "Settings",
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Customise your learning experience.",
                style = MaterialTheme.typography.bodyMedium
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Sound settings
            SettingsCard(title = "Sound Effects") {

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Enable sound effects")
                        Text(
                            text = "Control sounds in learning activities.",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }

                    Switch(
                        checked = soundEnabled,
                        onCheckedChange = {
                            soundEnabled = it
                        }
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Learning difficulty
            SettingsCard(title = "Learning Difficulty") {

                Text(
                    text = "Choose your preferred learning level.",
                    style = MaterialTheme.typography.bodyMedium
                )

                Spacer(modifier = Modifier.height(8.dp))

                listOf(
                    "Beginner",
                    "Intermediate",
                    "Advanced"
                ).forEach { level ->

                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = difficulty == level,
                            onClick = {
                                difficulty = level
                            }
                        )

                        Text(level)
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Text display settings
            SettingsCard(title = "Display Preferences") {

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Large text")
                        Text(
                            text = "Use larger text for easier reading.",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }

                    Switch(
                        checked = largeText,
                        onCheckedChange = {
                            largeText = it
                        }
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // About section
            SettingsCard(title = "About") {

                TextButton(
                    onClick = {
                        showAboutDialog = true
                    }
                ) {
                    Text("About AcademicWrite")
                }

                TextButton(
                    onClick = {
                        showPrivacyDialog = true
                    }
                ) {
                    Text("Privacy & Data")
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Data management
            SettingsCard(title = "Data Management") {

                Text(
                    text = "Manage your local learning records.",
                    style = MaterialTheme.typography.bodyMedium
                )

                TextButton(
                    onClick = {
                        showClearDialog = true
                    }
                ) {
                    Text("Clear Learning Records")
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "AcademicWrite Version 1.0",
                style = MaterialTheme.typography.bodySmall
            )
        }
    }

    // Clear records confirmation
    if (showClearDialog) {
        AlertDialog(
            onDismissRequest = {
                showClearDialog = false
            },
            title = {
                Text("Clear Learning Records?")
            },
            text = {
                Text(
                    "This is a demonstration screen. " +
                            "No database records will be deleted yet."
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

    // About dialog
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
                            "designed to help university students develop " +
                            "academic writing skills."
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        showAboutDialog = false
                    }
                ) {
                    Text("Close")
                }
            }
        )
    }

    // Privacy dialog
    if (showPrivacyDialog) {
        AlertDialog(
            onDismissRequest = {
                showPrivacyDialog = false
            },
            title = {
                Text("Privacy & Data")
            },
            text = {
                Text(
                    "Your learning preferences are currently stored " +
                            "temporarily while the application is running. " +
                            "Persistent local storage will be implemented later."
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        showPrivacyDialog = false
                    }
                ) {
                    Text("Close")
                }
            }
        )
    }
}

@Composable
private fun SettingsCard(
    title: String,
    content: @Composable () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(12.dp))

            content()
        }
    }
}
