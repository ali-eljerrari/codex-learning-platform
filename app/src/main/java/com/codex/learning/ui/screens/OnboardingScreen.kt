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
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.SettingsInputComponent
import androidx.compose.material.icons.filled.Terminal
import androidx.compose.material.icons.filled.Layers
import androidx.compose.material.icons.filled.DataObject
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

@Composable
fun OnboardingScreen(onStartLearning: (String) -> Unit) {
        var selectedTrackId by remember { mutableStateOf("grammar") }
    
        val infiniteTransition = rememberInfiniteTransition(label = "pulse")
        val glowIntensityState = infiniteTransition.animateFloat(
            initialValue = 0.6f,
            targetValue = 1.0f,
            animationSpec = infiniteRepeatable(
                animation = tween(1200, easing = LinearEasing),
                repeatMode = RepeatMode.Reverse
            ),
            label = "glow"
        )
        val glowIntensity = glowIntensityState.value
    
        val cursorVisibleState = infiniteTransition.animateFloat(
            initialValue = 0f,
            targetValue = 1f,
            animationSpec = infiniteRepeatable(
                animation = tween(500, easing = LinearEasing),
                repeatMode = RepeatMode.Reverse
            ),
            label = "cursor"
        )
        val cursorVisible = cursorVisibleState.value
    
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFF10131a))
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // App Title header
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 32.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "CODEX_ENGLISH_INIT",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = FontFamily.Monospace,
                        color = Color(0xFF00d1ff)
                    )
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "Initialize english training environment",
                            fontSize = 13.sp,
                            fontFamily = FontFamily.Monospace,
                            color = Color(0xFFbbc9cf)
                        )
                        Text(
                            text = "_",
                            fontSize = 13.sp,
                            fontFamily = FontFamily.Monospace,
                            color = if (cursorVisible > 0.5f) Color(0xFF00d1ff) else Color.Transparent,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
    
            // Section header
            item {
                Text(
                    text = "SELECT_ENGLISH_TRACK",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    fontFamily = FontFamily.Monospace,
                    color = Color(0xFFbbc9cf),
                    modifier = Modifier.fillMaxWidth()
                )
            }
    
            // Dynamic Language Track Cards
            items(ContentRepository.tracks) { track ->
                val icon = when (track.iconName) {
                    "grammar" -> Icons.Default.Layers
                    "vocabulary" -> Icons.Default.DataObject
                    "business" -> Icons.Default.Terminal
                    "pronunciation" -> Icons.Default.SettingsInputComponent
                    else -> Icons.Default.Code
                }
                val accentColor = Color(track.accentColorHex.toLong(16))
                val isSelected = selectedTrackId == track.id
    
                TrackCard(
                    title = track.name,
                    description = track.description,
                    icon = icon,
                    accentColor = accentColor,
                    isSelected = isSelected,
                    onClick = { selectedTrackId = track.id },
                    glowFactor = glowIntensity
                )
            }
    
            item {
                Spacer(modifier = Modifier.height(32.dp))
                
                // Start learning CTA
                Button(
                    onClick = { onStartLearning(selectedTrackId) },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF00d1ff)
                    ),
                    shape = RoundedCornerShape(4.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                        .shadow(
                            elevation = (8 * glowIntensity).dp,
                            shape = RoundedCornerShape(4.dp),
                            ambientColor = Color(0xFF00d1ff),
                            spotColor = Color(0xFF00d1ff)
                        ),
                    border = BorderStroke(1.dp, Color(0xFFa4e6ff))
                ) {
                    Text(
                        text = "RUN INIT_LEARNING",
                        color = Color(0xFF10131a),
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = FontFamily.Monospace
                    )
                }
                Spacer(modifier = Modifier.height(48.dp))
            }
        }
}

@Composable
fun TrackCard(
    title: String,
    description: String,
    icon: ImageVector,
    accentColor: Color,
    isSelected: Boolean,
    onClick: () -> Unit,
    glowFactor: Float
) {
    val borderColor = if (isSelected) accentColor else Color(0xFF3c494e)
    val cardBackground = if (isSelected) Color(0xFF1d2026) else Color(0xFF14161d)
    
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .shadow(
                elevation = if (isSelected) (6 * glowFactor).dp else 0.dp,
                shape = RoundedCornerShape(8.dp),
                ambientColor = accentColor,
                spotColor = accentColor
            ),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = cardBackground),
        border = BorderStroke(if (isSelected) 2.dp else 1.dp, borderColor)
    ) {
        Row(
            modifier = Modifier
                .padding(20.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.Top
        ) {
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(4.dp))
                    .background(accentColor.copy(alpha = 0.15f))
                    .border(width = 1.dp, color = accentColor, shape = RoundedCornerShape(4.dp))
                    .padding(10.dp)
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = accentColor,
                    modifier = Modifier.size(24.dp)
                )
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(
                    text = title,
                    color = if (isSelected) accentColor else Color(0xFFe1e2eb),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily.Monospace
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = description,
                    color = Color(0xFFbbc9cf),
                    fontSize = 13.sp,
                    lineHeight = 18.sp
                )
            }
        }
    }
}
