package com.example.lab11

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.lab11.ui.theme.Lab11Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Lab11Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    TimerScreen(
                        modifier = Modifier.padding(innerPadding),
                        onStart = {
                            val intent = Intent(this, TimerService::class.java)
                            // Para minSdk 24 usamos startService, no startForegroundService
                            startService(intent)
                        },
                        onStop = {
                            val intent = Intent(this, TimerService::class.java)
                            stopService(intent)
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun TimerScreen(
    modifier: Modifier = Modifier,
    onStart: () -> Unit = {},
    onStop: () -> Unit = {}
) {
    Column(
        modifier = modifier.padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Temporizador con notificación persistente",
            style = MaterialTheme.typography.titleLarge
        )

        Button(
            onClick = onStart,
            modifier = Modifier.padding(top = 24.dp)
        ) {
            Text("Iniciar temporizador")
        }

        Button(
            onClick = onStop,
            modifier = Modifier.padding(top = 12.dp)
        ) {
            Text("Detener temporizador")
        }

        Text(
            text = "Revisa la barra de notificaciones para ver el tiempo.",
            modifier = Modifier.padding(top = 16.dp),
            style = MaterialTheme.typography.bodyMedium
        )
    }
}

@Preview(showBackground = true)
@Composable
fun TimerScreenPreview() {
    Lab11Theme {
        TimerScreen()
    }
}
