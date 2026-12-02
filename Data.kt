package com.civic.cockpit

data class CockpitTelemetry(
    val rpm: Int = 850,
    val speedKmh: Int = 0,
    val coolantTempC: Int = 88,
    val batteryVoltage: Float = 14.1f,
    val throttlePercent: Int = 0,
    val isObdConnected: Boolean = false,
    val demoMode: Boolean = true
)

object FmTuner {
    // Integração pendente com a API nativa da central multimídia V7.52BT
    var currentFrequencyMhz: Float = 98.5f
    var isPlaying: Boolean = false

    fun tune(frequencyMhz: Float) {
        currentFrequencyMhz = frequencyMhz
    }
}
