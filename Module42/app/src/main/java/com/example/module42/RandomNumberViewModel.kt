package com.example.module42

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.ServiceConnection
import android.os.IBinder
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class RandomNumberViewModel : ViewModel() {
    private val _currentNumber = MutableStateFlow(0)
    val currentNumber: StateFlow<Int> = _currentNumber.asStateFlow()

    private val _isBound = MutableStateFlow(false)
    val isBound: StateFlow<Boolean> = _isBound.asStateFlow()

    private var service: RandomService? = null

    val connection = object : ServiceConnection {
        override fun onServiceConnected(name: ComponentName?, service: IBinder?) {
            val binder = service as RandomService.RandomBinder
            this@RandomNumberViewModel.service = binder.getService
            _isBound.value = true
            startGenerate()
        }
        override fun onServiceDisconnected(name: ComponentName?) {
            this@RandomNumberViewModel.service = null
            _isBound.value = false
        }
    }

    private fun startGenerate() {
        viewModelScope.launch {
            while (_isBound.value) {
                _currentNumber.value = service?.getCurrentNumber() ?: 0
                delay(100)
            }
        }
    }

    fun bindService(context: Context) {
        val intent = Intent(context, RandomService::class.java)
        context.bindService(intent, connection, Context.BIND_AUTO_CREATE)
    }

    fun unbindService(context: Context) {
        if (_isBound.value) {
            context.unbindService(connection)
            _isBound.value = false
            service = null
        }
    }

}