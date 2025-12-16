import Foundation

func main() {
    let formatter = NotificationFormatter()
    
    // Example alerts
    let criticalAlert = Alert(
        id: "alert_001",
        deviceId: "sensor_kitchen_01",
        sensorType: "TEMPERATURE",
        value: 85.0,
        threshold: 30.0,
        room: "kitchen",
        severity: .critical,
        timestamp: Int64(Date().timeIntervalSince1970 * 1000)
    )
    
    let warningAlert = Alert(
        id: "alert_002",
        deviceId: "sensor_bathroom_01",
        sensorType: "HUMIDITY",
        value: 82.0,
        threshold: 80.0,
        room: "bathroom",
        severity: .warning,
        timestamp: Int64(Date().timeIntervalSince1970 * 1000)
    )
    
    // Format notifications
    let notification1 = NotificationFormatter.formatAlert(alert: criticalAlert)
    let notification2 = NotificationFormatter.formatAlert(alert: warningAlert)
    
    print("Critical Notification:")
    print("  Title: \(notification1.title)")
    print("  Body: \(notification1.body)")
    print("  Priority: \(notification1.priority)\n")
    
    print("Warning Notification:")
    print("  Title: \(notification2.title)")
    print("  Body: \(notification2.body)")
    print("  Priority: \(notification2.priority)")
}

main()