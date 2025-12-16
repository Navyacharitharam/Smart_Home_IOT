import Foundation

struct SensorData: Codable {
    let deviceId: String
    let sensorType: String
    let value: Double
    let unit: String
    let timestamp: Int64
    let room: String
    let metadata: [String: String]?
}

struct Alert: Codable {
    let id: String
    let deviceId: String
    let sensorType: String
    let value: Double
    let threshold: Double
    let room: String
    let severity: AlertSeverity
    let timestamp: Int64
}

enum AlertSeverity: String, Codable {
    case critical
    case warning
    case info
}

struct UserNotification: Codable {
    let title: String
    let body: String
    let priority: Int
    let timestamp: Int64
    let category: String
}