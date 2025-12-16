from dataclasses import dataclass
from typing import Dict, Any
import time

@dataclass
class SensorData:
    device_id: str
    sensor_type: str
    value: float
    unit: str
    timestamp: int
    room: str
    metadata: Dict[str, Any]
    
    def __init__(self, device_id, sensor_type, value, unit, room, metadata=None):
        self.device_id = device_id
        self.sensor_type = sensor_type
        self.value = value
        self.unit = unit
        self.room = room
        self.timestamp = int(time.time() * 1000)
        self.metadata = metadata or {}