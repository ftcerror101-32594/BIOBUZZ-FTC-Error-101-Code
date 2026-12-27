# Pedro Pathing: Complete Guide to Poses, Paths & Visualizer

This guide explains how to design, create, and maintain **Poses** and **Paths** for **Pedro Pathing** in FTC, how to use the **Pedro Pathing Visualizer**, and how to structure alliance autonomous routines cleanly.

---

## 1. Architecture & Design Pattern

Pedro Pathing separates path navigation into two clean responsibilities:

1. **`Poses.java` (Waypoints & Coordinates)**:
   - Contains 2D field coordinates $(X, Y)$ and heading angles ($\theta$).
   - Stores Bezier control points used to shape curves.
   - Categorized under `Poses.Red` and `Poses.Blue` into `Starting`, `Shooting`, `Flowers`, `Parking`, and `Headings`.
   - Includes a `Poses.reflect(pose)` utility function for auto-reflecting Red poses to Blue across the $144" \times 144"$ field center.
   - Annotated with `@Configurable` so you can tune coordinates live on FTC Dashboard without re-compiling.

2. **`Paths.java` (Path Generator)**:
   - Takes waypoints from `Poses` and constructs `Path` objects (`line` or `curve`).
   - Defines heading behavior (`constant`, `linear`, `tangent`, `reverseTangent`, or `Interpolator.piecewise()`).
   - Divided into `Paths.Red` and `Paths.Blue`.

```
+-------------------------------------------------------------+
|                         Poses.java                          |
|   Red & Blue Alliances: Starting, Shooting, Flowers, Park   |
+------------------------------+------------------------------+
                               |
                               v
+-------------------------------------------------------------+
|                         Paths.java                          |
|  Generates executable Line and Bezier Curve Path objects     |
+------------------------------+------------------------------+
                               |
                               v
+-------------------------------------------------------------+
|               Autonomous OpModes (e.g., TwoAndHalf.java)     |
|     follower.follow(Paths.Red.Start1ToShoot1())             |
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
   - **Piecewise Interpolator**: Split heading behavior into multiple segments along the path (e.g. `Interpolator.piecewise().until(0.25, ...)`).

### Step 3: Exporting Visualizer Output
- Copy the generated coordinates (X, Y, Heading) into `Poses.java`.
- Copy Bezier control points (Ctrl1, Ctrl2) into `Poses.java`.
- Use `Paths.java` to connect them into `line(...)` or `curve(...)` path methods.

---

## 3. `Poses.java` Layout

Organize coordinates logically by Alliance (**Red** vs **Blue**) and Action (**Starting**, **Shooting**, **Flowers**, **Parking**, **Headings**):

```java
@Configurable
public class Poses {

    // Reflection utility: Red (X, Y, Heading) -> Blue (144-X, 144-Y, Heading+180°)
    public static Pose reflect(Pose pose) {
        return new Pose(144 - pose.x(), 144 - pose.y(), pose.heading() + Math.PI);
    }

    @Configurable
    public static class Red {

        @Configurable
        public static class Starting {
            public static Pose Start = new Pose(56, 7, Math.toRadians(90));
        }

        @Configurable
        public static class Shooting {
            public static Pose Shoot1 = new Pose(56, 28);
            public static Pose Shoot2 = new Pose(56, 116);
            public static double Shoot1Head = Math.toRadians(90);
            public static double Shoot2Head = Math.toRadians(270);
        }

        @Configurable
        public static class Flowers {
            public static Pose Flower1 = new Pose(8, 47);
            public static double Flower1Head = Math.toRadians(180);
            public static Pose Flower1ToShoot2Ctrl1 = new Pose(45, 40);
            public static Pose Flower1ToShoot2Ctrl2 = new Pose(5, 115);

            public static Pose Flower2 = new Pose(47, 133);
            public static double Flower2Head = Math.toRadians(90);
            public static Pose Flower2ToShoot2Ctrl1 = new Pose(45, 115);

            public static Pose Garden = new Pose(7, 7);
            public static double GardenHead = Math.toRadians(270);
            public static Pose GardenCtrl = new Pose(25, 110);
        }

        @Configurable
        public static class Parking {
            public static Pose Park = new Pose(8, 95);
            public static double ParkHead = Math.toRadians(0);
            public static Pose GardenToParkCtrl1 = new Pose(50, 55);
        }
    }

    @Configurable
    public static class Blue {
        // Mirrored Blue Alliance coordinates (144x144 reflection)
    }
}
```

---

## 4. `Paths.java` Layout

`Paths.java` defines static factory methods that return `Path` objects created from `Poses`:

```java
@Configurable
public class Paths {

    public static class Red {

        // Straight Line with Constant Heading
        public static Path Start1ToShoot1() {
            return line(Poses.Red.Starting.Start, Poses.Red.Shooting.Shoot1)
                    .constant(Poses.Red.Shooting.Shoot1Head);
        }

