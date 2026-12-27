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

@Autonomous(name = "Main Path Blue", group = "Autonomous")
public class MainPathBlue extends LinearOpMode {

    private Follower follower;

    @Override
    public void runOpMode() throws InterruptedException {
        // 1. Initialize Pedro Pathing Localizer, Drivetrain, and Algorithm
        Localizer localizer = new PinpointLocalizer(hardwareMap, Constants.localizerConfig);
        Drivetrain drivetrain = new Mecanum(hardwareMap, Constants.drivetrainConfig);
        Algorithm algorithm = new Foresight(Constants.foresightConfig);

        follower = new Follower(localizer, drivetrain, algorithm);
        follower.localizer.setPose(Poses.Blue.Starting.Start);

        waitForStart();

        if (isStopRequested()) return;

        // Path 1: Start -> Shoot 1
        follower.follow(Paths.Blue.Start1ToShoot1());
        while (opModeIsActive() && !isStopRequested() && follower.isBusy()) {
            follower.update();
        }

        // Path 2: Shoot 1 -> Flower 1
        follower.follow(Paths.Blue.Shoot1ToFlower1());
        while (opModeIsActive() && !isStopRequested() && follower.isBusy()) {
            follower.update();
        }

        // Path 3: Flower 1 -> Shoot 2
        follower.follow(Paths.Blue.Flower1ToShoot2());
        while (opModeIsActive() && !isStopRequested() && follower.isBusy()) {
            follower.update();
        }

        // Path 4: Shoot 2 -> Flower 2
        follower.follow(Paths.Blue.Shoot2ToFlower2());
        while (opModeIsActive() && !isStopRequested() && follower.isBusy()) {
            follower.update();
        }

        // Path 5: Flower 2 -> Shoot 2
        follower.follow(Paths.Blue.Flower2ToShoot2());
        while (opModeIsActive() && !isStopRequested() && follower.isBusy()) {
            follower.update();
        }

        // Path 6: Shoot 2 -> Garden
        follower.follow(Paths.Blue.Shoot2ToGarden());
        while (opModeIsActive() && !isStopRequested() && follower.isBusy()) {
            follower.update();
        }

        // Path 7: Garden -> Park
        follower.follow(Paths.Blue.GardenToPark());
        while (opModeIsActive() && !isStopRequested() && follower.isBusy()) {
            follower.update();
        }
    }
}
