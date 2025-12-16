package com.smarthome;

import java.util.HashMap;
import java.util.Map;

public class SensorData {
    private String deviceId;
    private String sensorType;
    private double value;
    private String unit;
    private long timestamp;
    private String room;
    private Map<String, Object> metadata;

    public SensorData() {
        this.metadata = new HashMap<>();
        this.timestamp = System.currentTimeMillis();
    }

    public SensorData(String deviceId, String sensorType, double value, String unit, String room) {
        this();
        this.deviceId = deviceId;
        this.sensorType = sensorType;
        this.value = value;
        this.unit = unit;
        this.room = room;
    }

    // Getters and Setters
    public String getDeviceId() { return deviceId; }
    public void setDeviceId(String deviceId) { this.deviceId = deviceId; }
    
    public String getSensorType() { return sensorType; }
    public void setSensorType(String sensorType) { this.sensorType = sensorType; }
    
    public double getValue() { return value; }
    public void setValue(double value) { this.value = value; }
    
    public String getUnit() { return unit; }
    public void setUnit(String unit) { this.unit = unit; }
    
    public long getTimestamp() { return timestamp; }
    public void setTimestamp(long timestamp) { this.timestamp = timestamp; }
    
    public String getRoom() { return room; }
    public void setRoom(String room) { this.room = room; }
    
    public Map<String, Object> getMetadata() { return metadata; }
    public void setMetadata(Map<String, Object> metadata) { this.metadata = metadata; }
}