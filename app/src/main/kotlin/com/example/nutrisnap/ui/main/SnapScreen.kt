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

/* Screen 1: camera viewfinder. */
@Composable
internal fun PlateIllustration(size: Int) {
    Canvas(Modifier.size(size.dp)) {
        val s = this.size.minDimension
        drawCircle(Color(0xFF3C4A3F), radius = s / 2)
        drawCircle(Color(0xFFF1E8D3), radius = s * 0.36f)
        drawOval(Color(0xFFC98A4B), topLeft = Offset(s * 0.28f, s * 0.32f), size = Size(s * 0.26f, s * 0.30f))
        drawCircle(Color(0xFF4E9A5F), radius = s * 0.09f, center = Offset(s * 0.64f, s * 0.38f))
        drawCircle(Color(0xFFD6533F), radius = s * 0.075f, center = Offset(s * 0.62f, s * 0.62f))
    }
}

// ───────────── 1. Snap ─────────────

@Composable
fun SnapScreen(onCapture: () -> Unit) {
    Box(Modifier.fillMaxSize().background(Color(0xFF1F2B23))) {
        // Top bar
        Row(Modifier.fillMaxWidth().padding(start = 16.dp, end = 4.dp).height(64.dp), verticalAlignment = Alignment.CenterVertically) {
            Text("NutriSnap", color = Color.White, style = MaterialTheme.typography.titleLarge, modifier = Modifier.weight(1f))
            IconButton(onClick = {}) { Icon(Icons.Outlined.FlashOn, "Flash", tint = Color.White) }
        }
        // Viewfinder
        Column(Modifier.align(Alignment.Center), horizontalAlignment = Alignment.CenterHorizontally) {
            Box(contentAlignment = Alignment.Center) {
                PlateIllustration(220)
                Box(Modifier.size(300.dp).border(3.dp, Color.White.copy(alpha = .7f), RoundedCornerShape(32.dp)))
            }
            Spacer(Modifier.height(24.dp))
            Text("Center your meal in the frame", color = Color.White, style = MaterialTheme.typography.bodyMedium)
        }
        // Controls
        Row(
            Modifier.align(Alignment.BottomCenter).fillMaxWidth().padding(bottom = 24.dp),
            horizontalArrangement = Arrangement.SpaceAround, verticalAlignment = Alignment.CenterVertically,
        ) {
            FilledTonalIconButton(onClick = {}, modifier = Modifier.size(56.dp), shape = RoundedCornerShape(16.dp)) {
                Icon(Icons.Outlined.Image, "Gallery")
            }
            Box(
                Modifier.size(80.dp).clip(CircleShape).border(4.dp, Color.White, CircleShape).padding(6.dp)
                    .clip(CircleShape).background(MaterialTheme.colorScheme.primaryContainer),
            ) {
                IconButton(onClick = onCapture, modifier = Modifier.fillMaxSize()) {}
            }
            FilledTonalIconButton(onClick = {}, modifier = Modifier.size(56.dp), shape = RoundedCornerShape(16.dp)) {
                Icon(Icons.Outlined.QrCodeScanner, "Scan barcode")
            }
        }
    }
}
