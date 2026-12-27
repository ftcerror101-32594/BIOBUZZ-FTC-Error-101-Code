# TeamCode Architecture & Package Structure

Welcome to the **BIOBUZZ FTC Error 101** TeamCode module. This directory contains all custom software for our robot controller app, organized cleanly into functional packages.

---

## Package Overview

```text
org.firstinspires.ftc.teamcode/
├── auto/                            # Timed / Basic Autonomous OpModes
│   ├── AutoBackStupid.java          # Basic timed autonomous routine (Back)
│   └── AutoStupid.java              # Basic timed autonomous routine
│
├── pedro/                           # Pedro Pathing Navigation & Trajectories
│   ├── Constants.java               # Pedro Pathing motor, drivetrain & localizer configs
│   ├── MainPathBlue.java            # Main Blue Alliance 7-step autonomous path
│   ├── MainPathRed.java             # Main Red Alliance 7-step autonomous path
│   ├── Paths.java                   # Trajectory factory methods (Line & Bezier Curves)
│   ├── Poses.java                   # Field waypoints, control points & @Configurable poses
│   ├── RedPathBasic.java            # Basic Red Pedro path routine
│   ├── Tuning.java                  # Tuning parameters for Pedro Pathing
│   ├── Guide.md                     # Pedro Pathing & Visualizer complete guide
│   └── procedures/                  # Automated tuner routines (Pinpoint, Mecanum, OTOS, etc.)
│       ├── AutoOffsets.java
│       ├── ForesightTuner.java
│       ├── MecanumTuner.java
│       ├── OTOSTuner.java
│       ├── OctoQuadTuner.java
│       ├── PinpointTuner.java
│       ├── Tests.java
│       ├── ThreeWheelIMUTuner.java
│       ├── ThreeWheelTuner.java
│       └── TwoWheelTuner.java
│
├── TeleOp/                          # Driver-Controlled TeleOp OpModes
│   ├── MainIMU.java                 # IMU orientation test OpMode
│   ├── RobotHardware.java           # Central hardware map definitions & motor initializations
│   ├── TeleOpBasic.java             # Baseline TeleOp driving routine
│   ├── TeleOpMain.java              # Primary TeleOp driver control OpMode
│   └── TeleOpMainRed.java           # Primary Red Alliance TeleOp OpMode
│
└── vision/                          # Hive Cell Vision, AprilTags, & OpenCV Pipelines
    ├── AprilTagConfig.java          # Runtime settings & JSON serialization for dashboard
    ├── AprilTagDashboardOpMode.java # Live HTTP tuning dashboard & AprilTag detection OpMode
    ├── AprilTagDashboardServer.java # Multi-threaded HTTP server (port 8080/8082)
    ├── AprilTagTargeting.java       # Target scoring & alliance filtering rules
    ├── AprilTagTelemetryOpMode.java # Telemetry-only webcam verification OpMode
    ├── BallBlob.java                # Immutable blob shape & frame position container
    ├── BallBlobPipeline.java        # OpenCV pipeline for ball detection
    ├── BallColor.java               # Color thresholds (Yellow, Red, Blue)
    ├── LimelightBridge.java         # Converts Limelight 3A results to AprilTag detections
    ├── MjpegFrameGrabber.java       # Encodes webcam frames to MJPEG for live browser view
    └── UpsideDownFlipProcessor.java # 180° rotation processor for inverted camera mounts
```

---

## Detailed Component Descriptions

### 1. `pedro/` — Pedro Pathing System
Contains all autonomous pathing logic using the **Pedro Pathing** holonomic path-follower library.
- **[Poses.java](file:///C:/Users/mahbo/StudioProjects/BIOBUZZ-FTC-Error-101-Code/TeamCode/src/main/java/org/firstinspires/ftc/teamcode/pedro/Poses.java)**: Field waypoints and Bezier control points organized by Alliance (`Red` / `Blue`) and action (`Starting`, `Shooting`, `Flowers`, `Parking`). Includes `Poses.reflect()` for auto-reflecting Red coordinates to Blue across the 144" x 144" field center.
- **[Paths.java](file:///C:/Users/mahbo/StudioProjects/BIOBUZZ-FTC-Error-101-Code/TeamCode/src/main/java/org/firstinspires/ftc/teamcode/pedro/Paths.java)**: Trajectory factory creating executable `line(...)` and `curve(...)` `Path` objects with constant, linear, or piecewise heading interpolations.
- **[MainPathRed.java](file:///C:/Users/mahbo/StudioProjects/BIOBUZZ-FTC-Error-101-Code/TeamCode/src/main/java/org/firstinspires/ftc/teamcode/pedro/MainPathRed.java)** & **[MainPathBlue.java](file:///C:/Users/mahbo/StudioProjects/BIOBUZZ-FTC-Error-101-Code/TeamCode/src/main/java/org/firstinspires/ftc/teamcode/pedro/MainPathBlue.java)**: Main 7-step autonomous routines.
- **[Guide.md](file:///C:/Users/mahbo/StudioProjects/BIOBUZZ-FTC-Error-101-Code/TeamCode/src/main/java/org/firstinspires/ftc/teamcode/pedro/Guide.md)**: Comprehensive guide on using the Pedro Pathing Visualizer and creating custom paths.

### 2. `vision/` — Hive Vision & AprilTag Dashboard
Advanced computer vision and camera system supporting both USB webcams and **Limelight 3A**:
- **Live HTTP Tuning Server**: Served on `http://192.168.43.1:8080` (or `8082`), allowing live tuning of exposure, gain, decimation, alliance filters, and tag size without recompiling.
- **Limelight 3A Interop**: `LimelightBridge` converts Limelight 3A fiducial results into SDK-standard AprilTag detections.
- **OpenCV Pipelines**: `BallBlobPipeline` detects colored game pieces.

### 3. `TeleOp/` — Driver Controls
Holds all driver-controlled teleop routines using gamepad inputs, mecanum drive control, and hardware abstractions defined in `RobotHardware.java`.

### 4. `auto/` — Basic Timed Autonomous
Holds legacy/fallback time-based autonomous OpModes (`AutoStupid`, `AutoBackStupid`).
