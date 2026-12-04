// This is the main java class for the TeleOp controller-based code of the robot
package org.firstinspires.ftc.teamcode.TeleOp;
// v9.00

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.IMU;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.YawPitchRollAngles;
@TeleOp(name = "TeleOp Main")
public class TeleOpMain extends LinearOpMode {
    RobotHardware robot = new RobotHardware();

    @Override
    public void runOpMode() {
        robot.init(hardwareMap);
        telemetry.addData("Robot Initialized:", "True");
        telemetry.update();

        // IMU: moved here from after waitForStart()
        IMU imu = hardwareMap.get(IMU.class, "imu");
        imu.initialize(new IMU.Parameters(new RevHubOrientationOnRobot(
                RevHubOrientationOnRobot.LogoFacingDirection.LEFT,     // match YOUR hub mounting
                RevHubOrientationOnRobot.UsbFacingDirection.UP)));
        imu.resetYaw();

        waitForStart();

        double turretPosition = 0.5;
        robot.s0Turret.setPosition(turretPosition);
        robot.s1Turret.setPosition(turretPosition);

        ElapsedTime gardenTimer = new ElapsedTime();
        boolean isGardenRunning = false;
        double gardenRotationTime = 1.0; // Rotation duration in seconds (faster 1.0s)

        ElapsedTime loopTimer = new ElapsedTime();
        double turretSpeed = 0.5; // Turret rotation speed (position units per second)

        // Outtake settings
        double outtakeBase = 0.6;        // NORMAL mode: constant power, always on
        double outtakeRange = 0.4;       // NORMAL mode: extra power the trigger can add
        double outtakeConstant = 0.83;   // CONSTANT mode: locked power
        boolean constantMode = false;    // starts in NORMAL mode on Play
        boolean lastShare = false;       // remembers Share state to detect a single click
        boolean isRumbling = false;      // tracks trigger rumble so blips don't get cancelled

        while (opModeIsActive()) {
            double deltaTime = loopTimer.seconds();
            loopTimer.reset();

            // Sets up joystick & corr. motor movement for DRIVE controller

            double leftJoystickX = gamepad1.left_stick_x; // straight drive
            double leftJoystickY = gamepad1.left_stick_y; // sideways/strafe drive
            double rightJoystickX = gamepad1.right_stick_x; // turn

            // debug statements to report current joystick push headings
            telemetry.addData("Left Joystick X:", leftJoystickX);
            telemetry.addData("Left Joystick Y:", leftJoystickY);
            telemetry.addData("Right Joystick X:", rightJoystickX);

            // IMU: read heading ONCE per loop to prevent I2C bus lag
            YawPitchRollAngles yawPitchRoll = imu.getRobotYawPitchRollAngles();
            double botHeading = yawPitchRoll.getYaw(AngleUnit.RADIANS);
            telemetry.addData("IMU Heading (deg)", yawPitchRoll.getYaw(AngleUnit.DEGREES));

            // Deadzone logic

            leftJoystickY = -(leftJoystickY); // invert y-axis (forward= +, backward= -)

            if (Math.abs(leftJoystickX) < 0.10) { // create deadzone for x-axis
                leftJoystickX = 0;
            }
            if (Math.abs(leftJoystickY) < 0.10) { // create deadzone for y-axis
                leftJoystickY = 0;
            }
            if (Math.abs(rightJoystickX) < 0.10) { // create deadzone for x-axis
                rightJoystickX = 0;
            }

            // IMU: field-centric. Rotate joystick vector by -heading
            if (gamepad1.options) { // IMU: press with robot facing AWAY from you to re-zero
                imu.resetYaw();
            }
            double rotX = leftJoystickX * Math.cos(-botHeading) - leftJoystickY * Math.sin(-botHeading);
            double rotY = leftJoystickX * Math.sin(-botHeading) + leftJoystickY * Math.cos(-botHeading);

            double defaultSpeed = 1.0;
            double motorPower = rotY * defaultSpeed;
            double strafePower = rotX * defaultSpeed;
            double turnPower = rightJoystickX * defaultSpeed;

            // motor power (straight) stays same; aka constant
            // left = +turn ; right = -turn
            // strafe: diagonals are same, RF & LR = -, LF & RR = +
            double leftFrontSpeed = motorPower + strafePower + turnPower;
            double rightFrontSpeed = motorPower - strafePower - turnPower;
            double leftRearSpeed = motorPower - strafePower + turnPower;
            double rightRearSpeed = motorPower + strafePower - turnPower;

            // debug statements to report final motor powers & servo positions
            telemetry.addData("Left Front Speed", leftFrontSpeed);
            telemetry.addData("Right Front Speed", rightFrontSpeed);
            telemetry.addData("Left Rear Speed", leftRearSpeed);
            telemetry.addData("Right Rear Speed", rightRearSpeed);
            telemetry.addData("Garden Servo Power", "%.2f", robot.gardenServo.getPower());
            telemetry.addData("S0 Turret Position", "%.2f", robot.s0Turret.getPosition());
            telemetry.addData("S1 Turret Position", "%.2f", robot.s1Turret.getPosition());

            // Compares max powers to see which motor requires most speed
            double maxPower = Math.max(1.0, Math.max(
                    Math.max(Math.abs(leftFrontSpeed), Math.abs(rightFrontSpeed)),
                    Math.max(Math.abs(leftRearSpeed), Math.abs(rightRearSpeed))
            ));

            // Proportionately scale down in case -1 <= power >= 1
            leftFrontSpeed /= maxPower;
            rightFrontSpeed /= maxPower;
            leftRearSpeed /= maxPower;
            rightRearSpeed /= maxPower;

            // Set the finalized speeds to the respective motors

            robot.leftFront.setPower(leftFrontSpeed);
            robot.rightFront.setPower(rightFrontSpeed);
            robot.leftRear.setPower(leftRearSpeed);
            robot.rightRear.setPower(rightRearSpeed);

            // Intake and transfer logic (at button press)

            if (gamepad2.aWasPressed()) {
                robot.intake.setPower(-1.0);
            } else if (gamepad2.aWasReleased()) {
                robot.intake.setPower(0);
            }

            if (gamepad2.bWasPressed()) {
                robot.intake.setPower(1.0);
            } else if (gamepad2.bWasReleased()) {
                robot.intake.setPower(0);
            }

            if (gamepad2.xWasPressed()) {
                robot.transfer.setPower(-1.0);
            } else if (gamepad2.xWasReleased()) {
                robot.transfer.setPower(0);
            }

            if (gamepad2.yWasPressed()) {
                robot.transfer.setPower(1.0);
            } else if (gamepad2.yWasReleased()) {
                robot.transfer.setPower(0);
            }

            // Outtake: Share button toggles between two modes (one click = switch, not hold)
            //   NORMAL mode:   constant 60%, left trigger adds up to +40% on top (max 100%)
            //   CONSTANT mode: locked at 83%, trigger is ignored
            boolean shareNow = gamepad2.share;
            if (shareNow && !lastShare) {            // only fires on the click, not while held
                constantMode = !constantMode;
                isRumbling = false;
                gamepad2.rumbleBlips(constantMode ? 2 : 1);   // 2 blips = 83% mode, 1 blip = normal
            }
            lastShare = shareNow;

            double trigger = gamepad2.left_trigger;

            /* Trigger deadzone (disabled: trigger now responds from the first bit of pull)
            double outtakeDeadzone = 0.1;
            if (trigger < outtakeDeadzone) {
                trigger = 0;
            }
            */

            double outtakeSpeed;
            if (constantMode) {
                outtakeSpeed = outtakeConstant;                              // locked 0.83
                if (isRumbling) {
                    gamepad2.stopRumble();
                    isRumbling = false;
                }
            } else {
                outtakeSpeed = outtakeBase + (trigger * outtakeRange);       // 0.6 to 1.0
                if (trigger > 0) {
                    gamepad2.rumble(trigger, trigger, Gamepad.RUMBLE_DURATION_CONTINUOUS);
                    isRumbling = true;
                } else if (isRumbling) {
                    gamepad2.stopRumble();
                    isRumbling = false;
                }
            }
            robot.outtake.setPower(outtakeSpeed);

            telemetry.addData("Outtake Mode", constantMode ? "CONSTANT 83%" : "NORMAL 60+40");
            telemetry.addData("Outtake Speed", "%.2f", outtakeSpeed);

            // Turret logic

            double g2LeftJoystickX = gamepad2.left_stick_x;
            if (Math.abs(g2LeftJoystickX) < 0.10) {
                g2LeftJoystickX = 0;
            }

            if (g2LeftJoystickX != 0) {
                turretPosition -= g2LeftJoystickX * turretSpeed * deltaTime;
                turretPosition = Math.max(0.0, Math.min(1.0, turretPosition));
                robot.s0Turret.setPosition(turretPosition);
                robot.s1Turret.setPosition(turretPosition);
            }

            // Garden/flowers servo logic

            if (gamepad2.rightBumperWasPressed()) {
                robot.gardenServo.setPower(1.0);
                gardenTimer.reset();
                isGardenRunning = true;
            } else if (gamepad2.leftBumperWasPressed()) {
                robot.gardenServo.setPower(-1.0);
                gardenTimer.reset();
                isGardenRunning = true;
            }

            if (isGardenRunning && gardenTimer.seconds() >= gardenRotationTime) {
                robot.gardenServo.setPower(0.0);
                isGardenRunning = false;
            }

            telemetry.update(); // IMU: without this, no telemetry (including heading) shows
        }

    }
}