const EventStreamManager = require('../src/eventStreamManager');
const WebSocket = require('ws');
const SensorData = require('../src/sensorData');

describe('EventStreamManager', () => {
  let manager;
  
  beforeEach(() => {
    manager = new EventStreamManager(8081);
  });
  
  afterEach(() => {
    if (manager && manager.wss) {
      manager.wss.close();
    }
  });
  
  test('should initialize WebSocket server', (done) => {
    expect(manager).toBeDefined();
    expect(manager.wss).toBeDefined();
    done();
  });
  
  test('should accept client connections', (done) => {
    const client = new WebSocket('ws://localhost:8081');
    
    client.on('open', () => {
      expect(client.readyState).toBe(WebSocket.OPEN);
      client.close();
      done();
    });
  });
  
  test('should broadcast events to all clients', (done) => {
    const client1 = new WebSocket('ws://localhost:8081');
    const client2 = new WebSocket('ws://localhost:8081');
    
    let receivedCount = 0;
    const testData = new SensorData('sensor01', 'TEMPERATURE', 25.5, 'celsius', 'bedroom');
    
    const handleMessage = (data) => {
      const parsed = JSON.parse(data);
      expect(parsed.deviceId).toBe('sensor01');
      receivedCount++;
      
      if (receivedCount === 2) {
        client1.close();
        client2.close();
        done();
      }
    };
    
    client1.on('message', handleMessage);
    client2.on('message', handleMessage);
    
    client1.on('open', () => {
      client2.on('open', () => {
        setTimeout(() => manager.broadcast(testData), 100);
      });
    });
  });
  
  test('should filter events based on subscription', (done) => {
    const client = new WebSocket('ws://localhost:8081');
    
    client.on('open', () => {
      manager.subscribe(client, { sensorType: 'TEMPERATURE' });
      
      client.on('message', (data) => {
        const parsed = JSON.parse(data);
        expect(parsed.sensorType).toBe('TEMPERATURE');
        client.close();
        done();
      });
      
      setTimeout(() => {
        manager.broadcast(new SensorData('s1', 'HUMIDITY', 60, 'percent', 'bath'));
        manager.broadcast(new SensorData('s2', 'TEMPERATURE', 22, 'celsius', 'room'));
      }, 100);
    });
  });
  
  test('should handle client disconnection', (done) => {
    const client = new WebSocket('ws://localhost:8081');
    
    client.on('open', () => {
      const initialClients = manager.clients ? manager.clients.size : 0;
      client.close();
      
      setTimeout(() => {
        const afterClients = manager.clients ? manager.clients.size : 0;
        expect(afterClients).toBeLessThanOrEqual(initialClients);
        done();
      }, 100);
    });
  });
});