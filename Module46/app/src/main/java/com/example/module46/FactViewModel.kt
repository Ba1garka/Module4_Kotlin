package com.example.module46

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlin.random.Random

class FactViewModel : ViewModel() {

    fun getRandomFact(): Flow<String> = flow {

        val delayTime = Random.nextLong(1500, 3000)
        delay(delayTime)

        val randomFact = Facts.factsList.random()

        emit(randomFact)
    }

}