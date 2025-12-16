#ifndef SENSOR_PARSER_H
#define SENSOR_PARSER_H

#include <string>
#include <vector>
#include <map>
#include <cstdint>

namespace SmartHome {

struct SensorData {
    std::string deviceId;
    std::string sensorType;
    double value;
    std::string unit;
    int64_t timestamp;
    std::string room;
    std::map<std::string, std::string> metadata;
};

class SensorParser {
public:
    SensorParser();
    ~SensorParser();
    
    // Parse JSON format sensor data
    SensorData parse_json(const std::string& json_str);
    
    // Parse binary format sensor data
    // Format: [4 bytes deviceId length][deviceId][1 byte type][8 bytes value][8 bytes timestamp]
    SensorData parse_binary(const std::vector<uint8_t>& binary_data);
    
    // Validate sensor data packet
    bool validate_packet(const SensorData& data);
    
private:
    bool validate_sensor_type(const std::string& type);
    bool validate_value_range(const std::string& type, double value);
    uint32_t calculate_checksum(const std::vector<uint8_t>& data);
};

} // namespace SmartHome

#endif // SENSOR_PARSER_H