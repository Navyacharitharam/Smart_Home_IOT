const EventStreamManager = require('./eventStreamManager');
const SensorData = require('./sensorData');

const manager = new EventStreamManager(8080);

// Simulate sensor events
setInterval(() => {
  const event = new SensorData(
    'sensor_' + Math.floor(Math.random() * 5),
    'TEMPERATURE',
    20 + Math.random() * 10,
    'celsius',
    'living_room'
  );
  manager.broadcast(event);
}, 2000);

console.log('EventStreamManager running on port 8080');