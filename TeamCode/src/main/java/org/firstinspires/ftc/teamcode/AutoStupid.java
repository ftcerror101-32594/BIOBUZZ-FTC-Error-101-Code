package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.CRServoImplEx;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

@Autonomous
public class AutoStupid extends LinearOpMode {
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

        intake.setDirection(DcMotorSimple.Direction.FORWARD);
        outtake.setDirection(DcMotorSimple.Direction.REVERSE);
        transfer.setDirection(DcMotorSimple.Direction.FORWARD);


        waitForStart();

        if(isStopRequested()) return;

        frontLeftMotor.setPower(0.5);
        frontRightMotor.setPower(0.5);
        backLeftMotor.setPower(0.5);
        backRightMotor.setPower(0.5);
        wait(2200);
        frontLeftMotor.setPower(0.25);
        frontRightMotor.setPower(0.25);
        backLeftMotor.setPower(-0.25);
        backRightMotor.setPower(-0.25);
        wait(750);
        frontLeftMotor.setPower(0);
        frontRightMotor.setPower(0);
        backLeftMotor.setPower(0);
        backRightMotor.setPower(0);
        sleep(2000);

    }
};