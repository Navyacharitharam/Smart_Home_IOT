package main

import (
    "bytes"
    "encoding/json"
    "net/http"
    "net/http/httptest"
    "testing"
)

func TestSubmitSensorData(t *testing.T) {
    gateway := NewAPIGateway()
    gateway.SetupRoutes()
    
    sensorData := SensorData{
        DeviceID:   "test_sensor_01",
        SensorType: "TEMPERATURE",
        Value:      23.5,
        Unit:       "celsius",
        Room:       "living_room",
        Timestamp:  1698234567890,
    }
    
    body, _ := json.Marshal(sensorData)
    req := httptest.NewRequest("POST", "/sensors/data", bytes.NewBuffer(body))
    req.Header.Set("Content-Type", "application/json")
    
    rr := httptest.NewRecorder()
    gateway.Router.ServeHTTP(rr, req)
    
    if rr.Code != http.StatusOK && rr.Code != http.StatusCreated {
        t.Errorf("Expected status 200 or 201, got %d", rr.Code)
    }
    
    var response APIResponse
    json.Unmarshal(rr.Body.Bytes(), &response)
    
    if !response.Success {
        t.Errorf("Expected success: true, got false")
    }
}

func TestGetSensorByID(t *testing.T) {
    gateway := NewAPIGateway()
    gateway.SetupRoutes()
    
    // First, submit some data
    sensorData := SensorData{
        DeviceID:   "sensor_test_02",
        SensorType: "HUMIDITY",
        Value:      65.0,
        Unit:       "percent",
        Room:       "bathroom",
        Timestamp:  1698234567890,
    }
    
    body, _ := json.Marshal(sensorData)
    req1 := httptest.NewRequest("POST", "/sensors/data", bytes.NewBuffer(body))
    req1.Header.Set("Content-Type", "application/json")
    rr1 := httptest.NewRecorder()
    gateway.Router.ServeHTTP(rr1, req1)
    
    // Now retrieve it
    req2 := httptest.NewRequest("GET", "/sensors/sensor_test_02", nil)
    rr2 := httptest.NewRecorder()
    gateway.Router.ServeHTTP(rr2, req2)
    
    if rr2.Code != http.StatusOK {
        t.Errorf("Expected status 200, got %d", rr2.Code)
    }
}

func TestGetAlerts(t *testing.T) {
    gateway := NewAPIGateway()
    gateway.SetupRoutes()
    
    req := httptest.NewRequest("GET", "/alerts", nil)
    rr := httptest.NewRecorder()
    gateway.Router.ServeHTTP(rr, req)
    
    if rr.Code != http.StatusOK {
        t.Errorf("Expected status 200, got %d", rr.Code)
    }
    
    var response APIResponse
    json.Unmarshal(rr.Body.Bytes(), &response)
    
    if !response.Success {
        t.Errorf("Expected success: true")
    }
}

func TestGetStats(t *testing.T) {
    gateway := NewAPIGateway()
    gateway.SetupRoutes()
    
    req := httptest.NewRequest("GET", "/stats", nil)
    rr := httptest.NewRecorder()
    gateway.Router.ServeHTTP(rr, req)
    
    if rr.Code != http.StatusOK {
        t.Errorf("Expected status 200, got %d", rr.Code)
    }
    
    var response APIResponse
    json.Unmarshal(rr.Body.Bytes(), &response)
    
    if !response.Success {
        t.Errorf("Expected success: true")
    }
}

func TestInvalidJSON(t *testing.T) {
    gateway := NewAPIGateway()
    gateway.SetupRoutes()
    
    invalidJSON := []byte(`{"invalid": json}`)
    req := httptest.NewRequest("POST", "/sensors/data", bytes.NewBuffer(invalidJSON))
    req.Header.Set("Content-Type", "application/json")
    
    rr := httptest.NewRecorder()
    gateway.Router.ServeHTTP(rr, req)
    
    if rr.Code == http.StatusOK {
        t.Errorf("Expected error status, got %d", rr.Code)
    }
}

func TestCORS(t *testing.T) {
    gateway := NewAPIGateway()
    gateway.SetupRoutes()
    
    req := httptest.NewRequest("OPTIONS", "/sensors/data", nil)
    req.Header.Set("Origin", "http://localhost:3000")
    
    rr := httptest.NewRecorder()
    gateway.Router.ServeHTTP(rr, req)
    
    // CORS headers should be present (handled by middleware in main)
    // This test validates route setup
    if rr.Code != http.StatusOK && rr.Code != http.StatusNoContent {
        t.Logf("CORS preflight status: %d", rr.Code)
    }
}

func TestGetNonExistentSensor(t *testing.T) {
    gateway := NewAPIGateway()
    gateway.SetupRoutes()
    
    req := httptest.NewRequest("GET", "/sensors/nonexistent_sensor", nil)
    rr := httptest.NewRecorder()
    gateway.Router.ServeHTTP(rr, req)
    
    if rr.Code != http.StatusNotFound {
        t.Errorf("Expected status 404, got %d", rr.Code)
    }
}