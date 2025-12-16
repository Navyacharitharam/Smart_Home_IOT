import unittest
from anomaly_detector import AnomalyDetector
from sensor_data import SensorData

class TestAnomalyDetector(unittest.TestCase):
    
    def setUp(self):
        self.detector = AnomalyDetector()
    
    def test_train_baseline(self):
        historical_data = [
            SensorData("sensor01", "TEMPERATURE", 20.0 + i * 0.5, "celsius", "living_room")
            for i in range(100)
        ]
        self.detector.train_baseline(historical_data)
        self.assertIn("sensor01_TEMPERATURE", self.detector.baselines)
    
    def test_detect_spike_anomaly(self):
        # Train with normal data
        historical_data = [
            SensorData("sensor01", "TEMPERATURE", 22.0, "celsius", "bedroom")
            for _ in range(50)
        ]
        self.detector.train_baseline(historical_data)
        
        # Test with spike
        test_data = [SensorData("sensor01", "TEMPERATURE", 50.0, "celsius", "bedroom")]
        anomalies = self.detector.detect_anomalies(test_data)
        
        self.assertTrue(len(anomalies) > 0)
        self.assertEqual(anomalies[0]['type'], 'spike')
    
    def test_no_anomaly_in_normal_data(self):
        historical_data = [
            SensorData("sensor02", "HUMIDITY", 60.0 + i * 0.1, "percent", "bathroom")
            for i in range(100)
        ]
        self.detector.train_baseline(historical_data)
        
        test_data = [SensorData("sensor02", "HUMIDITY", 62.0, "percent", "bathroom")]
        anomalies = self.detector.detect_anomalies(test_data)
        
        self.assertEqual(len(anomalies), 0)
    
    def test_multiple_sensors(self):
        historical_data = []
        for sensor_id in ["sensor01", "sensor02", "sensor03"]:
            for i in range(30):
                historical_data.append(
                    SensorData(sensor_id, "TEMPERATURE", 20.0 + i * 0.2, "celsius", "room")
                )
        
        self.detector.train_baseline(historical_data)
        self.assertEqual(len(self.detector.baselines), 3)
    
    def test_sensor_failure_detection(self):
        # Train baseline
        historical_data = [
            SensorData("sensor04", "TEMPERATURE", 22.0, "celsius", "kitchen")
            for _ in range(50)
        ]
        self.detector.train_baseline(historical_data)
        
        # Simulate sensor failure with unrealistic value
        test_data = [SensorData("sensor04", "TEMPERATURE", -999.0, "celsius", "kitchen")]
        anomalies = self.detector.detect_anomalies(test_data)
        
        self.assertTrue(len(anomalies) > 0)

if __name__ == '__main__':
    unittest.main()