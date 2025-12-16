Build a complete Smart Home IoT Sensor Hub with 7 microservices in different languages:

1. JAVA (services/java-aggregator/src/main/java/com/smarthome/SensorDataAggregator.java):
- @Service annotated Spring Boot class
- ConcurrentHashMap to store device data by deviceId
- Methods: processSensorData(SensorData data), getDeviceStats(String deviceId), getAlerts()
- Calculate 10-reading rolling average for temperature/humidity
- Detect threshold violations: temp>30C, humidity>80%
- Thread-safe implementation

2. PYTHON (services/python-ml/anomaly_detector.py):
- Class AnomalyDetector with numpy/scipy for statistics
- detect_anomalies(sensor_data_list) - calculate z-scores, flag outliers beyond 2 std devs
- train_baseline(historical_data) - establish mean/std for each sensor
- Detect: sudden spikes (>3σ), sensor failures (no data), unusual patterns
- Return list of dicts with anomaly details

3. NODE.JS (services/nodejs-stream/src/eventStreamManager.js):
- EventStreamManager class using 'ws' WebSocket library
- Constructor initializes WebSocket server on port 8080
- broadcast(event) sends to all connected clients
- subscribe(client, filters) registers client with room/sensor filters
- unsubscribe(client) removes client
- Handle connection/disconnection events

4. KOTLIN (services/kotlin-rules/src/main/kotlin/com/smarthome/AutomationRulesEngine.kt):
- data class Rule with conditions, actions, priority
- AutomationRulesEngine class with mutableListOf<Rule>
- addRule(rule: Rule), removeRule(ruleId: String)
- evaluateRules(sensorData: SensorData): List<Action> - check conditions, return triggered actions
- Support AND/OR logic in conditions
- Priority-based evaluation (higher priority first)

5. C++ (services/cpp-parser/src/sensor_parser.cpp + sensor_parser.h):
- Header: class SensorParser with public methods parse_json, parse_binary, validate_packet
- Implementation: use RapidJSON for JSON parsing
- parse_binary() interprets custom binary format (4 bytes deviceId, 1 byte type, 8 bytes value, 8 bytes timestamp)
- validate_packet() checks ranges, checksums
- Return unified SensorData struct
- Handle errors with exceptions

6. SWIFT (services/swift-notifications/Sources/NotificationFormatter.swift):
- struct NotificationFormatter with static methods
- formatAlert(alert: Alert) -> UserNotification
- generateTitle(sensorType: String, severity: String) -> String
- generateBody(value: Double, threshold: Double, room: String) -> String
- Support priority levels: critical, warning, info
- English templates provided in code

7. GO (services/go-gateway/gateway.go):
- package main with net/http and gorilla/mux
- APIGateway struct with router *mux.Router
- SetupRoutes() registers: POST /sensors/data, GET /sensors/{id}, GET /alerts, GET /stats
- Each handler calls appropriate service (HTTP or file-based IPC)
- CORS middleware enabled
- JSON request/response handling
- Error handling with proper status codes

Ensure all services follow the shared SensorData schema and communicate via /shared/data directory for this demo.