package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.CRServoImplEx;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

@Autonomous
public class AutoBackStupid extends LinearOpMode {
    @Override
    public void runOpMode() throws InterruptedException {
        // Declare motors
        // Make sure your ID's match your configuration
        DcMotorEx frontLeftMotor = hardwareMap.get(DcMotorEx.class, "LF");
        DcMotorEx backLeftMotor = hardwareMap.get(DcMotorEx.class, "LR");
        DcMotorEx frontRightMotor = hardwareMap.get(DcMotorEx.class, "RF");
        DcMotorEx backRightMotor = hardwareMap.get(DcMotorEx.class, "RR");
        DcMotorEx intake = hardwareMap.get(DcMotorEx.class, "Intake");
        DcMotorEx transfer = hardwareMap.get(DcMotorEx.class, "Transfer");
        DcMotorEx outtake = hardwareMap.get(DcMotorEx.class, "Outtake");
        CRServoImplEx gardenServo = hardwareMap.get(CRServoImplEx.class,"Garden Servo");

        backRightMotor.setDirection(DcMotorSimple.Direction.REVERSE);
        frontLeftMotor.setDirection(DcMotorSimple.Direction.FORWARD);
        frontRightMotor.setDirection(DcMotorSimple.Direction.REVERSE);
        backLeftMotor.setDirection(DcMotorSimple.Direction.FORWARD);

        // CHANGE THESE DIRECTIONS IF THEY'RE WRONG:

        intake.setDirection(DcMotorSimple.Direction.REVERSE);
        outtake.setDirection(DcMotorSimple.Direction.REVERSE);
        transfer.setDirection(DcMotorSimple.Direction.FORWARD);


        waitForStart();
        if (isStopRequested()) return;

        try {
            sleep(4000); // Tune this timed turn on the robot.
            outtake.setPower(- 0.78);
            frontLeftMotor.setPower(0.5);
            frontRightMotor.setPower(0.5);
            backLeftMotor.setPower(0.5);
            backRightMotor.setPower(0.5);
            sleep(500);
            frontLeftMotor.setPower(0);
            frontRightMotor.setPower(0);
            backLeftMotor.setPower(0);
            backRightMotor.setPower(0);

            // Give the flywheel time to reach speed before feeding.
            sleep(1200);
            if (opModeIsActive()) {
                intake.setPower(1.0);
                telemetry.addLine("Intake running; transfer starts in 4 seconds");
                telemetry.update();
                sleep(4000);

                // Pulse both motors six times, stopping both between pulses.
                for (int feed = 0; feed < 6 && opModeIsActive(); feed++) {
                    intake.setPower(1.0);
                    transfer.setPower(-1.0);
                    telemetry.addData("Feed pulse", "%d of 6", feed + 1);
                    telemetry.update();
                    sleep(450);
                    intake.setPower(0);
                    transfer.setPower(0);
                    if (feed < 5 && opModeIsActive()) {
                        sleep(1900);
                    }
                }
                intake.setPower(0);
                transfer.setPower(0);
            }

            outtake.setPower(0);
            if (opModeIsActive()) {
                frontLeftMotor.setPower(0);
                backLeftMotor.setPower(0);
                frontRightMotor.setPower(0);
                backRightMotor.setPower(0);
            }
            if (opModeIsActive()) {
                frontLeftMotor.setPower(-0.6);
                backLeftMotor.setPower(0.6);
                frontRightMotor.setPower(0.6);
                backRightMotor.setPower(-0.6);
            }
        } finally {
            frontLeftMotor.setPower(0);
            frontRightMotor.setPower(0);
            backLeftMotor.setPower(0);
            backRightMotor.setPower(0);
            intake.setPower(0);
            transfer.setPower(0);
            outtake.setPower(0);
            frontLeftMotor.setPower(0.5);
            frontRightMotor.setPower(0.5);
            backLeftMotor.setPower(0.5);
            backRightMotor.setPower(0.5);
            sleep(1630);
            frontLeftMotor.setPower(-0.6);
            backLeftMotor.setPower(0.6);
            frontRightMotor.setPower(0.6);
            backRightMotor.setPower(-0.6);
            sleep(400);

        }
    }
}