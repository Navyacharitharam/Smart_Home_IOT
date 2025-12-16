package com.smarthome;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class SensorDataAggregatorTest {

    private SensorDataAggregator aggregator;

    @BeforeEach
    void setUp() {
        aggregator = new SensorDataAggregator();
    }

    @Test
    void testProcessSensorData() {
        SensorData data = new SensorData("sensor01", "TEMPERATURE", 25.5, "celsius", "living_room");
        aggregator.processSensorData(data);
        
        Map<String, Object> stats = aggregator.getDeviceStats("sensor01");
        assertNotNull(stats);
        assertEquals("sensor01", stats.get("deviceId"));
    }

    @Test
    void testRollingAverage() {
        for (int i = 0; i < 15; i++) {
            SensorData data = new SensorData("sensor01", "TEMPERATURE", 20.0 + i, "celsius", "bedroom");
            aggregator.processSensorData(data);
        }
        
        Map<String, Object> stats = aggregator.getDeviceStats("sensor01");
        assertNotNull(stats);
        assertTrue(stats.containsKey("rollingAverage"));
        
        double avg = (Double) stats.get("rollingAverage");
        assertTrue(avg > 28 && avg < 30); // Last 10 values: 24-33, avg ~28.5
    }

    @Test
    void testTemperatureThresholdAlert() {
        SensorData data = new SensorData("sensor02", "TEMPERATURE", 35.0, "celsius", "garage");
        aggregator.processSensorData(data);
        
        List<String> alerts = aggregator.getAlerts();
        assertTrue(alerts.stream().anyMatch(alert -> alert.contains("sensor02") && alert.contains("temperature")));
    }

    @Test
    void testHumidityThresholdAlert() {
        SensorData data = new SensorData("sensor03", "HUMIDITY", 85.0, "percent", "bathroom");
        aggregator.processSensorData(data);
        
        List<String> alerts = aggregator.getAlerts();
        assertTrue(alerts.stream().anyMatch(alert -> alert.contains("sensor03") && alert.contains("humidity")));
    }

    @Test
    void testMultipleDevices() {
        SensorData data1 = new SensorData("sensor01", "TEMPERATURE", 22.0, "celsius", "living_room");
        SensorData data2 = new SensorData("sensor02", "HUMIDITY", 60.0, "percent", "bedroom");
        
        aggregator.processSensorData(data1);
        aggregator.processSensorData(data2);
        
        assertNotNull(aggregator.getDeviceStats("sensor01"));
        assertNotNull(aggregator.getDeviceStats("sensor02"));
    }

    @Test
    void testNonExistentDevice() {
        Map<String, Object> stats = aggregator.getDeviceStats("nonexistent");
        assertNull(stats);
    }

    @Test
    void testThreadSafety() throws InterruptedException {
        Thread[] threads = new Thread[10];
        for (int i = 0; i < 10; i++) {
            final int threadId = i;
            threads[i] = new Thread(() -> {
                for (int j = 0; j < 100; j++) {
                    SensorData data = new SensorData(
                        "sensor" + (threadId % 3), 
                        "TEMPERATURE", 
                        20.0 + j, 
                        "celsius", 
                        "room" + threadId
                    );
                    aggregator.processSensorData(data);
                }
            });
            threads[i].start();
        }
        
        for (Thread thread : threads) {
            thread.join();
        }
        
        // Verify no concurrent modification exceptions occurred
        assertNotNull(aggregator.getDeviceStats("sensor0"));
        assertNotNull(aggregator.getDeviceStats("sensor1"));
        assertNotNull(aggregator.getDeviceStats("sensor2"));
    }
}