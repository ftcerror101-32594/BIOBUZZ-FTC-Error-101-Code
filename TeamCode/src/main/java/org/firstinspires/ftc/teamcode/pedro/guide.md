# Pedro Pathing: Complete Guide to Poses, Paths & Visualizer

This guide explains how to design, create, and maintain **Poses** and **Paths** for **Pedro Pathing** in FTC, how to use the **Pedro Pathing Visualizer**, and how to structure alliance autonomous routines cleanly from scratch.

---

## 1. Architecture & Design Pattern

Pedro Pathing separates path navigation into two clean responsibilities:

1. **`FieldPoses.java` (Waypoints & Coordinates)**:
   - Contains 2D field coordinates $(X, Y)$ and heading angles ($\theta$).
   - Stores Bezier control points used to shape curves.
   - Annotated with `@Configurable` so you can tune coordinates live on FTC Dashboard without re-compiling.

2. **`FieldPaths.java` (Path Generator)**:
   - Takes waypoints from `FieldPoses` and constructs `Path` objects (`line` or `curve`).
   - Defines heading behavior (`constant`, `linear`, `tangent`, `reverseTangent`).

```
+-------------------------------------------------------------+
|                      FieldPoses.java                        |
|   Red & Blue Alliances: Starting, Shooting, Flowers, Park   |
+------------------------------+------------------------------+
                               |
                               v
+-------------------------------------------------------------+
|                      FieldPaths.java                        |
|  Generates executable Line and Bezier Curve Path objects     |
+------------------------------+------------------------------+
                               |
                               v
+-------------------------------------------------------------+
|                    Autonomous OpModes                       |
|   follower.follow(FieldPaths.Red.StartToShoot())            |
+-------------------------------------------------------------+
```

---

## 2. Pedro Pathing Visualizer Guide

The **Pedro Pathing Visualizer** (Web / Desktop Tool) allows you to visually design autonomous paths on the 144" x 144" FTC field.

### Step 1: Understand the Field Coordinate System
- **Field Size**: 144 inches $\times$ 144 inches.
- **Origin $(0,0)$**: Bottom-left corner of the field.
- **$X$-Axis**: 0 to 144 inches (Horizontal, left to right).
- **$Y$-Axis**: 0 to 144 inches (Vertical, bottom to top).
- **Heading**: $0^\circ$ points toward $+X$ (Right), $90^\circ$ points toward $+Y$ (Top), $180^\circ$ points toward $-X$ (Left), $270^\circ$ points toward $-Y$ (Bottom).

### Step 2: Creating Waypoints and Curves in the Visualizer
1. **Place Start & End Points**: Click on the visualizer canvas to place start and target `Pose` coordinates.
2. **Choose Path Type**:
   - **Line Path**: Straight line between Start Pose and End Pose.
   - **Bezier Curve**: Adds 1 or 2 **Control Points** ($C_1, C_2$). Drag control points to curve around field obstacles or game elements.
3. **Set Heading Interpolation**:
   - **Constant Heading**: Robot stays locked at one heading angle throughout translation (good for strafing).
   - **Linear Heading**: Robot turns smoothly from Start Heading to End Heading during travel.
   - **Tangent Heading**: Robot auto-aligns its heading to the curve's direction of motion.
   - **Reverse Tangent**: Robot backs up along the curve's direction of motion.

### Step 3: Exporting Visualizer Output
- Copy the generated coordinates (X, Y, Heading) into `FieldPoses.java`.
- Copy Bezier control points (Ctrl1, Ctrl2) into `FieldPoses.java`.
- Use `FieldPaths.java` to connect them into `line(...)` or `curve(...)` path methods.

---

## 3. Creating `FieldPoses.java` (Organized Starter Template)

Organize coordinates logically by Alliance (**Red** vs **Blue**) and Action (**Starting**, **Shooting**, **Flowers**, **Parking**):

