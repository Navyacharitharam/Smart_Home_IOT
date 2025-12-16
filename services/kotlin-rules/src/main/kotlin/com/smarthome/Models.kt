package com.smarthome

enum class ConditionOperator {
    GREATER_THAN,
    LESS_THAN,
    EQUALS,
    NOT_EQUALS
}

enum class LogicOperator {
    AND,
    OR
}

data class Condition(
    val field: String,  // e.g., "sensorType", "value", "room"
    val operator: ConditionOperator,
    val compareValue: Any
)

data class Action(
    val actionType: String,  // e.g., "TURN_ON_LIGHT", "SEND_ALERT", "ADJUST_THERMOSTAT"
    val targetDevice: String,
    val parameters: Map<String, Any> = emptyMap()
)

data class Rule(
    val id: String,
    val name: String,
    val conditions: List<Condition>,
    val logicOperator: LogicOperator = LogicOperator.AND,
    val actions: List<Action>,
    val priority: Int = 0,
    val enabled: Boolean = true
)