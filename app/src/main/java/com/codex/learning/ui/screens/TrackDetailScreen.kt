package com.codex.learning.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.codex.learning.data.ContentRepository
import com.codex.learning.data.Lesson

enum class LessonStatus {
    COMPLETED,
    IN_PROGRESS,
    LOCKED
}

@OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)
@Composable
fun TrackDetailScreen(
    trackId: String,
    onBack: () -> Unit,
    onSelectLesson: (String) -> Unit
) {
    val track = remember(trackId) {
        ContentRepository.getTrackById(trackId) ?: ContentRepository.tracks.first()
    }
    
    val lessons = remember(track) {
        track.lessons.mapIndexed { index, lesson ->
            // Simulating completion: first lesson completed, second in progress, others locked
            val status = when {
                index == 0 -> LessonStatus.COMPLETED
                index == 1 -> LessonStatus.IN_PROGRESS
                else -> LessonStatus.LOCKED
            }
            lesson to status
        }
    }

    val accentColor = remember(track) { Color(track.accentColorHex.toLong(16)) }

    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
    val pulseAlpha by infiniteTransition.animateFloat(
        initialValue = 0.4f,
        targetValue = 1.0f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulseAlpha"
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = track.name.uppercase(),
                        fontFamily = FontFamily.Monospace,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFe1e2eb)
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back",
                            tint = Color(0xFF00d1ff)
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF10131a)
                )
            )
        },
        bottomBar = {
            Box(
                modifier = Modifier
                    .background(Color(0xFF10131a))
                    .padding(24.dp)
            ) {
                Button(
                    onClick = {
                        val activeLesson = lessons.firstOrNull { it.second == LessonStatus.IN_PROGRESS } ?: lessons.first()
                        onSelectLesson(activeLesson.first.id)
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = accentColor
                    ),
                    shape = RoundedCornerShape(4.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                        .shadow(
                            elevation = 8.dp,
                            shape = RoundedCornerShape(4.dp),
                            ambientColor = accentColor,
                            spotColor = accentColor
                        ),
                    border = BorderStroke(1.dp, accentColor.copy(alpha = 0.5f))
                ) {
                    Text(
                        text = "START ACTIVE CHALLENGE",
                        color = Color(0xFF10131a),
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = FontFamily.Monospace
                    )
                }
            }
        },
        containerColor = Color(0xFF10131a)
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Header stats
            item {
                Spacer(modifier = Modifier.height(16.dp))
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(8.dp))
                        .background(Color(0xFF1d2026))
                        .border(BorderStroke(1.dp, Color(0xFF3c494e)), RoundedCornerShape(8.dp))
                        .padding(20.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Track Overview",
                            color = Color(0xFFe1e2eb),
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "1 / ${track.lessons.size} Completed",
                            color = Color(0xFF39ff14),
                            fontFamily = FontFamily.Monospace,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    // Glowing progress bar
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(RoundedCornerShape(4.dp))
                            .background(Color(0xFF10131a))
                    ) {
                        val completionProgress = 1.0f / track.lessons.size
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(completionProgress)
                                .fillMaxHeight()
                                .clip(RoundedCornerShape(4.dp))
                                .background(accentColor)
                                .shadow(
                                    elevation = 4.dp,
                                    shape = RoundedCornerShape(4.dp),
                                    ambientColor = accentColor,
                                    spotColor = accentColor
                                )
                        )
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "LESSONS PATH",
                    color = accentColor,
                    fontFamily = FontFamily.Monospace,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }

            items(lessons) { (lesson, status) ->
                LessonCard(
                    lesson = lesson,
                    status = status,
                    accentColor = accentColor,
                    onClick = {
                        if (status != LessonStatus.LOCKED) {
                            onSelectLesson(lesson.id)
                        }
                    },
                    pulseAlpha = pulseAlpha
                )
            }
            
            item {
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}

@Composable
fun LessonCard(
    lesson: Lesson,
    status: LessonStatus,
    accentColor: Color,
    onClick: () -> Unit,
    pulseAlpha: Float
) {
    val cardBg = when (status) {
        LessonStatus.COMPLETED -> Color(0xFF141d18)
        LessonStatus.IN_PROGRESS -> Color(0xFF141c22)
        LessonStatus.LOCKED -> Color(0xFF14161d)
    }

    val borderColor = when (status) {
        LessonStatus.COMPLETED -> Color(0xFF0f6d00)
        LessonStatus.IN_PROGRESS -> accentColor.copy(alpha = 0.6f)
        LessonStatus.LOCKED -> Color(0xFF262a31)
    }

    val icon: ImageVector
    val iconColor: Color

    when (status) {
        LessonStatus.COMPLETED -> {
            icon = Icons.Default.CheckCircle
            iconColor = Color(0xFF39ff14)
        }
        LessonStatus.IN_PROGRESS -> {
            icon = Icons.Default.PlayArrow
            iconColor = accentColor
        }
        LessonStatus.LOCKED -> {
            icon = Icons.Default.Lock
            iconColor = Color(0xFF3c494e)
        }
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(8.dp))
            .clickable(enabled = status != LessonStatus.LOCKED, onClick = onClick),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = cardBg),
        border = BorderStroke(1.dp, borderColor)
    ) {
        Row(
            modifier = Modifier
                .padding(20.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = status.name,
                tint = if (status == LessonStatus.IN_PROGRESS) iconColor.copy(alpha = pulseAlpha) else iconColor,
                modifier = Modifier.size(28.dp)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = lesson.name,
                    color = if (status == LessonStatus.LOCKED) Color(0xFF3c494e) else Color(0xFFe1e2eb),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily.Monospace
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = lesson.description,
                    color = if (status == LessonStatus.LOCKED) Color(0xFF262a31) else Color(0xFFbbc9cf),
                    fontSize = 12.sp
                )
            }
        }
    }
}
