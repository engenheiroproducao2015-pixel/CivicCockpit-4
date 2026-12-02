package com.civic.cockpit

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(colorScheme = darkColorScheme()) {
                CivicCockpitScreen()
            }
        }
    }
}

@Composable
fun CivicCockpitScreen() {
    val context = LocalContext.current
    var telemetry by remember { mutableStateOf(CockpitTelemetry()) }
    var fmFreq by remember { mutableFloatStateOf(FmTuner.currentFrequencyMhz) }

    LaunchedEffect(Unit) {
        var tick = 0
        while (true) {
            delay(1000L)
            tick++
            val demoRpm = 820 + (tick % 6) * 240
            val demoSpeed = if (demoRpm > 1200) (demoRpm - 1000) / 18 else 0
            telemetry = telemetry.copy(
                rpm = demoRpm,
                speedKmh = demoSpeed,
                coolantTempC = 89,
                batteryVoltage = 14.1f,
                demoMode = !telemetry.isObdConnected
            )
        }
    }

    Surface(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0B0F14)),
        color = Color(0xFF0B0F14)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "CIVIC G8 SMART COCKPIT",
                    color = Color(0xFF38BDF8),
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = if (telemetry.isObdConnected) "ELM327 CONECTADO" else "MODO DEMONSTRAÇÃO",
                    color = if (telemetry.isObdConnected) Color(0xFF22C55E) else Color(0xFFF59E0B),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                GaugeCard("VELOCIDADE", "${telemetry.speedKmh} km/h", Modifier.weight(1f))
                GaugeCard("ROTAÇÃO", "${telemetry.rpm} RPM", Modifier.weight(1f))
                GaugeCard("ARREFECIMENTO", "${telemetry.coolantTempC} °C", Modifier.weight(1f))
                GaugeCard("BATERIA", "${telemetry.batteryVoltage} V", Modifier.weight(1f))
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "FM Tuner (V7.52BT): ${String.format("%.1f", fmFreq)} MHz",
                    color = Color.White,
                    fontSize = 16.sp
                )

                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    OutlinedButton(onClick = {
                        fmFreq = (fmFreq - 0.2f).coerceAtLeast(87.5f)
                        FmTuner.tune(fmFreq)
                    }) {
                        Text("FM -")
                    }
                    OutlinedButton(onClick = {
                        fmFreq = (fmFreq + 0.2f).coerceAtMost(108.0f)
                        FmTuner.tune(fmFreq)
                    }) {
                        Text("FM +")
                    }
                    Button(onClick = {
                        val launchIntent: Intent? = context.packageManager
                            .getLaunchIntentForPackage("com.google.android.projection.gearhead")
                        if (launchIntent != null) {
                            context.startActivity(launchIntent)
                        }
                    }) {
                        Text("Abrir Android Auto")
                    }
                }
            }
        }
    }
}

@Composable
fun GaugeCard(title: String, value: String, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.height(140.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF151C24))
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = title, color = Color(0xFF94A3B8), fontSize = 13.sp, fontWeight = FontWeight.Medium)
            Text(text = value, color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.Bold)
        }
    }
}
