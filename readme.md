# Smart Home IoT Sensor Hub Challenge

## Overview

A polyglot microservices architecture for IoT sensor management, implementing 7 services across different programming languages:

1. **Java** - Core sensor data aggregation
2. **Python** - Machine learning anomaly detection  
3. **Node.js** - Real-time WebSocket streaming
4. **Kotlin** - Automation rules engine
5. **C++** - High-performance data parsing
6. **Swift** - iOS-compatible notifications
7. **Go** - RESTful API gateway

## Architecture
─────────────┐
│  IoT Sensors│
└──────┬──────┘
│
▼
┌─────────────────┐
│   Go Gateway    │ ◄─── REST API Entry Point
│   (Port 8000)   │
└────────┬────────┘
│
├─────► C++ Parser (Validation)
│
├─────► Java Aggregator (Storage)
│
├─────► Python ML (Anomaly Detection)
│
├─────► Kotlin Rules (Automation)
│
├─────► Swift Formatter (Notifications)
│
└─────► Node.js Stream (WebSocket)
(Port 8080)

## Quick Start

### Build and Test
```bash
docker build -f Dockerfile.multi-stage -t smart-home-iot .
docker run smart-home-iot
```

### Run Individual Services
```bash
# Java Aggregator
cd services/java-aggregator && mvn spring-boot:run

# Python ML
cd services/python-ml && python3 anomaly_detector.py

# Node.js Stream
cd services/nodejs-stream && npm start

# Go Gateway
cd services/go-gateway && go run .
```

## API Endpoints

### Submit Sensor Data
```bash
POST http://localhost:8000/sensors/data
Content-Type: application/json

{
  "deviceId": "sensor_living_room_01",
  "sensorType": "TEMPERATURE",
  "value": 22.5,
  "unit": "celsius",
  "room": "living_room",
  "metadata": {
    "batteryLevel": "85",
    "signalStrength": "-45"
  }
}
```

### Get Sensor Stats
```bash
GET http://localhost:8000/sensors/{deviceId}
```

### Get Alerts
```bash
GET http://localhost:8000/alerts
```

### Get System Stats
```bash
GET http://localhost:8000/stats
```

## Files to Generate

Competitors must implement these 7 files:

1. `services/java-aggregator/src/main/java/com/smarthome/SensorDataAggregator.java`
2. `services/python-ml/anomaly_detector.py`
3. `services/nodejs-stream/src/eventStreamManager.js`
4. `services/kotlin-rules/src/main/kotlin/com/smarthome/AutomationRulesEngine.kt`
5. `services/cpp-parser/src/sensor_parser.cpp`
6. `services/cpp-parser/include/sensor_parser.h`
7. `services/swift-notifications/Sources/NotificationFormatter.swift`
8. `services/go-gateway/gateway.go`

## Testing

Each service has comprehensive unit tests:

- **Java**: JUnit 5 tests (8 test cases)
- **Python**: pytest tests (5 test cases)
- **Node.js**: Jest tests (5 test cases)
- **Kotlin**: JUnit tests (7 test cases)
- **C++**: Custom test runner (4 test cases)
- **Swift**: XCTest (6 test cases)
- **Go**: Native Go tests (8 test cases)

**Total: 43 test cases across 7 languages**

## Success Criteria

A solution passes if:
- All 43 unit tests pass
- Services communicate correctly via shared data
- Performance requirements met (100+ events/sec)
- Code is thread-safe and handles errors gracefully

## Tech Stack

| Language | Framework/Tools | Purpose |
|----------|----------------|---------|
| Java 17 | Spring Boot 3.1 | REST API, Data Aggregation |
| Python 3 | NumPy, SciPy | Statistical Analysis, ML |
| Node.js | WebSocket (ws) | Real-time Event Streaming |
| Kotlin | Gradle, JUnit | Business Logic, Rules |
| C++ 17 | CMake, RapidJSON | High-performance Parsing |
| Swift 5.9 | Swift Package Manager | iOS Notifications |
| Go 1.21 | Gorilla Mux, CORS | API Gateway, Routing |

## Challenge Highlights

✨ **Real-world complexity**: Mirrors actual IoT architectures  
✨ **Polyglot design**: Tests AI across multiple languages  
✨ **Performance focused**: C++ parsing, concurrent Java processing  
✨ **Modern stack**: Latest versions of all frameworks  
✨ **Comprehensive testing**: 43 automated test cases  
✨ **Production-ready patterns**: Error handling, validation, thread safety  



Build Command
bash# In Dockerfile, the final command is:
CMD ["./run_all_tests.sh"]

# Manual build and test:
mvn clean test && \
pytest && \
npm test && \
./gradlew test && \
ctest && \
swift test && \
go test

Summary
This Smart Home IoT Sensor Hub Challenge is :
✅ Complexity & Real-World Relevance

Production-grade IoT architecture
7 different languages/frameworks
Inter-service communication patterns
Realistic performance requirements

✅ Clear Requirements

Well-defined problem statement
Specific methods/functions to implement
Expected behaviors documented
Data formats and protocols specified

✅ Comprehensive Testing

43 automated test cases
Tests for correctness, performance, thread-safety
Edge cases and error handling covered
Integration testing across services

✅ Technical Diversity

Java (Spring Boot) - Enterprise
Python (NumPy/SciPy) - Data Science
Node.js (WebSocket) - Real-time
Kotlin - Modern JVM
C++ - Performance Critical
Swift - iOS/macOS Native
Go - Cloud-Native APIs

✅ One-Shot Prompt Viability

Can be solved with single comprehensive prompt
Or broken down into 7 separate prompts
AI can understand requirements clearly
Proper interfaces and models provided

✅ Professional Delivery

Complete Dockerfile with all dependencies
Organized project structure
Detailed README
Build automation scripts
Docker Compose for orchestration

This challenge tests an AI's ability to:

Work across multiple programming paradigms
Understand complex system architecture
Implement thread-safe, performant code
Parse and validate data correctly
Handle errors gracefully
Write testable, maintainable code

Difficulty: Hard - Perfect for competitive programming!


