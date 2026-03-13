package com.example.module44


import android.Manifest
import android.location.Address
import android.location.Geocoder
import androidx.annotation.RequiresPermission
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.rememberMultiplePermissionsState
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import com.google.android.gms.tasks.CancellationTokenSource
import kotlinx.coroutines.launch
import java.io.IOException
import java.util.Locale


@OptIn(ExperimentalPermissionsApi::class)
@Composable
fun LocationScreen( ) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    var fullAddress by remember { mutableStateOf("") }
    var coordinates by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    val fusedLocationClient = remember {
        LocationServices.getFusedLocationProviderClient(context)
    }

    // механизм для отмены долгих операций в Google Play Services
    // позволяет прервать запрос геолокации, если он больше не нужен
    val cancellationTokenSource = remember { CancellationTokenSource() }


    val locationPermission = rememberMultiplePermissionsState(
        permissions = listOf(
            Manifest.permission.ACCESS_FINE_LOCATION,
            Manifest.permission.ACCESS_COARSE_LOCATION
        )
    )

    @RequiresPermission(allOf = [Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION])
    fun getLocation() {
        if (locationPermission.allPermissionsGranted) {
            scope.launch {
                isLoading = true

//                LocationRequest.Builder(
//                    Priority.PRIORITY_HIGH_ACCURACY,
//                    5000L
//                ).setMaxUpdateDelayMillis(30000L) // батчинг 30 сек
//                    .setMaxUpdateAgeMillis(10000L) // данные не старше 10 сек
//                    .setWaitForAccurateLocation(true) // ждем точный GPS
//                    .build()

                fusedLocationClient.getCurrentLocation(
                    Priority.PRIORITY_HIGH_ACCURACY,
                    cancellationTokenSource.token
                ).addOnSuccessListener { location ->
                    if (location != null) {
                        val lat = location.latitude
                        val lng = location.longitude
                        coordinates = String.format(Locale.getDefault(),
                            "lat: %.6f \n lng: %.6f", lat, lng)

                        try {
                            val geocoder = Geocoder(context, Locale.getDefault())
                            val addresses: List<Address>? = geocoder
                                .getFromLocation(lat, lng, 1)

                            if (!addresses.isNullOrEmpty()) {
                                fullAddress = addresses[0].getAddressLine(0)
                            }

                        } catch (e: Exception) {
                            errorMessage = "Ошибка геокодирования: ${e.message}"
                        }
                    } else {
                        errorMessage = "Не удалось получить координаты (GPS не доступен)"
                        isLoading = false
                    }
                    isLoading = false
                }.addOnFailureListener { exception ->
                        errorMessage = when (exception) {
                            is SecurityException -> "Ошибка безопасности: нет разрешений"
                            is IOException -> "Ошибка сети: проверьте интернет"
                            else -> "Ошибка: ${exception.message}"
                        }
                        isLoading = false
                }
            }

        } else {
            locationPermission.launchMultiplePermissionRequest()
        }
    }


    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(32.dp))
        Icon(
            imageVector = androidx.compose.material.icons.Icons.Filled.LocationOn,
            contentDescription = "Location",
            modifier = Modifier.size(80.dp),
            tint = Color.Red
        )
        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = { getLocation() },
            enabled = !isLoading,
            modifier = Modifier.fillMaxWidth().height(56.dp)
        ) {
            if (isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.size(24.dp),
                    color = MaterialTheme.colorScheme.primary
                )
            } else {
                Text("Получить мой адрес", fontSize = 16.sp, fontWeight = FontWeight.Medium)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (errorMessage != null) {
            Card(
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = errorMessage!!, modifier = Modifier.padding(16.dp),
                    color = Color.Red)
            }
        }

        if (!locationPermission.allPermissionsGranted) {
            Card(
                modifier = Modifier.fillMaxWidth().padding(20.dp)
            ) {
                Text(
                    text = "Необходимо разрешение!\n" +
                            "Для определения вашего адреса нужен доступ к геолокации",
                    fontSize = 14.sp
                )
            }
        }
        Spacer(modifier = Modifier.height(24.dp))

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(20.dp)
            ) {
                Text(
                    text = "Ваш адрес:",
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = fullAddress.ifEmpty { "Нажмите кнопку для получения адреса" },
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Medium,
                    lineHeight = 24.sp
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = coordinates.ifEmpty { "Координаты не определены" },
                    fontSize = 14.sp,
                )
            }
        }
    }
}