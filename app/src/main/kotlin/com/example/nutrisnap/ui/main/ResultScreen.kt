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

/* Screen 2: scan result with calorie ring and macros. */
private data class Item(val name: String, val kcal: Int)
private val detected = listOf(Item("Grilled chicken", 240), Item("Brown rice", 210), Item("Broccoli, tomato, dressing", 162))

@Composable
internal fun CalorieRing(progress: Float, kcal: Int, modifier: Modifier = Modifier) {
    val track = Color(0xFFDDE5DA)
    val arc = MaterialTheme.colorScheme.primary
    Box(modifier.size(112.dp), contentAlignment = Alignment.Center) {
        Canvas(Modifier.fillMaxSize()) {
            val stroke = Stroke(width = 12.dp.toPx(), cap = StrokeCap.Round)
            val inset = stroke.width / 2
            val arcSize = Size(size.width - stroke.width, size.height - stroke.width)
            drawArc(track, 0f, 360f, false, Offset(inset, inset), arcSize, style = stroke)
            drawArc(arc, -90f, 360f * progress, false, Offset(inset, inset), arcSize, style = stroke)
        }
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text("$kcal", fontSize = 26.sp, fontWeight = FontWeight.Medium)
            Text("kcal", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
internal fun MacroCard(label: String, value: String, progress: Float, color: Color, modifier: Modifier = Modifier) {
    Column(
        modifier
            .clip(RoundedCornerShape(16.dp))
            .background(MaterialTheme.colorScheme.surfaceContainer)
            .padding(12.dp),
    ) {
        Text(label, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(value, style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(8.dp))
        LinearProgressIndicator(
            progress = { progress }, color = color,
            trackColor = MaterialTheme.colorScheme.outlineVariant,
            modifier = Modifier.fillMaxWidth().height(4.dp).clip(CircleShape),
        )
    }
}

// ───────────── 2. Result ─────────────

@Composable
fun ResultScreen(onBack: () -> Unit, onSave: () -> Unit) {
    Column(Modifier.fillMaxSize()) {
        Box(Modifier.fillMaxWidth().height(200.dp).background(Color(0xFF1F2B23)), contentAlignment = Alignment.Center) {
            PlateIllustration(150)
            IconButton(onClick = onBack, Modifier.align(Alignment.TopStart).padding(4.dp)) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back", tint = Color.White)
            }
        }
        Column(
            Modifier
                .weight(1f).offset(y = (-28).dp)
                .clip(RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp))
                .background(MaterialTheme.colorScheme.background)
                .padding(horizontal = 20.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Box(Modifier.align(Alignment.CenterHorizontally).size(32.dp, 4.dp).clip(CircleShape).background(MaterialTheme.colorScheme.outline))
            Column {
                AssistChip(
                    onClick = {}, label = { Text("94% match") },
                    colors = AssistChipDefaults.assistChipColors(
                        containerColor = MaterialTheme.colorScheme.tertiaryContainer,
                        labelColor = MaterialTheme.colorScheme.onTertiaryContainer,
                    ),
                    border = null,
                )
                Text("Grilled chicken rice bowl", style = MaterialTheme.typography.headlineSmall)
            }
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(20.dp)) {
                CalorieRing(progress = 0.28f, kcal = 612)
                Text(
                    "Estimated, ±10%.\nAbout 28% of today's 2,200 kcal goal.",
                    style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                MacroCard("Protein", "42 g", .70f, MaterialTheme.colorScheme.primary, Modifier.weight(1f))
                MacroCard("Carbs", "58 g", .55f, MaterialTheme.colorScheme.tertiary, Modifier.weight(1f))
                MacroCard("Fat", "21 g", .35f, Color(0xFF6B5D3E), Modifier.weight(1f))
            }
            Column {
                detected.forEach {
                    ListItem(
                        headlineContent = { Text(it.name) },
                        trailingContent = { Text("${it.kcal} kcal", color = MaterialTheme.colorScheme.onSurfaceVariant) },
                        colors = ListItemDefaults.colors(containerColor = Color.Transparent),
                    )
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                }
            }
            Spacer(Modifier.weight(1f))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.padding(bottom = 8.dp)) {
                OutlinedButton(onClick = {}, Modifier.weight(1f).heightIn(min = 48.dp)) { Text("Edit items") }
                Button(onClick = onSave, Modifier.weight(1.4f).heightIn(min = 48.dp)) { Text("Add to meals") }
            }
        }
    }
}
