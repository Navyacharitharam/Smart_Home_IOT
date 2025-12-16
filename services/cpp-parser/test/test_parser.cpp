#include "sensor_parser.h"
#include <cassert>
#include <iostream>
#include <cstring>

using namespace SmartHome;

void test_json_parsing() {
    SensorParser parser;
    
    std::string json = R"({
        "deviceId": "test_sensor",
        "sensorType": "TEMPERATURE",
        "value": 22.5,
        "unit": "celsius",
        "timestamp": 1234567890,
        "room": "bedroom"
    })";
    
    SensorData data = parser.parse_json(json);
    
    assert(data.deviceId == "test_sensor");
    assert(data.sensorType == "TEMPERATURE");
    assert(data.value == 22.5);
    assert(data.unit == "celsius");
    assert(data.room == "bedroom");
    
    std::cout << "✓ JSON parsing test passed\n";
}

void test_binary_parsing() {
    SensorParser parser;
    
    // Create binary packet
    std::vector<uint8_t> binary_data;
    std::string deviceId = "sens01";
    
    // Device ID length (4 bytes)
    uint32_t idLen = deviceId.length();
    binary_data.push_back((idLen >> 24) & 0xFF);
    binary_data.push_back((idLen >> 16) & 0xFF);
    binary_data.push_back((idLen >> 8) & 0xFF);
    binary_data.push_back(idLen & 0xFF);
    
    // Device ID
    for (char c : deviceId) {
        binary_data.push_back(static_cast<uint8_t>(c));
    }
    
    // Sensor type (1 byte: 0=TEMP, 1=HUMIDITY, 2=MOTION)
    binary_data.push_back(0);
    
    // Value (8 bytes, double)
    double value = 25.5;
    uint64_t valueBytes;
    std::memcpy(&valueBytes, &value, sizeof(double));
    for (int i = 7; i >= 0; i--) {
        binary_data.push_back((valueBytes >> (i * 8)) & 0xFF);
    }
    
    // Timestamp (8 bytes)
    int64_t timestamp = 1698234567890;
    for (int i = 7; i >= 0; i--) {
        binary_data.push_back((timestamp >> (i * 8)) & 0xFF);
    }
    
    SensorData data = parser.parse_binary(binary_data);
    
    assert(data.deviceId == "sens01");
    assert(data.value == 25.5);
    
    std::cout << "✓ Binary parsing test passed\n";
}

void test_validation() {
    SensorParser parser;
    
    // Valid data
    SensorData validData;
    validData.deviceId = "sensor01";
    validData.sensorType = "TEMPERATURE";
    validData.value = 22.0;
    validData.unit = "celsius";
    validData.room = "living_room";
    validData.timestamp = 1698234567890;
    
    assert(parser.validate_packet(validData) == true);
    
    // Invalid data (out of range temperature)
    SensorData invalidData = validData;
    invalidData.value = 150.0;  // Too hot
    
    assert(parser.validate_packet(invalidData) == false);
    
    std::cout << "✓ Validation test passed\n";
}

void test_invalid_json() {
    SensorParser parser;
    
    std::string invalidJson = "{ invalid json }";
    
    try {
        parser.parse_json(invalidJson);
        assert(false);  // Should not reach here
    } catch (const std::exception&) {
        std::cout << "✓ Invalid JSON handling test passed\n";
    }
}

int main() {
    try {
        test_json_parsing();
        test_binary_parsing();
        test_validation();
        test_invalid_json();
        
        std::cout << "\n✓ All C++ parser tests passed!\n";
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "✗ Test failed: " << e.what() << "\n";
        return 1;
    }
}