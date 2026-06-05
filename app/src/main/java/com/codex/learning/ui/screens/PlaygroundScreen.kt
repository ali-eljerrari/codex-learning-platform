package com.codex.learning.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.codex.learning.data.ContentRepository
import com.codex.learning.data.Lesson
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)
@Composable
fun PlaygroundScreen(
    trackId: String,
    lessonId: String,
    onBack: () -> Unit
) {
    val coroutineScope = rememberCoroutineScope()
    
    val track = remember(trackId) {
        ContentRepository.getTrackById(trackId) ?: ContentRepository.tracks.first()
    }
    
    val lesson = remember(track, lessonId) {
        track.lessons.find { it.id == lessonId } ?: track.lessons.first()
    }

    val accentColor = remember(track) { Color(track.accentColorHex.toLong(16)) }

    var codeText by remember(lesson) {
        mutableStateOf(lesson.initialCode)
    }

    var consoleLogs by remember {
        mutableStateOf<List<String>>(listOf("System initialized.", "Ready for instruction execution."))
    }
    var isExecuting by remember { mutableStateOf(false) }
    var executionSuccess by remember { mutableStateOf<Boolean?>(null) }

    val fileExtension = when (track.id) {
        "kotlin" -> "kt"
        "go" -> "go"
        "ts" -> "ts"
        "rust" -> "rs"
        else -> "py"
    }

    val languageHeader = when (track.id) {
        "kotlin" -> "KOTLIN 2.1"
        "go" -> "GO 1.22"
        "ts" -> "TYPESCRIPT 5.3"
        "rust" -> "RUST 1.76"
        else -> "PYTHON 3.10"
    }

    fun runCompiler() {
        if (executionSuccess == true) {
            onBack()
            return
        }
        
        coroutineScope.launch {
            isExecuting = true
            executionSuccess = null
            consoleLogs = listOf("Starting Codex compiler parser...", "Loading symbol tables...")
            delay(800)
            consoleLogs = consoleLogs + "Validating syntax and types..."
            delay(600)
            
            // Check if code contains the required validation keyword
            val hasPassed = codeText.replace("\\s".toRegex(), "").contains(
                lesson.validationKeyword.replace("\\s".toRegex(), "")
            )

            if (hasPassed) {
                consoleLogs = consoleLogs + listOf(
                    "Executing binary script...",
                    "Stdout: ${lesson.expectedOutputSnippet}",
                    "Status: SUCCESS (Process finished with exit code 0)"
                )
                executionSuccess = true
            } else {
                consoleLogs = consoleLogs + listOf(
                    "Executing binary script...",
                    "Error: ASSERTION_FAILED - missing required statement: '${lesson.validationKeyword}'",
                    "Status: FAILED (Process finished with exit code 1)"
                )
                executionSuccess = false
            }
            isExecuting = false
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "CODEX // PLAYGROUND",
                        fontFamily = FontFamily.Monospace,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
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
                actions = {
                    IconButton(onClick = {
                        codeText = lesson.initialCode
                        consoleLogs = listOf("Reset buffer completed.")
                        executionSuccess = null
                    }) {
                        Icon(
                            imageVector = Icons.Default.Refresh,
                            contentDescription = "Reset",
                            tint = accentColor
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF10131a))
            )
        },
        containerColor = Color(0xFF10131a)
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Objective card
            Card(
                colors = CardDefaults.cardColors(containerColor = Color(0xFF1d2026)),
                border = BorderStroke(1.dp, Color(0xFF3c494e)),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "OBJECTIVE",
                        color = accentColor,
                        fontFamily = FontFamily.Monospace,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = lesson.description,
                        color = Color(0xFFe1e2eb),
                        fontSize = 14.sp
                    )
                }
            }

            // Editor Pane
            Column(
                modifier = Modifier
                    .weight(1.2f)
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color(0xFF0b0e14))
                    .border(BorderStroke(1.dp, Color(0xFF3c494e)), RoundedCornerShape(8.dp))
            ) {
                // Editor header
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFF14161d))
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "main.$fileExtension",
                        color = Color(0xFFbbc9cf),
                        fontFamily = FontFamily.Monospace,
                        fontSize = 12.sp
                    )
                    Text(
                        text = languageHeader,
                        color = accentColor,
                        fontFamily = FontFamily.Monospace,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                // Code Input Area
                TextField(
                    value = codeText,
                    onValueChange = { codeText = it },
                    modifier = Modifier
                        .fillMaxSize()
                        .weight(1f),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.Transparent,
                        unfocusedContainerColor = Color.Transparent,
                        focusedTextColor = Color(0xFFe1e2eb),
                        unfocusedTextColor = Color(0xFFe1e2eb),
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent,
                        cursorColor = accentColor
                    ),
                    textStyle = androidx.compose.ui.text.TextStyle(
                        fontFamily = FontFamily.Monospace,
                        fontSize = 14.sp,
                        lineHeight = 20.sp
                    )
                )
            }

            // Suggestions / Code blocks helper
            if (executionSuccess != true && !isExecuting) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "SUGGESTED BLOCKS:",
                        color = Color(0xFFbbc9cf),
                        fontFamily = FontFamily.Monospace,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                    
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        lesson.suggestions.forEach { suggestion ->
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .clip(RoundedCornerShape(4.dp))
                                    .background(Color(0xFF1d2026))
                                    .border(BorderStroke(1.dp, Color(0xFF3c494e)), RoundedCornerShape(4.dp))
                                    .clickable {
                                        // Auto complete or paste selected block into editor
                                        codeText = lesson.initialCode + "\n" + suggestion
                                    }
                                    .padding(10.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = suggestion,
                                    color = accentColor,
                                    fontFamily = FontFamily.Monospace,
                                    fontSize = 12.sp,
                                    maxLines = 1
                                )
                            }
                        }
                    }
                }
            }

            // Terminal Console Pane
            Column(
                modifier = Modifier
                    .weight(0.8f)
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color(0xFF060e14))
                    .border(BorderStroke(1.dp, Color(0xFF262a31)), RoundedCornerShape(8.dp))
            ) {
                // Console header
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFF0d131a))
                        .padding(horizontal = 12.dp, vertical = 8.dp)
                ) {
                    Text(
                        text = "TERMINAL_OUTPUT",
                        color = accentColor,
                        fontFamily = FontFamily.Monospace,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                // Output logs
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(12.dp)
                ) {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(4.dp),
                        modifier = Modifier.fillMaxSize()
                    ) {
                        consoleLogs.forEach { log ->
                            Text(
                                text = "> $log",
                                color = if (log.contains("SUCCESS")) Color(0xFF39ff14)
                                        else if (log.contains("Error") || log.contains("FAILED")) Color(0xFFffb4ab)
                                        else Color(0xFFbbc9cf),
                                fontFamily = FontFamily.Monospace,
                                fontSize = 12.sp
                            )
                        }
                    }

                    // Success Overlay
                    if (executionSuccess == true) {
                        Box(modifier = Modifier.align(Alignment.Center)) {
                            Card(
                                colors = CardDefaults.cardColors(containerColor = Color(0xFF141d18)),
                                border = BorderStroke(2.dp, Color(0xFF39ff14)),
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Column(
                                    modifier = Modifier.padding(16.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Text(
                                        text = "LESSON_COMPILED_SUCCESSFULLY",
                                        color = Color(0xFF39ff14),
                                        fontWeight = FontWeight.Bold,
                                        fontFamily = FontFamily.Monospace,
                                        fontSize = 14.sp
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = "Rewards: +15 XP // Streak preserved",
                                        color = Color(0xFFbbc9cf),
                                        fontSize = 12.sp
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Action Execution Button
            Button(
                onClick = { runCompiler() },
                enabled = !isExecuting,
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (executionSuccess == true) Color(0xFF39ff14) else accentColor,
                    disabledContainerColor = Color(0xFF1d2026)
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
                if (isExecuting) {
                    CircularProgressIndicator(modifier = Modifier.size(24.dp), color = Color(0xFF10131a))
                } else {
                    Row(
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(imageVector = Icons.Default.PlayArrow, contentDescription = null, tint = Color(0xFF10131a))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = if (executionSuccess == true) "PROCEED_TO_NEXT" else "RUN_EXECUTION (F5)",
                            color = Color(0xFF10131a),
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            fontFamily = FontFamily.Monospace
                        )
                    }
                }
            }
        }
    }
}
