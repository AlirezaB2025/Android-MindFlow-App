package com.mindflow.presentation.mood

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.SentimentDissatisfied
import androidx.compose.material.icons.rounded.SentimentNeutral
import androidx.compose.material.icons.rounded.SentimentSatisfied
import androidx.compose.material.icons.rounded.SentimentVeryDissatisfied
import androidx.compose.material.icons.rounded.SentimentVerySatisfied
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.mindflow.domain.model.MoodLevel

@Composable
fun MoodScreen(
    onOpenInsights: () -> Unit,
    viewModel: MoodViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsState()

    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Column {
                    Text("How are you feeling today?", style = MaterialTheme.typography.headlineSmall)
                    Text(
                        "One check-in per day.",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(top = 4.dp),
                    )
                }
                TextButton(onClick = onOpenInsights) {
                    Text("Insights")
                }
            }
        }

        item {
            if (state.alreadyLoggedToday) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Today’s mood is already logged.", style = MaterialTheme.typography.titleMedium)
                        Spacer(Modifier.height(10.dp))
                        Text(
                            text = state.todayLog?.mood?.label.orEmpty(),
                            style = MaterialTheme.typography.headlineSmall,
                        )
                        if (!state.todayLog?.note.isNullOrBlank()) {
                            Spacer(Modifier.height(6.dp))
                            Text(
                                text = state.todayLog?.note.orEmpty(),
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    }
                }
            } else {
                MoodPicker(
                    selected = state.selectedMood,
                    onSelect = viewModel::selectMood,
                )
            }
        }

        if (!state.alreadyLoggedToday) {
            item {
                OutlinedTextField(
                    modifier = Modifier.fillMaxWidth(),
                    value = state.note,
                    onValueChange = viewModel::onNoteChange,
                    label = { Text("Optional note") },
                    minLines = 3,
                    keyboardOptions = KeyboardOptions(
                        capitalization = KeyboardCapitalization.Sentences,
                        imeAction = ImeAction.Done,
                    ),
                )
            }

            if (state.errorMessage != null) {
                item {
                    Text(
                        text = state.errorMessage.orEmpty(),
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodyMedium,
                    )
                }
            }

            item {
                Button(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = viewModel::logMood,
                    enabled = state.canSubmit,
                ) {
                    Text(if (state.isLoading) "Saving…" else "Save mood")
                }
            }
        }

        item {
            AnimatedVisibility(
                visible = state.showConfirmation,
                enter = fadeIn(),
                exit = fadeOut(),
            ) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.CheckCircle,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(28.dp),
                        )
                        Column {
                            Text("Saved", style = MaterialTheme.typography.titleMedium)
                            Text(
                                "Thanks for checking in today.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun MoodPicker(
    selected: MoodLevel?,
    onSelect: (MoodLevel) -> Unit,
) {
    val items = listOf(
        MoodLevel.Awful to MoodVisual(Icons.Rounded.SentimentVeryDissatisfied, Color(0xFFEF5350)),
        MoodLevel.Sad to MoodVisual(Icons.Rounded.SentimentDissatisfied, Color(0xFFFFA726)),
        MoodLevel.Neutral to MoodVisual(Icons.Rounded.SentimentNeutral, Color(0xFFB0BEC5)),
        MoodLevel.Good to MoodVisual(Icons.Rounded.SentimentSatisfied, Color(0xFF66BB6A)),
        MoodLevel.Happy to MoodVisual(Icons.Rounded.SentimentVerySatisfied, Color(0xFF42A5F5)),
    )

    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        items.chunked(2).forEach { row ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                row.forEach { (level, visual) ->
                    val isSelected = level == selected
                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .selectable(
                                selected = isSelected,
                                onClick = { onSelect(level) },
                            ),
                        colors = CardDefaults.cardColors(
                            containerColor = if (isSelected) visual.tint.copy(alpha = 0.18f)
                            else MaterialTheme.colorScheme.surface,
                        ),
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            Icon(
                                imageVector = visual.icon,
                                contentDescription = null,
                                tint = visual.tint,
                            )
                            Text(level.label, style = MaterialTheme.typography.titleMedium)
                        }
                    }
                }

                if (row.size == 1) Spacer(Modifier.weight(1f))
            }
        }
    }
}

private data class MoodVisual(
    val icon: ImageVector,
    val tint: Color,
)

