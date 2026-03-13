package com.example.module47

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

class CompasViewModel : ViewModel() {
    private val _azimuth = MutableStateFlow(0f)
    val azimuth: StateFlow<Float> = _azimuth
    private var accelerometer: Sensor? = null
    private var magnetometer: Sensor? = null
    private var sensorManager: SensorManager? = null
    private val gravity = FloatArray(3)
    private val magnetic = FloatArray(3)
    private val rotation = FloatArray(9) //gravity * magnetic
    private val orientation = FloatArray(3)

    private val _accelerometerAvailable = MutableStateFlow(true)
    val accelerometerAvailable: StateFlow<Boolean> = _accelerometerAvailable

    private val _magnetometerAvailable = MutableStateFlow(true)
    val magnetometerAvailable: StateFlow<Boolean> = _magnetometerAvailable

    private val listener = object : SensorEventListener {
        override fun onSensorChanged(event: SensorEvent) {
            when (event.sensor.type) {
                Sensor.TYPE_ACCELEROMETER -> {
                    gravity[0] = event.values[0]
                    gravity[1] = event.values[1]
                    gravity[2] = event.values[2]
                }
                Sensor.TYPE_MAGNETIC_FIELD -> {
                    magnetic[0] = event.values[0]
                    magnetic[1] = event.values[1]
                    magnetic[2] = event.values[2]
                }
            }

            if (gravity.any { it != 0f } && magnetic.any { it != 0f }) {
                SensorManager.getRotationMatrix(rotation, null, gravity, magnetic)
                SensorManager.getOrientation(rotation, orientation)
                val azimuthDeg = (Math.toDegrees(orientation[0].toDouble()) + 360) % 360
                _azimuth.value = azimuthDeg.toFloat()
            }
        }

        override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}
    }

    fun init(context: Context) {
        sensorManager = context.getSystemService(Context.SENSOR_SERVICE) as SensorManager
        accelerometer = sensorManager?.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)
        magnetometer = sensorManager?.getDefaultSensor(Sensor.TYPE_MAGNETIC_FIELD)

        _accelerometerAvailable.value = accelerometer != null
        _magnetometerAvailable.value = magnetometer != null
    }

    fun start() {
        if (!_accelerometerAvailable.value || !_magnetometerAvailable.value) return

        sensorManager?.registerListener(
            listener,
            accelerometer,
            SensorManager.SENSOR_DELAY_GAME
        )
        sensorManager?.registerListener(
            listener,
            magnetometer,
            SensorManager.SENSOR_DELAY_GAME
        )



    }

    fun stop() {
        sensorManager?.unregisterListener(listener)
    }

    override fun onCleared() {
        stop()
        super.onCleared()
    }
}