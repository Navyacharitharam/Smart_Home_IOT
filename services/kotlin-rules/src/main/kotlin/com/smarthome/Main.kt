package com.smarthome

fun main() {
    val engine = AutomationRulesEngine()
    
    // Example rule: If temperature > 30, turn on AC
    val rule1 = Rule(
        id = "rule_1",
        name = "Hot Temperature Alert",
        conditions = listOf(
            Condition("sensorType", ConditionOperator.EQUALS, "TEMPERATURE"),
            Condition("value", ConditionOperator.GREATER_THAN, 30.0)
        ),
        logicOperator = LogicOperator.AND,
        actions = listOf(
            Action("TURN_ON_AC", "ac_living_room"),
            Action("SEND_ALERT", "notification_system", mapOf("message" to "High temperature detected"))
        ),
        priority = 1
    )
    
    engine.addRule(rule1)
    
    // Test with sensor data
    val sensorData = SensorData(
        deviceId = "sensor01",
        sensorType = "TEMPERATURE",
        value = 32.0,
        unit = "celsius",
        room = "living_room"
    )
    
    val triggeredActions = engine.evaluateRules(sensorData)
    println("Triggered actions: ${triggeredActions.size}")
    triggeredActions.forEach { println("  - ${it.actionType} on ${it.targetDevice}") }
}