smart-home-iot/
├── docker-compose.yml
├── Dockerfile.multi-stage
├── shared/
│   ├── data/           # Shared data files for IPC
│   ├── queue/          # Message queue simulation
│   └── schemas/
│       └── sensor_data.schema.json
├── services/
│   ├── java-aggregator/
│   │   ├── pom.xml
│   │   └── src/
│   │       ├── main/java/com/smarthome/
│   │       │   ├── SmartHomeApplication.java
│   │       │   ├── SensorData.java
│   │       │   ├── SensorDataAggregator.java    [GENERATE]
│   │       │   └── AggregatorController.java
│   │       └── test/java/com/smarthome/
│   │           └── SensorDataAggregatorTest.java
│   │
│   ├── python-ml/
│   │   ├── requirements.txt
│   │   ├── anomaly_detector.py                  [GENERATE]
│   │   ├── sensor_data.py
│   │   └── test_anomaly_detector.py
│   │
│   ├── nodejs-stream/
│   │   ├── package.json
│   │   ├── src/
│   │   │   ├── eventStreamManager.js            [GENERATE]
│   │   │   ├── sensorData.js
│   │   │   └── server.js
│   │   └── test/
│   │       └── eventStreamManager.test.js
│   │
│   ├── kotlin-rules/
│   │   ├── build.gradle.kts
│   │   └── src/
│   │       ├── main/kotlin/com/smarthome/
│   │       │   ├── AutomationRulesEngine.kt     [GENERATE]
│   │       │   ├── SensorData.kt
│   │       │   └── Models.kt
│   │       └── test/kotlin/com/smarthome/
│   │           └── AutomationRulesEngineTest.kt
│   │
│   ├── cpp-parser/
│   │   ├── CMakeLists.txt
│   │   ├── include/
│   │   │   └── sensor_parser.h                  [GENERATE]
│   │   ├── src/
│   │   │   ├── sensor_parser.cpp                [GENERATE]
│   │   │   └── main.cpp
│   │   └── test/
│   │       └── test_parser.cpp
│   │
│   ├── swift-notifications/
│   │   ├── Package.swift
│   │   └── Sources/
│   │       ├── NotificationFormatter.swift      [GENERATE]
│   │       ├── Models.swift
│   │       └── main.swift
│   │   └── Tests/
│   │       └── NotificationFormatterTests.swift
│   │
│   └── go-gateway/
│       ├── go.mod
│       ├── gateway.go                           [GENERATE]
│       ├── models.go
│       ├── main.go
│       └── gateway_test.go
│
└── README.md