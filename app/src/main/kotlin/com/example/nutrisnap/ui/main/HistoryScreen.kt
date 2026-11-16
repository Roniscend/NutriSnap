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

/* Screen 3: meal history. Sample data below; replace with Room/ViewModel data. */
private data class Meal(val section: String, val name: String, val time: String, val kcal: Int, val color: Color)

private val meals = listOf(
    Meal("Breakfast", "Oats with banana", "8:10", 340, Color(0xFFD9B26F)),
    Meal("Lunch", "Grilled chicken rice bowl", "13:05", 612, Color(0xFF7FB08A)),
    Meal("Snack", "Greek yogurt and nuts", "16:30", 150, Color(0xFFE8E1C8)),
    Meal("Dinner", "Paneer wrap", "20:00", 738, Color(0xFFC98A4B)),
)

// ───────────── 3. History ─────────────

@Composable
fun HistoryScreen() {
    var selected by remember { mutableIntStateOf(16) }
    Column(Modifier.fillMaxSize()) {
        TopAppBar(
            title = { Text("Meal history") },
            actions = { IconButton(onClick = {}) { Icon(Icons.Outlined.CalendarMonth, "Calendar") } },
            colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background),
        )
        Row(Modifier.fillMaxWidth().padding(horizontal = 12.dp)) {
            "MTWTFSS".forEachIndexed { i, letter ->
                val day = 10 + i
                Column(Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("$letter", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Spacer(Modifier.height(4.dp))
                    val on = day == selected
                    Box(
                        Modifier.size(40.dp).clip(CircleShape)
                            .background(if (on) MaterialTheme.colorScheme.primary else Color.Transparent),
                        contentAlignment = Alignment.Center,
                    ) {
                        TextButton(onClick = { selected = day }, contentPadding = PaddingValues(0.dp), modifier = Modifier.fillMaxSize()) {
                            Text("$day", color = if (on) Color.White else MaterialTheme.colorScheme.onSurface)
                        }
                    }
                }
            }
        }
        // Daily summary
        Card(
            Modifier.fillMaxWidth().padding(16.dp),
            shape = RoundedCornerShape(28.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer, contentColor = MaterialTheme.colorScheme.onPrimaryContainer),
        ) {
            Column(Modifier.padding(20.dp)) {
                Text("Today", style = MaterialTheme.typography.labelLarge)
                Row(verticalAlignment = Alignment.Bottom) {
                    Text("1,840", fontSize = 32.sp, fontWeight = FontWeight.Medium)
                    Text(" of 2,200 kcal", Modifier.padding(bottom = 6.dp), style = MaterialTheme.typography.bodyMedium)
                }
                Spacer(Modifier.height(12.dp))
                LinearProgressIndicator(
                    progress = { 1840f / 2200f },
                    color = MaterialTheme.colorScheme.onPrimaryContainer, trackColor = Color(0xFF8FCFA0),
                    modifier = Modifier.fillMaxWidth().height(8.dp).clip(CircleShape),
                )
            }
        }
        LazyColumn(Modifier.weight(1f)) {
            items(meals) { m ->
                Text(m.section, Modifier.padding(start = 16.dp, top = 12.dp, bottom = 4.dp),
                    style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
                ListItem(
                    leadingContent = { Box(Modifier.size(56.dp).clip(RoundedCornerShape(16.dp)).background(m.color)) },
                    headlineContent = { Text(m.name) },
                    supportingContent = { Text(m.time) },
                    trailingContent = { Text("${m.kcal} kcal", style = MaterialTheme.typography.labelLarge) },
                    colors = ListItemDefaults.colors(containerColor = Color.Transparent),
                )
            }
        }
    }
}
