package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.algorithm.Foresight;
import com.pedropathing.algorithm.ForesightConfig;
import com.pedropathing.controllers.Controller;
import com.pedropathing.math.Matrix;
import com.pedropathing.math.Vector2D;
import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.revhub.drivetrains.MecanumConfig;
import com.pedropathing.revhub.localizers.PinpointConfig;
import com.pedropathing.revhub.localizers.PinpointLocalizer;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.pedropathing.follower.Follower;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

public class Constants {
    public static Follower create(HardwareMap h) {
        return new Follower(
                new PinpointLocalizer(h, localizerConfig),
                new Mecanum(h, drivetrainConfig),
                new Foresight(foresightConfig)
        );
    }
    // mecanum config day 1

    public static MecanumConfig drivetrainConfig = new MecanumConfig(c -> {
        c.frontLeftName.set("LF");
        c.frontRightName.set("RF");
        c.backLeftName.set("LR");
        c.backRightName.set("RR");
        c.frontLeftDirection.set(DcMotorSimple.Direction.FORWARD);
        c.frontRightDirection.set(DcMotorSimple.Direction.REVERSE);
        c.backLeftDirection.set(DcMotorSimple.Direction.FORWARD);
        c.backRightDirection.set(DcMotorSimple.Direction.REVERSE);
    });

    public static PinpointConfig localizerConfig = new PinpointConfig(c -> {
        c.name.set("pinpoint");
        c.podType.set(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD);
        c.xPodOffset.set(3.936723123385212);
        c.yPodOffset.set(-1.672158579188069);
        c.xPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD);
        c.yPodDirection.set(GoBildaPinpointDriver.EncoderDirection.REVERSED);
        c.globalDistanceUnit.set(DistanceUnit.INCH);
        c.offsetUnits.set(DistanceUnit.INCH);
    });

    public static ForesightConfig foresightConfig = new ForesightConfig(
            c -> {
                Controller primaryTranslationalForward = Controller.proportional(1.4275337548822495);
                Controller secondaryTranslationalForward = Controller.proportional(0.5274355780245452);
                Controller primaryTranslationalLateral = Controller.proportional(3.008873335901916);
                Controller secondaryTranslationalLateral = Controller.proportional(1.1116982990395008);

                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));

                c.coast.set(Controller.proportionalFeedforward(0.014240957953152398));
                c.brake.set(Controller.proportionalFeedforward(0.012104814260179538));

                c.headingFeedback.set(Controller.proportional(157.48456960131986));
                c.headingBrakeCoefficients.set(Vector2D.cartesian(0.02684258681834369, 0.005632199519605733));

                c.linearBrakeCoefficients.set(Matrix.diag(0.16720621299549787, 0.192417143242752));
                c.quadraticBrakeCoefficients.set(Matrix.diag(-0.0033350777478890854, -0.0030178722146636788));

                c.maxAchievableForwardVelocity.set(78.49997946674317);
                c.maxAchievableStrafeVelocity.set(70.0704616949375);
                c.naturalForwardDeceleration.set(154.8337537804078);
                c.naturalStrafeDeceleration.set(267.36071102332954);
            }
    );
}