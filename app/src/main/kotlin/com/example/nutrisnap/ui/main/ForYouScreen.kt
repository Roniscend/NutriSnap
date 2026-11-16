package com.example.nutrisnap

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/* Screen 4: personalized meal suggestions. */
private data class Suggestion(val title: String, val minutes: Int, val kcal: Int, val protein: Int, val color: Color)

private val suggestions = listOf(
    Suggestion("Lentil and spinach soup", 25, 320, 22, Color(0xFFB9D6BF)),
    Suggestion("Egg bhurji with multigrain toast", 15, 350, 24, Color(0xFFEBC99A)),
)

// ───────────── 4. For you ─────────────

@Composable
fun ForYouScreen() {
    val filters = listOf("High protein", "Balanced", "Low carb")
    var selected by remember { mutableStateOf(filters.first()) }
    Column(Modifier.fillMaxSize()) {
        TopAppBar(
            title = { Text("For you") },
            actions = { IconButton(onClick = {}) { Icon(Icons.Outlined.Tune, "Preferences") } },
            colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background),
        )
        Row(Modifier.padding(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            filters.forEach { f ->
                FilterChip(selected = selected == f, onClick = { selected = f }, label = { Text(f) }, modifier = Modifier.heightIn(min = 44.dp))
            }
        }
        Card(
            Modifier.fillMaxWidth().padding(16.dp), shape = RoundedCornerShape(28.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer, contentColor = MaterialTheme.colorScheme.onTertiaryContainer),
        ) {
            Column(Modifier.padding(horizontal = 20.dp, vertical = 16.dp)) {
                Text("Dinner ideas for", style = MaterialTheme.typography.labelLarge)
                Text("360 kcal left", fontSize = 28.sp, fontWeight = FontWeight.Medium)
            }
        }
        LazyColumn(Modifier.weight(1f), contentPadding = PaddingValues(horizontal = 16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(suggestions) { s -> SuggestionCard(s) }
        }
    }
}

@Composable
private fun SuggestionCard(s: Suggestion) {
    Card(shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)) {
        Box(Modifier.fillMaxWidth().height(84.dp).background(s.color))
        Column(Modifier.padding(horizontal = 16.dp, vertical = 14.dp)) {
            Text(s.title, style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("${s.minutes} min", "${s.kcal} kcal", "${s.protein} g protein").forEach { label ->
                    Text(
                        label, style = MaterialTheme.typography.labelMedium,
                        modifier = Modifier
                            .border(BorderStroke(1.dp, MaterialTheme.colorScheme.outline), RoundedCornerShape(8.dp))
                            .padding(horizontal = 10.dp, vertical = 6.dp),
                    )
                }
            }
            Spacer(Modifier.height(12.dp))
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilledTonalButton(onClick = {}, Modifier.weight(1f).heightIn(min = 48.dp)) { Text("Log this meal") }
                IconButton(onClick = {}) { Icon(Icons.Outlined.BookmarkBorder, "Save") }
            }
        }
    }
}
