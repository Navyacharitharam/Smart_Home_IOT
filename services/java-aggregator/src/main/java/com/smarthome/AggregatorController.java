package com.smarthome;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/aggregator")
public class AggregatorController {
    
    @Autowired
    private SensorDataAggregator aggregator;

    @PostMapping("/process")
    public ResponseEntity<String> processSensorData(@RequestBody SensorData data) {
        aggregator.processSensorData(data);
        return ResponseEntity.ok("Processed");
    }

    @GetMapping("/stats/{deviceId}")
    public ResponseEntity<Map<String, Object>> getDeviceStats(@PathVariable String deviceId) {
        Map<String, Object> stats = aggregator.getDeviceStats(deviceId);
        if (stats == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(stats);
    }

    @GetMapping("/alerts")
    public ResponseEntity<List<String>> getAlerts() {
        return ResponseEntity.ok(aggregator.getAlerts());
    }
}