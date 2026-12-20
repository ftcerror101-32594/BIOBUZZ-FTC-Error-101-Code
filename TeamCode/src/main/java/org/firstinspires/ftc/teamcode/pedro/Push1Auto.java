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

//@Disabled // Remove or comment out this line when you want this OpMode to appear on the Driver Station
@Autonomous(name = "Push 1 Auto", group = "Autonomous")
public class Push1Auto extends LinearOpMode {

    private Follower follower;

    @Override
    public void runOpMode() throws InterruptedException {
        // 1. Initialize Pedro Pathing Localizer, Drivetrain, and Algorithm
        Localizer localizer = new PinpointLocalizer(hardwareMap, Constants.localizerConfig);
        Drivetrain drivetrain = new Mecanum(hardwareMap, Constants.drivetrainConfig);
        Algorithm algorithm = new Foresight(Constants.foresightConfig);

        follower = new Follower(localizer, drivetrain, algorithm);
        follower.localizer.setPose(Poses.StartPoses.Start);

        // 2. Wait for Driver Station PLAY button
        waitForStart();

        if (isStopRequested()) return;

        // 3. Drive path 1: Start -> PartnerPark
        follower.follow(Paths.StartToPartnerPark());
        while (opModeIsActive() && !isStopRequested() && follower.isBusy()) {
            follower.update();
        }

        // 4. Drive path 2: PartnerPark -> Launch1
        follower.follow(Paths.PartnerParkToLaunch1());
        while (opModeIsActive() && !isStopRequested() && follower.isBusy()) {
            follower.update();
        }
    }
}
