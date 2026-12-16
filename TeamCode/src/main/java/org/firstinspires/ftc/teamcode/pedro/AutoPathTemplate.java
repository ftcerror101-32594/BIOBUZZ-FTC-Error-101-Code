package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.algorithm.Algorithm;
import com.pedropathing.algorithm.Foresight;
import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.drivetrain.Drivetrain;
import com.pedropathing.follower.Follower;
import com.pedropathing.localization.Localizer;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.revhub.localizers.PinpointLocalizer;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

/**
 * Template file for Pedro Pathing Autonomous routines.
 *
 * Instructions:
 * 1. Duplicate this file and rename the class & file to your auto name (e.g. RedAutoLeft).
 * 2. Update the @Autonomous(name = "...", group = "Autonomous") annotation.
 * 3. Remove @Disabled if present when ready to test.
 * 4. Paste your Poses and Path builder methods inside the class.
 * 5. Call your paths inside runOpMode().
 */
@Disabled // Remove or comment out this line when you want this OpMode to appear on the Driver Station
// @Autonomous(name = "Auto Path Template", group = "Autonomous")
public class AutoPathTemplate extends LinearOpMode {

    private Follower follower;

    // Pose Factory setup (using degrees)
    private final PoseFactory poseFactory = PoseFactory.degrees();

    // =========================================================================
    // POSES & PATH DEFINITIONS
    // Paste your generated Poses and Path methods here
    // =========================================================================

    private final Pose startPose = poseFactory.of(0, 0, 0);
    private final Pose targetPose1 = poseFactory.of(24, 0, 0);

    public Path path1() {
        return Paths.line(startPose, targetPose1);
    }

    // =========================================================================
    // OPMODE LIFECYCLE
    // =========================================================================

    @Override
    public void runOpMode() throws InterruptedException {
        // Initialize Pedro Pathing Localizer, Drivetrain, and Algorithm
        Localizer localizer = new PinpointLocalizer(hardwareMap, Constants.localizerConfig);
        Drivetrain drivetrain = new Mecanum(hardwareMap, Constants.drivetrainConfig);
        Algorithm algorithm = new Foresight(Constants.foresightConfig);

        follower = new Follower(localizer, drivetrain, algorithm);
        follower.localizer.setPose(startPose);

        // Wait for Driver Station PLAY button
        waitForStart();

        if (isStopRequested()) return;

        // Execute Path 1
        follower.follow(path1());
        while (opModeIsActive() && !isStopRequested() && follower.isBusy()) {
            follower.update();
        }
    }
}
