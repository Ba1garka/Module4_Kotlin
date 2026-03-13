package com.example.module42

import android.content.Context
import androidx.compose.foundation.background
import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun RandomScreen(
    viewModel: RandomNumberViewModel,
    context: Context
) {
    val currentNumber by viewModel.currentNumber.collectAsState()
    val isBound by viewModel.isBound.collectAsState()

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier.fillMaxSize().padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,

            ) {
            Text(
                text = if (isBound) currentNumber.toString() else "-",
                fontSize = 120.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 48.dp)
            )

            Text(
                text = if (isBound) "Сервис подключен" else "Сервис отключен",
                color = if (isBound) Color.Green else Color.Red,
                modifier = Modifier.padding(bottom = 24.dp)
            )

            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Button(
                    onClick = { viewModel.bindService(context) },
                    enabled = !isBound,
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Подключиться")
                }

                Button(
                    onClick = { viewModel.unbindService(context) },
                    enabled = isBound,
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Отключиться")
                }
            }
        }
    }
}