```java
@Configurable
public class FieldPoses {

    @Configurable
    public static class Red {

        @Configurable
        public static class Starting {
            public static Pose Start = new Pose(7, 64, Math.toRadians(0));
        }

        @Configurable
        public static class Shooting {
            public static Pose Shoot1 = new Pose(56, 18);
            public static double Shoot1Head = Math.toRadians(90);
        }

        @Configurable
        public static class Flowers {
            public static Pose Intake1 = new Pose(8, 8);
            public static double Intake1Head = Math.toRadians(270);
            public static Pose Intake1Ctrl1 = new Pose(30, 20); // Bezier curve control point
        }

        @Configurable
        public static class Parking {
            public static Pose Park = new Pose(11, 83);
            public static double ParkHead = Math.toRadians(0);
        }
    }

    @Configurable
    public static class Blue {
        // Similar structure for Blue Alliance poses
    }
}
```

---

## 4. Creating `FieldPaths.java` (Path Factory)

`FieldPaths.java` defines static methods that return `Path` objects created from `FieldPoses`:

```java
@Configurable
public class FieldPaths {

    public static class Red {

        // Straight Line Path with Constant Heading
        public static Path StartToShoot() {
            return line(FieldPoses.Red.Starting.Start, FieldPoses.Red.Shooting.Shoot1)
                    .constant(FieldPoses.Red.Shooting.Shoot1Head);
        }

        // Bezier Curve Path with Constant Heading
        public static Path ShootToIntake() {
            return curve(
                    FieldPoses.Red.Shooting.Shoot1,
                    FieldPoses.Red.Flowers.Intake1Ctrl1,
                    FieldPoses.Red.Flowers.Intake1
            ).constant(FieldPoses.Red.Flowers.Intake1Head);
        }

        // Straight Line Path back to Shooting
        public static Path IntakeToShoot() {
            return line(FieldPoses.Red.Flowers.Intake1, FieldPoses.Red.Shooting.Shoot1)
                    .constant(FieldPoses.Red.Shooting.Shoot1Head);
        }

        // Final Park Path
        public static Path ShootToPark() {
            return line(FieldPoses.Red.Shooting.Shoot1, FieldPoses.Red.Parking.Park)
                    .constant(FieldPoses.Red.Parking.ParkHead);
        }
    }
}
```

---

## 5. Using Paths in an Autonomous OpMode

Here is how to call your new `FieldPoses` and `FieldPaths` inside a `LinearOpMode`:

```java
package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.algorithm.Algorithm;
import com.pedropathing.algorithm.Foresight;
import com.pedropathing.drivetrain.Drivetrain;
import com.pedropathing.follower.Follower;
import com.pedropathing.localization.Localizer;
import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.revhub.localizers.PinpointLocalizer;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

@Autonomous(name = "Red Auto Scratch Template", group = "Autonomous")
public class RedAutoTemplate extends LinearOpMode {

    private Follower follower;

    @Override
    public void runOpMode() throws InterruptedException {
        // 1. Initialize Pedro Pathing System
        Localizer localizer = new PinpointLocalizer(hardwareMap, Constants.localizerConfig);
        Drivetrain drivetrain = new Mecanum(hardwareMap, Constants.drivetrainConfig);
        Algorithm algorithm = new Foresight(Constants.foresightConfig);

        follower = new Follower(localizer, drivetrain, algorithm);

        // 2. Set Start Position for Red Alliance
        follower.localizer.setPose(FieldPoses.Red.Starting.Start);

        waitForStart();

        if (isStopRequested()) return;

        // 3. Drive to Shooting position
        follower.follow(FieldPaths.Red.StartToShoot());
        while (opModeIsActive() && !isStopRequested() && follower.isBusy()) {
            follower.update();
        }

        // 4. Drive to Intake position
        follower.follow(FieldPaths.Red.ShootToIntake());
        while (opModeIsActive() && !isStopRequested() && follower.isBusy()) {
            follower.update();
        }
    }
}
```

---

## 6. Live Dashboard Tuning Tip

Because `FieldPoses` is annotated with `@Configurable`, you can connect to **FTC Dashboard** (`http://192.168.43.1:8080/dash`):
1. Open the **Variables** tab on FTC Dashboard.
2. Expand `FieldPoses -> Red -> Flowers` or `Shooting`.
3. Modify `X`, `Y`, or `Heading` values live while testing on the field without recompiling code!
