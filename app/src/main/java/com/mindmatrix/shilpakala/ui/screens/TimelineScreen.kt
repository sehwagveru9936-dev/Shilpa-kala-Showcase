package com.mindmatrix.shilpakala.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

data class TimelinePhase(
    val title: String,
    val description: String,
    val status: String // e.g. "Completed", "In Progress", "Pending"
)

val timelinePhases = listOf(
    TimelinePhase("Raw Stone Selection", "Choosing the perfect sandstone block with no fissures.", "Completed"),
    TimelinePhase("Rough Outlining", "Chipping away excess material to form the basic silhouette.", "Completed"),
    TimelinePhase("Primary Detailing", "Carving the main features and structural elements.", "In Progress"),
    TimelinePhase("Fine Detailing", "Intricate carving of ornaments and expressions.", "Pending"),
    TimelinePhase("Polishing & Finishing", "Smoothing the surface and adding final touches.", "Pending")
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TimelineScreen(onBackClick: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Work-in-Progress") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(horizontal = 24.dp, vertical = 16.dp)
        ) {
            item {
                Text(
                    text = "The Crafting Journey",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 24.dp)
                )
            }
            itemsIndexed(timelinePhases) { index, phase ->
                TimelineItem(
                    phase = phase,
                    isLast = index == timelinePhases.size - 1
                )
            }
        }
    }
}

@Composable
fun TimelineItem(phase: TimelinePhase, isLast: Boolean) {
    val primaryColor = MaterialTheme.colorScheme.primary
    val isCompleted = phase.status == "Completed"
    val isInProgress = phase.status == "In Progress"
    val dotColor = if (isCompleted || isInProgress) primaryColor else Color.LightGray

    Row(modifier = Modifier.fillMaxWidth()) {
        // Timeline Line and Dot
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.width(24.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(16.dp)
                    .clip(CircleShape)
                    .background(dotColor)
            )
            if (!isLast) {
                Canvas(modifier = Modifier.width(2.dp).height(80.dp).padding(vertical = 4.dp)) {
                    val pathEffect = if (!isCompleted) PathEffect.dashPathEffect(floatArrayOf(10f, 10f), 0f) else null
                    drawLine(
                        color = dotColor,
                        start = Offset(x = size.width / 2, y = 0f),
                        end = Offset(x = size.width / 2, y = size.height),
                        strokeWidth = 4f,
                        pathEffect = pathEffect
                    )
                }
            }
        }

        Spacer(modifier = Modifier.width(16.dp))

        // Content
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = if (isLast) 0.dp else 24.dp),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = phase.title,
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = phase.status,
                        style = MaterialTheme.typography.labelMedium,
                        color = if (isInProgress) primaryColor else Color.Gray
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = phase.description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                )
            }
        }
    }
}
