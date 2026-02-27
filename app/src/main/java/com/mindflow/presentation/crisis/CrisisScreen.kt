package com.mindflow.presentation.crisis

import android.content.Intent
import android.net.Uri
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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Call
import androidx.compose.material.icons.rounded.KeyboardArrowLeft
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

private data class CrisisHotline(
    val country: String,
    val number: String,
    val description: String,
)

@Composable
fun CrisisScreen(
    onBack: () -> Unit,
) {
    val context = LocalContext.current

    val hotlines = listOf(
        CrisisHotline("United States", "988", "Suicide & Crisis Lifeline"),
        CrisisHotline("United Kingdom", "116 123", "Samaritans"),
        CrisisHotline("Canada", "1-833-456-4566", "Talk Suicide Canada"),
        CrisisHotline("Australia", "13 11 14", "Lifeline"),
        CrisisHotline("Ireland", "116 123", "Samaritans"),
        CrisisHotline("New Zealand", "1737", "Need to talk? (free call/text)"),
        CrisisHotline("India", "9152987821", "AASRA"),
        CrisisHotline("South Africa", "0800 567 567", "Suicide Crisis Helpline"),
        CrisisHotline("Germany", "0800 1110111", "TelefonSeelsorge"),
        CrisisHotline("France", "3114", "National suicide prevention number"),
    )

    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item {
            Row(modifier = Modifier.fillMaxWidth()) {
                IconButton(onClick = onBack) {
                    Icon(Icons.Rounded.KeyboardArrowLeft, contentDescription = "Back")
                }
                Column(modifier = Modifier.padding(start = 6.dp)) {
                    Text("Crisis help", style = MaterialTheme.typography.headlineSmall)
                    Text(
                        "You’re not alone. If you’re in immediate danger, contact local emergency services.",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(top = 4.dp),
                    )
                }
            }
        }

        items(hotlines, key = { it.country + it.number }) { hotline ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                onClick = {
                    val intent = Intent(Intent.ACTION_DIAL).apply {
                        data = Uri.parse("tel:${hotline.number.replace(" ", "")}")
                    }
                    context.startActivity(intent)
                },
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Call,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                    )
                    Column(modifier = Modifier.weight(1f)) {
                        Text(hotline.country, style = MaterialTheme.typography.titleMedium)
                        Text(
                            hotline.description,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(top = 2.dp),
                        )
                        Spacer(Modifier.height(8.dp))
                        Text(hotline.number, style = MaterialTheme.typography.titleLarge)
                    }
                }
            }
        }
    }
}

