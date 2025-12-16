Smart Home IoT Sensor Hub Challenge
Problem Difficulty: Hard

Problem Statement
You are building a Smart Home IoT Sensor Hub that processes data from multiple IoT devices (temperature sensors, motion detectors, smart lights, door sensors, etc.) and provides real-time monitoring, automation rules, and data analytics.
The system is a polyglot microservices architecture where different components are written in different languages, simulating a real-world IoT ecosystem.
System Architecture
Your task is to implement the missing components across 7 different languages:

Java - Core sensor data aggregation service
Python - Machine learning anomaly detection
Node.js (JavaScript) - Real-time WebSocket event streaming
Kotlin - Android-ready automation rules engine
C++ - High-performance sensor data parser
Swift - iOS-compatible notification formatter
Go - RESTful API gateway and router

What You Need to Build
1. Java: SensorDataAggregator
File: services/java-aggregator/src/main/java/com/smarthome/SensorDataAggregator.java

Process incoming sensor readings from multiple device types
Calculate rolling averages for temperature/humidity (last 10 readings)
Detect threshold violations (temp > 30°C, humidity > 80%)
Store aggregated data in memory with timestamps
Expose methods: processSensorData(), getDeviceStats(), getAlerts()

2. Python: AnomalyDetector
File: services/python-ml/anomaly_detector.py

Implement a simple anomaly detection algorithm using statistical methods
Calculate z-scores for sensor readings (mean ± 2 standard deviations)
Detect patterns: sudden spikes, unusual quiet periods, sensor failures
Function: detect_anomalies(sensor_data_list) returns list of anomalies
Function: train_baseline(historical_data) establishes normal ranges

3. Node.js: EventStreamManager
File: services/nodejs-stream/src/eventStreamManager.js

Create WebSocket server for real-time event broadcasting
Subscribe clients to specific sensor types or rooms
Implement event filtering and routing logic
Handle client connections/disconnections gracefully
Export class: EventStreamManager with methods broadcast(), subscribe(), unsubscribe()

4. Kotlin: AutomationRulesEngine
File: services/kotlin-rules/src/main/kotlin/com/smarthome/AutomationRulesEngine.kt

Define and evaluate automation rules (IF-THEN logic)
Example: "IF motion detected AND time > 10pm THEN turn on lights"
Support multiple conditions (AND/OR operators)
Rule evaluation with priority system
Functions: addRule(), evaluateRules(), executeActions()

5. C++: SensorDataParser
File: services/cpp-parser/src/sensor_parser.cpp and sensor_parser.h

Parse binary sensor data packets efficiently
Support multiple protocols: JSON, Binary (custom format), CSV
Validate data integrity (checksums, ranges)
Convert to unified internal format
Functions: parse_json(), parse_binary(), validate_packet()

6. Swift: NotificationFormatter
File: services/swift-notifications/Sources/NotificationFormatter.swift

Format alerts for iOS/macOS push notifications
Generate user-friendly messages from sensor events
Support localization (English, Spanish templates provided)
Priority-based formatting (critical, warning, info)
Functions: formatAlert(), generateTitle(), generateBody()

7. Go: APIGateway
File: services/go-gateway/gateway.go

RESTful API router that orchestrates all services
Endpoints for sensor data submission, queries, and alerts
Request validation and error handling
CORS support for web clients
Routes: POST /sensors/data, GET /sensors/{id}, GET /alerts, GET /stats

Inter-Service Communication
Services communicate via:

HTTP REST calls (Go Gateway → other services)
Shared data directory: /shared/data/ (JSON files for demo purposes)
Message queue simulation: Files in /shared/queue/ processed sequentially

Data Format Example
json{
  "deviceId": "sensor_living_room_01",
  "sensorType": "TEMPERATURE",
  "value": 22.5,
  "unit": "celsius",
  "timestamp": 1698234567890,
  "room": "living_room",
  "metadata": {
    "batteryLevel": 85,
    "signalStrength": -45
  }
}
Expected Behavior

Sensor data arrives at Go Gateway
C++ parser validates and transforms data
Java aggregator processes and stores data
Python ML detects anomalies in patterns
Kotlin rules engine evaluates automation triggers
Node.js streams events to connected clients
Swift formatter creates notifications for alerts

Performance Requirements

Handle 100+ sensor events per second
Parse and validate data in < 5ms (C++)
Detect anomalies in real-time (Python)
WebSocket latency < 50ms (Node.js)

Hints

Each service has stub files with interfaces defined
Check the shared/schemas/ directory for data contracts
Unit tests validate each service independently
Integration tests verify cross-service communication
Look at docker-compose.yml to understand service relationships
The provided SensorData model classes are consistent across languages

This is a complex, real-world problem. Break it down service by service!