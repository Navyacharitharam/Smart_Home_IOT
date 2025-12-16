package main

import "time"

type SensorData struct {
    DeviceID   string            `json:"deviceId"`
    SensorType string            `json:"sensorType"`
    Value      float64           `json:"value"`
    Unit       string            `json:"unit"`
    Timestamp  int64             `json:"timestamp"`
    Room       string            `json:"room"`
    Metadata   map[string]string `json:"metadata,omitempty"`
}

type Alert struct {
    ID         string  `json:"id"`
    DeviceID   string  `json:"deviceId"`
    SensorType string  `json:"sensorType"`
    Value      float64 `json:"value"`
    Threshold  float64 `json:"threshold"`
    Room       string  `json:"room"`
    Severity   string  `json:"severity"`
    Timestamp  int64   `json:"timestamp"`
}

type StatsResponse struct {
    TotalDevices    int                       `json:"totalDevices"`
    ActiveDevices   int                       `json:"activeDevices"`
    DeviceStats     map[string]DeviceStats    `json:"deviceStats"`
    RoomStats       map[string]int            `json:"roomStats"`
}

type DeviceStats struct {
    DeviceID      string  `json:"deviceId"`
    Room          string  `json:"room"`
    SensorType    string  `json:"sensorType"`
    LastValue     float64 `json:"lastValue"`
    LastUpdated   int64   `json:"lastUpdated"`
    ReadingCount  int     `json:"readingCount"`
}

type APIResponse struct {
    Success bool        `json:"success"`
    Message string      `json:"message,omitempty"`
    Data    interface{} `json:"data,omitempty"`
}