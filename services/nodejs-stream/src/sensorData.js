class SensorData {
  constructor(deviceId, sensorType, value, unit, room, metadata = {}) {
    this.deviceId = deviceId;
    this.sensorType = sensorType;
    this.value = value;
    this.unit = unit;
    this.room = room;
    this.timestamp = Date.now();
    this.metadata = metadata;
  }
}

module.exports = SensorData;