#include "sensor_parser.h"
#include <iostream>
#include <fstream>
#include <sstream>

using namespace SmartHome;

int main() {
    SensorParser parser;
    
    // Example JSON parsing
    std::string json_example = R"({
        "deviceId": "sensor_kitchen_01",
        "sensorType": "TEMPERATURE",
        "value": 23.5,
        "unit": "celsius",
        "timestamp": 1698234567890,
        "room": "kitchen",
        "metadata": {
            "batteryLevel": "90",
            "signalStrength": "-42"
        }
    })";
    
    try {
        SensorData data = parser.parse_json(json_example);
        
        if (parser.validate_packet(data)) {
            std::cout << "Valid sensor data parsed:\n";
            std::cout << "  Device: " << data.deviceId << "\n";
            std::cout << "  Type: " << data.sensorType << "\n";
            std::cout << "  Value: " << data.value << " " << data.unit << "\n";
            std::cout << "  Room: " << data.room << "\n";
        } else {
            std::cerr << "Invalid sensor data!\n";
        }
    } catch (const std::exception& e) {
        std::cerr << "Parse error: " << e.what() << "\n";
    }
    
    return 0;
}