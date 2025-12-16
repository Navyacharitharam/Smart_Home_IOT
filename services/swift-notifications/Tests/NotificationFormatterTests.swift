import XCTest
@testable import NotificationFormatter

final class NotificationFormatterTests: XCTestCase {
    
    func testFormatCriticalAlert() {
        let alert = Alert(
            id: "test_001",
            deviceId: "sensor01",
            sensorType: "TEMPERATURE",
            value: 50.0,
            threshold: 30.0,
            room: "garage",
            severity: .critical,
            timestamp: 1698234567890
        )
        
        let notification = NotificationFormatter.formatAlert(alert: alert)
        
        XCTAssertTrue(notification.title.contains("Critical"))
        XCTAssertTrue(notification.body.contains("50"))
        XCTAssertTrue(notification.body.contains("garage"))
        XCTAssertEqual(notification.priority, 10)
    }
    
    func testFormatWarningAlert() {
        let alert = Alert(
            id: "test_002",
            deviceId: "sensor02",
            sensorType: "HUMIDITY",
            value: 85.0,
            threshold: 80.0,
            room: "bathroom",
            severity: .warning,
            timestamp: 1698234567890
        )
        
        let notification = NotificationFormatter.formatAlert(alert: alert)
        
        XCTAssertTrue(notification.title.contains("Warning"))
        XCTAssertEqual(notification.priority, 5)
    }
    
    func testFormatInfoAlert() {
        let alert = Alert(
            id: "test_003",
            deviceId: "sensor03",
            sensorType: "MOTION",
            value: 1.0,
            threshold: 0.0,
            room: "hallway",
            severity: .info,
            timestamp: 1698234567890
        )
        
        let notification = NotificationFormatter.formatAlert(alert: alert)
        
        XCTAssertEqual(notification.priority, 1)
        XCTAssertEqual(notification.category, "motion")
    }
    
    func testGenerateTitle() {
        let criticalTitle = NotificationFormatter.generateTitle(
            sensorType: "TEMPERATURE",
            severity: "critical"
        )
        XCTAssertTrue(criticalTitle.contains("Critical"))
        XCTAssertTrue(criticalTitle.contains("Temperature"))
        
        let warningTitle = NotificationFormatter.generateTitle(
            sensorType: "HUMIDITY",
            severity: "warning"
        )
        XCTAssertTrue(warningTitle.contains("Warning"))
    }
    
    func testGenerateBody() {
        let body = NotificationFormatter.generateBody(
            value: 35.5,
            threshold: 30.0,
            room: "bedroom"
        )
        
        XCTAssertTrue(body.contains("35.5"))
        XCTAssertTrue(body.contains("30"))
        XCTAssertTrue(body.contains("bedroom"))
    }
    
    func testPriorityLevels() {
        let critical = Alert(id: "1", deviceId: "s1", sensorType: "TEMP", value: 50, threshold: 30, room: "r1", severity: .critical, timestamp: 0)
        let warning = Alert(id: "2", deviceId: "s2", sensorType: "TEMP", value: 32, threshold: 30, room: "r2", severity: .warning, timestamp: 0)
        let info = Alert(id: "3", deviceId: "s3", sensorType: "MOTION", value: 1, threshold: 0, room: "r3", severity: .info, timestamp: 0)
        
        let n1 = NotificationFormatter.formatAlert(alert: critical)
        let n2 = NotificationFormatter.formatAlert(alert: warning)
        let n3 = NotificationFormatter.formatAlert(alert: info)
        
        XCTAssertTrue(n1.priority > n2.priority)
        XCTAssertTrue(n2.priority > n3.priority)
    }
}