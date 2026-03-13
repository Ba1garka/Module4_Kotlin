package com.example.module45

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun ReminderScreen() {
    val context = LocalContext.current

    var isEnabled by remember { mutableStateOf(ReminderService.isEnabled(context)) }
    val nextTimeText = remember { ReminderService.getNextText() }

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Напоминание о таблетке", fontSize = 28.sp, fontWeight = FontWeight.Bold)

        Spacer(modifier = Modifier.height(32.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(8.dp)
        ) {
            Box(
                modifier = Modifier.size(20.dp).clip(CircleShape)
                    .background(if (isEnabled) Color.Green else Color.Gray)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = if (isEnabled) "Включено" else "Выключено",
                fontSize = 20.sp,
                fontWeight = FontWeight.Medium
            )
        }
        Spacer(modifier = Modifier.height(32.dp))

        Text(text = if (isEnabled) { "Следующее напоминание: $nextTimeText" } else { "Нажмите, чтобы включить" })
        Spacer(modifier = Modifier.height(48.dp))

        Button(
            onClick = {
                if (isEnabled) {
                    ReminderService.cancel(context)
                } else {
                    ReminderService.start(context)
                }
                isEnabled = !isEnabled
            },
            modifier = Modifier.fillMaxWidth().height(60.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = if (isEnabled) Color.Red else MaterialTheme.colorScheme.primary
            )
        ) {
            Text(
                text = if (isEnabled) "Выключить напоминание" else "Включить напоминание",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}