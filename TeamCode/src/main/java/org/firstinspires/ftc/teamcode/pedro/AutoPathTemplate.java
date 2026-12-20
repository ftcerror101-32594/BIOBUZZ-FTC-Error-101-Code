package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.algorithm.Algorithm;
import com.pedropathing.algorithm.Foresight;
import com.pedropathing.drivetrain.Drivetrain;
import com.pedropathing.follower.Follower;
import com.pedropathing.localization.Localizer;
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
 * 3. Remove @Disabled when ready to test.
 * 4. Define your field poses in Poses.java and path methods in Paths.java.
 * 5. Call your paths sequentially inside runOpMode().
 */
@Disabled // Remove or comment out this line when you want this OpMode to appear on the Driver Station
@Autonomous(name = "Auto Path Template", group = "Autonomous")
public class AutoPathTemplate extends LinearOpMode {

    private Follower follower;

    @Override
    public void runOpMode() throws InterruptedException {
        // 1. Initialize Pedro Pathing System
        Localizer localizer = new PinpointLocalizer(hardwareMap, Constants.localizerConfig);
        Drivetrain drivetrain = new Mecanum(hardwareMap, Constants.drivetrainConfig);
        Algorithm algorithm = new Foresight(Constants.foresightConfig);

        follower = new Follower(localizer, drivetrain, algorithm);

        // 2. Set initial robot position from Poses (e.g., Red or Blue Alliance)
        follower.localizer.setPose(Poses.Red.Starting.Start);

        // 3. Wait for Driver Station PLAY button
        waitForStart();

        if (isStopRequested()) return;

        // 4. Execute Path 1: Start -> Shoot
        follower.follow(Paths.Red.StartToShoot());
        while (opModeIsActive() && !isStopRequested() && follower.isBusy()) {
            follower.update();
        }

        // 5. Execute Path 2: Shoot -> Intake
        follower.follow(Paths.Red.ShootToIntake());
        while (opModeIsActive() && !isStopRequested() && follower.isBusy()) {
            follower.update();
        }

        // 6. Execute Path 3: Intake -> Shoot
        follower.follow(Paths.Red.IntakeToShoot());
        while (opModeIsActive() && !isStopRequested() && follower.isBusy()) {
            follower.update();
        }

        // 7. Execute Path 4: Shoot -> Park
        follower.follow(Paths.Red.ShootToPark());
        while (opModeIsActive() && !isStopRequested() && follower.isBusy()) {
            follower.update();
        }
    }
}
