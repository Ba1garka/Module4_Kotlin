package com.example.module46

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlin.random.Random

class CourseViewModel : ViewModel() {
    private val _rate = MutableStateFlow(90.5)
    val rate: StateFlow<Double> = _rate.asStateFlow()

    private val _direction = MutableStateFlow<Boolean?>(null)
    val direction: StateFlow<Boolean?> = _direction.asStateFlow()

    init {
        viewModelScope.launch {
            while (true) {
                delay(5000)
                emitValue()
            }
        }
    }

    fun refreshRate() {
        viewModelScope.launch {
            emitValue()
        }
    }

    private fun emitValue() {
        val currentRate = _rate.value
        val change = Random.nextDouble(-2.0, 2.0)
        val newRate = (currentRate + change).coerceIn(70.0, 110.0)

        _direction.value = when {
            newRate > currentRate -> true
            newRate < currentRate -> false
            else -> null
        }

        _rate.value = newRate
    }
}