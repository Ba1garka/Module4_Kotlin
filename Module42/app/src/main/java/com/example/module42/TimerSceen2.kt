package com.example.module42

import androidx.compose.runtime.Composable

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun TimerScreen2() {
    val context = LocalContext.current
    var secondsInput by remember { mutableStateOf("") }
    var isRunning by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        while(true) {
            delay(100)
            isRunning = TimerService.isRunning
        }
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier.fillMaxSize().padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            OutlinedTextField(
                value = secondsInput,
                onValueChange = { newValue ->
                    // оставляем только цифры
                    if (newValue.all { it.isDigit() }) {
                        secondsInput = newValue
                    }
                },
                label = { Text("Введите секунды") },
                placeholder = { Text("например: 30") },
                enabled = !isRunning,
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = {
                    val seconds = secondsInput.toIntOrNull()
                    if (seconds != null && seconds > 0) {
                        val intent = Intent(context, TimerService::class.java).apply {
                            putExtra("SECONDS", seconds)
                        }
                        context.startService(intent)

                        isRunning = true
                    } else {
                        Toast.makeText(context, "Введите корректное число", Toast.LENGTH_SHORT).show()
                    }
                },
                enabled = !isRunning,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Запустить таймер", fontSize = 18.sp)
            }

            Spacer(modifier = Modifier.height(16.dp))

            if (isRunning) {
                Text(text = "Таймер работает...", color = MaterialTheme.colorScheme.primary)
            }
        }
    }
}