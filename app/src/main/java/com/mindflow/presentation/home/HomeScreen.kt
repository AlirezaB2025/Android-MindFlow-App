package com.mindflow.presentation.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.TextButton
import androidx.compose.ui.Alignment
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.SelfImprovement

@Composable
fun HomeScreen(
    onLogMood: () -> Unit,
    onOpenJournal: () -> Unit,
    onOpenBreathe: () -> Unit,
    viewModel: HomeViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsState()

    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        item {
            Text(
                text = if (state.name.isBlank()) "Hello" else "Hello, ${state.name}",
                style = MaterialTheme.typography.headlineMedium,
            )
            Text(
                text = state.dateLabel,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(top = 4.dp),
            )
        }

        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Today’s mood", style = MaterialTheme.typography.titleMedium)
                    Spacer(Modifier.padding(top = 6.dp))
                    if (state.todayMoodLabel == null) {
                        Text(
                            "No mood logged yet.",
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                        Spacer(Modifier.padding(top = 10.dp))
                        OutlinedButton(onClick = onLogMood) { Text("Log mood") }
                    } else {
                        Text(state.todayMoodLabel!!, style = MaterialTheme.typography.headlineSmall)
                        if (!state.todayMoodNote.isNullOrBlank()) {
                            Spacer(Modifier.padding(top = 6.dp))
                            Text(
                                state.todayMoodNote.orEmpty(),
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    }
                }
            }
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                QuickActionCard(
                    title = "Log Mood",
                    icon = { Icon(Icons.Rounded.Favorite, contentDescription = null) },
                    onClick = onLogMood,
                    modifier = Modifier.weight(1f),
                )
                QuickActionCard(
                    title = "Journal",
                    icon = { Icon(Icons.Rounded.MenuBook, contentDescription = null) },
                    onClick = onOpenJournal,
                    modifier = Modifier.weight(1f),
                )
                QuickActionCard(
                    title = "Breathe",
                    icon = { Icon(Icons.Rounded.SelfImprovement, contentDescription = null) },
                    onClick = onOpenBreathe,
                    modifier = Modifier.weight(1f),
                )
            }
        }

        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Daily affirmation", style = MaterialTheme.typography.titleMedium)
                    Spacer(Modifier.padding(top = 10.dp))
                    Text(
                        text = state.dailyAffirmation,
                        style = MaterialTheme.typography.bodyLarge,
                    )
                }
            }
        }

        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Current streak", style = MaterialTheme.typography.titleMedium)
                    Spacer(Modifier.padding(top = 8.dp))
                    Text(
                        text = "${state.streakCount} day${if (state.streakCount == 1) "" else "s"}",
                        style = MaterialTheme.typography.headlineSmall,
                    )
                    Text(
                        "Build it gently—one check-in at a time.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(top = 4.dp),
                    )
                }
            }
        }
    }
}

@Composable
private fun QuickActionCard(
    title: String,
    icon: @Composable () -> Unit,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier,
        tonalElevation = 2.dp,
        shape = MaterialTheme.shapes.large,
        onClick = onClick,
        color = MaterialTheme.colorScheme.surface,
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            horizontalAlignment = Alignment.Start,
        ) {
            icon()
            Text(title, style = MaterialTheme.typography.titleSmall)
        }
    }
}

