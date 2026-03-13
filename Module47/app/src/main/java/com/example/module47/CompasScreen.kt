package com.example.module47

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun CompasScreen(viewModel: CompasViewModel) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val azimuth by viewModel.azimuth.collectAsStateWithLifecycle()
    val accelerometerAvailable by viewModel.accelerometerAvailable.collectAsStateWithLifecycle()
    val magnetometerAvailable by viewModel.magnetometerAvailable.collectAsStateWithLifecycle()

    val allSensorsAvailable = accelerometerAvailable && magnetometerAvailable

    val rotation by animateFloatAsState(
        targetValue = -azimuth,
        animationSpec = tween(100)
    )

    LaunchedEffect(Unit) {
        viewModel.init(context)
        if (allSensorsAvailable) viewModel.start()
    }

    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            when (event) {
                Lifecycle.Event.ON_PAUSE -> viewModel.stop()
                Lifecycle.Event.ON_RESUME -> if (allSensorsAvailable) viewModel.start()
                else -> {}
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
            viewModel.stop()
        }
    }
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        if (allSensorsAvailable) {
            CompassUI(azimuth = azimuth, rotation = rotation)
        } else {
            ErrorMessages(
                accelerometerAvailable = accelerometerAvailable,
                magnetometerAvailable = magnetometerAvailable
            )
        }
    }
}

@Composable
fun CompassUI(azimuth: Float, rotation: Float) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier.fillMaxSize()
    ) {
        Text(
            text = "Компас",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )
        Spacer(modifier = Modifier.height(20.dp))

        Box(
            modifier = Modifier.size(280.dp).background(MaterialTheme.colorScheme.surface, CircleShape)
        ) {
            Canvas(
                modifier = Modifier.matchParentSize().rotate(rotation)
            ) {
                val cx = size.width / 2
                val cy = size.height / 2
                val len = size.height * 0.3f
                val w = size.width * 0.15f

                // красный
                drawLine(Color.Red, Offset(cx, cy - len), Offset(cx - w, cy), 8f)
                drawLine(Color.Red, Offset(cx, cy - len), Offset(cx + w, cy), 8f)
                drawLine(Color.Red, Offset(cx - w, cy), Offset(cx + w, cy), 8f)

                // серый
                drawLine(Color.DarkGray, Offset(cx, cy + len), Offset(cx - w, cy), 8f)
                drawLine(Color.DarkGray, Offset(cx, cy + len), Offset(cx + w, cy), 8f)

                // центр
                drawCircle(Color.White, 8f, Offset(cx, cy))
            }
            Text(
                text = "N",
                modifier = Modifier.align(Alignment.TopCenter).padding(top = 16.dp),
                color = Color.Red,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )
        }
        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Азимут: ${azimuth.toInt()}°",
            fontSize = 32.sp,
            fontWeight = FontWeight.Medium,
            color = MaterialTheme.colorScheme.onBackground
        )
    }
}

@Composable
fun ErrorMessages(
    accelerometerAvailable: Boolean,
    magnetometerAvailable: Boolean
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier.fillMaxSize()
    ) {
        if (!accelerometerAvailable) {
            Text(
                text = "Акселерометр не найден",
                fontSize = 18.sp,
                color = Color.Red,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
        }

        if (!magnetometerAvailable) {
            Text(
                text = "Магнитометр не найден",
                fontSize = 18.sp,
                color = Color.Red,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
        }

        if (!accelerometerAvailable && !magnetometerAvailable) {
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Устройство не поддерживает датчик ориентации",
                fontSize = 16.sp,
                color = Color.White,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 32.dp).background(Color(0xFF333333), CircleShape)
                    .padding(16.dp)
            )
        }
    }
}