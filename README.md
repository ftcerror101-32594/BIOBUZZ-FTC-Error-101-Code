<div align="center">
  <img src="doc/media/banner.svg" alt="FTC ERROR 101 BIOBUZZ" style="border-radius: 12px;" />
</div>

<h1 align="center">Welcome to the BIOBUZZ FTC Error 101 team repository!</h1>

This project contains the code used to build and operate our FIRST Tech Challenge robot for the 2026-2027 competition season.

This repo is based on the official FTC SDK and includes both the standard FTC framework and our team-specific code for robot control, autonomous routines, teleop behavior, vision, and tuning.

## Team Information

- **Team Name**: BIOBUZZ FTC Error 101
- **Team Number**: 32594
- **Program**: FIRST Tech Challenge
- **Season**: 2026-2027

---

## Repository Structure

```text
BIOBUZZ-FTC-Error-101-Code/
├── FtcRobotController/          # FTC SDK base project
│   └── src/main/java/...        # Standard FTC robot controller code
├── TeamCode/                    # Team custom code
│   └── src/main/java/org/firstinspires/ftc/teamcode/
│       ├── auto/                # Basic / Timed Autonomous OpModes
│       │   ├── AutoBackStupid.java
│       │   └── AutoStupid.java
│       ├── pedro/               # Pedro Pathing Autonomous System
│       │   ├── Constants.java   # Localizer, Mecanum & Foresight configs
│       │   ├── MainPathBlue.java# Main Blue Alliance 7-step auto path
│       │   ├── MainPathRed.java # Main Red Alliance 7-step auto path
│       │   ├── Paths.java       # Trajectory factory methods (Lines & Curves)
│       │   ├── Poses.java       # Field waypoints, control points & @Configurable poses
│       │   ├── Guide.md         # Pedro Pathing & Visualizer complete guide
│       │   └── procedures/      # Automated tuners (Pinpoint, Mecanum, OTOS, etc.)
│       ├── TeleOp/              # Driver-Controlled TeleOp OpModes
│       │   ├── RobotHardware.java# Central hardware map definitions
│       │   ├── TeleOpMain.java   # Primary TeleOp driver control
│       │   └── TeleOpMainRed.java# Primary Red Alliance TeleOp
│       └── vision/              # Hive Cell Vision, AprilTags & Pipelines
│           ├── AprilTagConfig.java          # Live dashboard settings
│           ├── AprilTagDashboardOpMode.java # Live HTTP tuning dashboard OpMode
│           ├── AprilTagDashboardServer.java # Multi-threaded HTTP server (port 8080/8082)
│           ├── AprilTagTargeting.java       # Target scoring & alliance filtering rules
│           ├── AprilTagTelemetryOpMode.java # Telemetry-only camera verification
│           ├── BallBlobPipeline.java        # OpenCV pipeline for ball detection
│           ├── LimelightBridge.java         # Limelight 3A to AprilTag bridge
│           └── UpsideDownFlipProcessor.java # 180° camera flip processor
├── gradle/                      # Gradle configuration files
├── build.gradle
├── settings.gradle
├── README.md
└── LICENSE
```

---

## Key Development Areas

### 1. Pedro Pathing Autonomous (`pedro/`)
- Advanced holonomic path-following system using Pinpoint localizer and Foresight algorithm.
- Modular waypoint system ([Poses.java](file:///C:/Users/mahbo/StudioProjects/BIOBUZZ-FTC-Error-101-Code/TeamCode/src/main/java/org/firstinspires/ftc/teamcode/pedro/Poses.java)) and trajectory builders ([Paths.java](file:///C:/Users/mahbo/StudioProjects/BIOBUZZ-FTC-Error-101-Code/TeamCode/src/main/java/org/firstinspires/ftc/teamcode/pedro/Paths.java)).
- Live pose tuning via **FTC Dashboard** (`@Configurable`).
- Complete visualizer and design guide available in [Guide.md](file:///C:/Users/mahbo/StudioProjects/BIOBUZZ-FTC-Error-101-Code/TeamCode/src/main/java/org/firstinspires/ftc/teamcode/pedro/Guide.md).

### 2. Vision & AprilTag Dashboard (`vision/`)
- Live HTTP web tuning dashboard served directly from the Robot Controller on `http://192.168.43.1:8080`.
- Supports both USB webcams and **Limelight 3A** vision cameras.
- Adjust exposure, gain, decimation, alliance filtering, and tag size live on the pit field without recompiling code.

### 3. Driver Controls (`TeleOp/`)
- Driver-centric mecanum drive control, gamepad mappings, intake/outtake controls, and hardware state management.

---

## Getting Started

### Prerequisites

- Android Studio Narwhal 3 Feature Drop or newer
- FTC SDK dependencies available through Gradle
- Configured FTC Robot Controller and Driver Station

### Clone the Repository

```bash
git clone https://github.com/ftcerror101-32594/BIOBUZZ-FTC-Error-101-Code.git
```

Open the project in Android Studio and allow Gradle to sync dependencies.

---

## Useful Resources

- [FIRST Tech Challenge Documentation](https://ftc-docs.firstinspires.org/)
- [Pedro Pathing Documentation](https://pedropathing.com/)
- [FTC Javadoc](https://javadoc.io/doc/org.firstinspires.ftc)

---

BIOBUZZ FTC Error 101 (#32594)
