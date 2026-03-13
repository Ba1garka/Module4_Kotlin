package com.example.module42

import android.content.Intent
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun TimerScreen() {
    val context = LocalContext.current
    var seconds by remember { mutableIntStateOf(MyService.currentSeconds) }
    var isRunning by remember { mutableStateOf(MyService.isRunning) }

    LaunchedEffect(Unit) {
        while(true) {
            delay(100)
            seconds = MyService.currentSeconds
            isRunning = MyService.isRunning
        }
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = seconds.toString(),
                fontSize = 150.sp,
                fontWeight = FontWeight.Bold,
                color = if (isRunning) Color(0xFF4CAF50) else Color.Gray,
                modifier = Modifier.padding(bottom = 48.dp)
            )

            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Button(
                    onClick = {
                        val intent = Intent(context, MyService::class.java).apply {
                            action = "START"
                        }
                        context.startForegroundService(intent)

                    },
                    enabled = !isRunning,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF4CAF50)
                    ),
                    modifier = Modifier.width(120.dp).height(60.dp)
                ) {
                    Text("Старт", fontSize = 18.sp)
                }

                Button(
                    onClick = {
                        val intent = Intent(context, MyService::class.java).apply {
                            action = "STOP"
                        }
                        context.stopService(intent)
                    },
                    enabled = isRunning,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFF44336)
                    ),
                    modifier = Modifier.width(120.dp).height(60.dp)
                ) {
                    Text("Стоп", fontSize = 18.sp)
                }
            }
        }
    }
}