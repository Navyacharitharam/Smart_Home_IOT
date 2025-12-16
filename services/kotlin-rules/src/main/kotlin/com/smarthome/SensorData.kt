package com.smarthome

data class SensorData(
    val deviceId: String,
    val sensorType: String,
    val value: Double,
    val unit: String,
    val room: String,
    val timestamp: Long = System.currentTimeMillis(),
    val metadata: Map<String, Any> = emptyMap()
)