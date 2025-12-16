// swift-tools-version:5.9
import PackageDescription

let package = Package(
    name: "NotificationFormatter",
    platforms: [
        .macOS(.v10_15)
    ],
    targets: [
        .executableTarget(
            name: "NotificationFormatter",
            path: "Sources"
        ),
        .testTarget(
            name: "NotificationFormatterTests",
            dependencies: ["NotificationFormatter"],
            path: "Tests"
        )
    ]
)