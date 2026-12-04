package com.example.p1

import android.os.Bundle
import android.os.SystemClock
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels // <-- 1. Import añadido
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.p1.ui.theme.P1Theme

class MainActivity : ComponentActivity() {

    // 2. Instancia del ViewModel añadida
    private val coffeeViewModel: coffeeViewModel by viewModels()
    private val model: coffeeViewModel by viewModels()
    private var tiempoActivo: Long = 0L
    private var tiempoPause: Long = 0L

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            P1Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    // 3. Se le pasa el coffeeViewModel a IU()
                    IU(
                        model,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
        Log.d("Estado", "OnCreate()")
    }

    override fun onStart() {
        super.onStart()
        tiempoActivo = SystemClock.elapsedRealtime()

        if (tiempoPause != 0L) {
            val tiempoActual = SystemClock.elapsedRealtime()
            val tiempoEnPausaSeg = (tiempoActual - tiempoPause) / 1000.0
            Log.d("Estado", "2. onStart: La pantalla es visible nuevamente.")
            Log.d("Tiempo", "La app estuvo pausada durante: $tiempoEnPausaSeg segundos")
        } else {
            Log.d("Estado", "2. onStart: La pantalla es visible por primera vez")
        }
    }

    override fun onResume() {
        super.onResume()
        Log.d("Estado", "OnResume()")
    }

    override fun onPause() {
        super.onPause()
        tiempoPause = SystemClock.elapsedRealtime()

        if (tiempoActivo != 0L) {
            val tiempoActual2 = SystemClock.elapsedRealtime()
            val tiempoEnPausaSeg2 = (tiempoActual2 - tiempoActivo) / 1000.0
            Log.d("Estado", "4. onPause: La pantalla perdió el foco")
            Log.d("Tiempo", "La app estuvo activa durante: $tiempoEnPausaSeg2 segundos")
        } else {
            Log.d("Estado", "4. onPause: La pantalla perdió el foco por primera vez")
        }
    }

    override fun onStop() {
        super.onStop()
        Log.d("Estado", "OnStop()")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("Estado", "OnDestroy()")
    }
}