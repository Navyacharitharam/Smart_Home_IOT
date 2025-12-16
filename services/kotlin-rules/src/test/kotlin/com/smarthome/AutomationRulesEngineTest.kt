package com.smarthome

import org.junit.jupiter.api.Test
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Assertions.*

class AutomationRulesEngineTest {
    
    private lateinit var engine: AutomationRulesEngine
    
    @BeforeEach
    fun setup() {
        engine = AutomationRulesEngine()
    }
    
    @Test
    fun `test add and remove rule`() {
        val rule = Rule(
            id = "test_rule",
            name = "Test Rule",
            conditions = listOf(Condition("value", ConditionOperator.GREATER_THAN, 50.0)),
            actions = listOf(Action("TEST_ACTION", "device01"))
        )
        
        engine.addRule(rule)
        assertTrue(engine.getRules().contains(rule))
        
        engine.removeRule("test_rule")
        assertFalse(engine.getRules().any { it.id == "test_rule" })
    }
    
    @Test
    fun `test simple condition evaluation`() {
        val rule = Rule(
            id = "temp_rule",
            name = "Temperature Rule",
            conditions = listOf(
                Condition("sensorType", ConditionOperator.EQUALS, "TEMPERATURE"),
                Condition("value", ConditionOperator.GREATER_THAN, 30.0)
            ),
            logicOperator = LogicOperator.AND,
            actions = listOf(Action("ALERT", "system"))
        )
        
        engine.addRule(rule)
        
        val data = SensorData("s1", "TEMPERATURE", 35.0, "celsius", "room")
        val actions = engine.evaluateRules(data)
        
        assertEquals(1, actions.size)
        assertEquals("ALERT", actions[0].actionType)
    }
    
    @Test
    fun `test OR logic operator`() {
        val rule = Rule(
            id = "or_rule",
            name = "OR Test",
            conditions = listOf(
                Condition("value", ConditionOperator.GREATER_THAN, 80.0),
                Condition("room", ConditionOperator.EQUALS, "garage")
            ),
            logicOperator = LogicOperator.OR,
            actions = listOf(Action("NOTIFY", "phone"))
        )
        
        engine.addRule(rule)
        
        // Should trigger because room matches
        val data1 = SensorData("s1", "HUMIDITY", 60.0, "percent", "garage")
        assertEquals(1, engine.evaluateRules(data1).size)
        
        // Should trigger because value > 80
        val data2 = SensorData("s2", "HUMIDITY", 85.0, "percent", "bedroom")
        assertEquals(1, engine.evaluateRules(data2).size)
        
        // Should not trigger
        val data3 = SensorData("s3", "HUMIDITY", 60.0, "percent", "bedroom")
        assertEquals(0, engine.evaluateRules(data3).size)
    }
    
    @Test
    fun `test priority-based evaluation`() {
        val lowPriorityRule = Rule(
            id = "low",
            name = "Low Priority",
            conditions = listOf(Condition("value", ConditionOperator.GREATER_THAN, 20.0)),
            actions = listOf(Action("LOW_ACTION", "d1")),
            priority = 1
        )
        
        val highPriorityRule = Rule(
            id = "high",
            name = "High Priority",
            conditions = listOf(Condition("value", ConditionOperator.GREATER_THAN, 20.0)),
            actions = listOf(Action("HIGH_ACTION", "d2")),
            priority = 10
        )
        
        engine.addRule(lowPriorityRule)
        engine.addRule(highPriorityRule)
        
        val data = SensorData("s1", "TEMPERATURE", 25.0, "celsius", "room")
        val actions = engine.evaluateRules(data)
        
        assertEquals(2, actions.size)
        // High priority should come first
        assertEquals("HIGH_ACTION", actions[0].actionType)
        assertEquals("LOW_ACTION", actions[1].actionType)
    }
    
    @Test
    fun `test disabled rule not evaluated`() {
        val rule = Rule(
            id = "disabled",
            name = "Disabled Rule",
            conditions = listOf(Condition("value", ConditionOperator.GREATER_THAN, 0.0)),
            actions = listOf(Action("SHOULD_NOT_TRIGGER", "device")),
            enabled = false
        )
        
        engine.addRule(rule)
        
        val data = SensorData("s1", "TEMPERATURE", 50.0, "celsius", "room")
        val actions = engine.evaluateRules(data)
        
        assertEquals(0, actions.size)
    }
    
    @Test
    fun `test multiple actions from single rule`() {
        val rule = Rule(
            id = "multi_action",
            name = "Multi Action Rule",
            conditions = listOf(Condition("sensorType", ConditionOperator.EQUALS, "MOTION")),
            actions = listOf(
                Action("TURN_ON_LIGHT", "light_01"),
                Action("START_RECORDING", "camera_01"),
                Action("SEND_NOTIFICATION", "phone")
            )
        )
        
        engine.addRule(rule)
        
        val data = SensorData("motion_sensor", "MOTION", 1.0, "detected", "hallway")
        val actions = engine.evaluateRules(data)
        
        assertEquals(3, actions.size)
    }
}