        // Straight Line with Linear Heading Rotation
        public static Path Shoot1ToFlower1() {
            return line(Poses.Red.Shooting.Shoot1, Poses.Red.Flowers.Flower1)
                    .linear(Poses.Red.Shooting.Shoot1Head, Poses.Red.Flowers.Flower1Head);
        }

        // Bezier Curve with Control Points
        public static Path Flower1ToShoot2() {
            return curve(
                    Poses.Red.Flowers.Flower1,
                    Poses.Red.Flowers.Flower1ToShoot2Ctrl1,
                    Poses.Red.Flowers.Flower1ToShoot2Ctrl2,
                    Poses.Red.Shooting.Shoot2
            ).linear(Poses.Red.Flowers.Flower1Head, Poses.Red.Shooting.Shoot2Head);
        }

        // Curve with Piecewise Heading Interpolator
        public static Path Flower2ToShoot2() {
            return curve(
                    Poses.Red.Flowers.Flower2,
                    Poses.Red.Flowers.Flower2ToShoot2Ctrl1,
                    Poses.Red.Shooting.Shoot2
            ).heading(Interpolator.piecewise()
                    .until(0.25, Interpolator.constant(Poses.Red.Headings.Flower2ToShoot2Seg1Heading))
                    .until(1.00, Interpolator.linear(Poses.Red.Headings.Flower2ToShoot2Seg2Start, Poses.Red.Headings.Flower2ToShoot2Seg2End)));
        }

        public static Path Shoot2ToGarden() {
            return curve(
                    Poses.Red.Shooting.Shoot2,
                    Poses.Red.Flowers.GardenCtrl,
                    Poses.Red.Flowers.Garden
            ).constant(Poses.Red.Flowers.GardenHead);
        }

        public static Path GardenToPark() {
            return curve(
                    Poses.Red.Flowers.Garden,
                    Poses.Red.Parking.GardenToParkCtrl1,
                    Poses.Red.Parking.Park
            ).heading(Interpolator.piecewise()
                    .until(0.25, Interpolator.constant(Poses.Red.Headings.GardenToParkSeg1Heading))
                    .until(1.00, Interpolator.linear(Poses.Red.Headings.GardenToParkSeg2Start, Poses.Red.Headings.GardenToParkSeg2End)));
        }
    }
}
```

---

## 5. Using Paths in an Autonomous OpMode

Here is how `TwoAndHalf.java` runs the full 7-path sequence:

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

@Autonomous(name = "Two And Half", group = "Autonomous")
public class TwoAndHalf extends LinearOpMode {

    private Follower follower;

    @Override
    public void runOpMode() throws InterruptedException {
        // 1. Initialize Pedro Pathing System
        Localizer localizer = new PinpointLocalizer(hardwareMap, Constants.localizerConfig);
        Drivetrain drivetrain = new Mecanum(hardwareMap, Constants.drivetrainConfig);
        Algorithm algorithm = new Foresight(Constants.foresightConfig);

        follower = new Follower(localizer, drivetrain, algorithm);
        follower.localizer.setPose(Poses.Red.Starting.Start);

        waitForStart();

        if (isStopRequested()) return;

        // Path 1: Start -> Shoot 1
        follower.follow(Paths.Red.Start1ToShoot1());
        while (opModeIsActive() && !isStopRequested() && follower.isBusy()) {
            follower.update();
        }

        // Path 2: Shoot 1 -> Flower 1
        follower.follow(Paths.Red.Shoot1ToFlower1());
        while (opModeIsActive() && !isStopRequested() && follower.isBusy()) {
            follower.update();
        }

        // Path 3: Flower 1 -> Shoot 2
        follower.follow(Paths.Red.Flower1ToShoot2());
        while (opModeIsActive() && !isStopRequested() && follower.isBusy()) {
            follower.update();
        }

        // Path 4: Shoot 2 -> Flower 2
        follower.follow(Paths.Red.Shoot2ToFlower2());
        while (opModeIsActive() && !isStopRequested() && follower.isBusy()) {
            follower.update();
        }

        // Path 5: Flower 2 -> Shoot 2
        follower.follow(Paths.Red.Flower2ToShoot2());
        while (opModeIsActive() && !isStopRequested() && follower.isBusy()) {
            follower.update();
        }

        // Path 6: Shoot 2 -> Garden
        follower.follow(Paths.Red.Shoot2ToGarden());
        while (opModeIsActive() && !isStopRequested() && follower.isBusy()) {
            follower.update();
        }

        // Path 7: Garden -> Park
        follower.follow(Paths.Red.GardenToPark());
        while (opModeIsActive() && !isStopRequested() && follower.isBusy()) {
            follower.update();
        }
    }
}
```

---

## 6. Live Dashboard Tuning Tip

Because `Poses` is annotated with `@Configurable`, you can connect to **FTC Dashboard** (`http://192.168.43.1:8080/dash`):
1. Open the **Variables** tab on FTC Dashboard.
2. Expand `Poses -> Red -> Flowers` or `Shooting`.
3. Modify `X`, `Y`, or `Heading` values live while testing on the field without recompiling code!
