package org.firstinspires.ftc.teamcode.pedro;

import static com.pedropathing.api.Paths.*;

import com.bylazar.configurables.annotations.Configurable;
import com.pedropathing.paths.Path;

/**
 * FieldPaths builds executable Pedro Pathing Path objects using coordinates from FieldPoses.
 * Clean starter template organized by Red and Blue Alliance sub-classes.
 */
@Configurable
public class FieldPaths {

    // =========================================================================
    // RED ALLIANCE PATHS
    // =========================================================================
    public static class Red {

        public static Path StartToShoot() {
            return line(FieldPoses.Red.Starting.Start, FieldPoses.Red.Shooting.Shoot1)
                    .constant(FieldPoses.Red.Shooting.Shoot1Head);
        }

        public static Path ShootToIntake() {
            return curve(
                    FieldPoses.Red.Shooting.Shoot1,
                    FieldPoses.Red.Flowers.Intake1Ctrl1,
                    FieldPoses.Red.Flowers.Intake1
            ).constant(FieldPoses.Red.Flowers.Intake1Head);
        }

        public static Path IntakeToShoot() {
            return line(FieldPoses.Red.Flowers.Intake1, FieldPoses.Red.Shooting.Shoot1)
                    .constant(FieldPoses.Red.Shooting.Shoot1Head);
        }

        public static Path ShootToPark() {
            return line(FieldPoses.Red.Shooting.Shoot1, FieldPoses.Red.Parking.Park)
                    .constant(FieldPoses.Red.Parking.ParkHead);
        }
    }

    // =========================================================================
    // BLUE ALLIANCE PATHS
    // =========================================================================
    public static class Blue {

        public static Path StartToShoot() {
            return line(FieldPoses.Blue.Starting.Start, FieldPoses.Blue.Shooting.Shoot1)
                    .constant(FieldPoses.Blue.Shooting.Shoot1Head);
        }

        public static Path ShootToIntake() {
            return curve(
                    FieldPoses.Blue.Shooting.Shoot1,
                    FieldPoses.Blue.Flowers.Intake1Ctrl1,
                    FieldPoses.Blue.Flowers.Intake1
            ).constant(FieldPoses.Blue.Flowers.Intake1Head);
        }

        public static Path IntakeToShoot() {
            return line(FieldPoses.Blue.Flowers.Intake1, FieldPoses.Blue.Shooting.Shoot1)
                    .constant(FieldPoses.Blue.Shooting.Shoot1Head);
        }

        public static Path ShootToPark() {
            return line(FieldPoses.Blue.Shooting.Shoot1, FieldPoses.Blue.Parking.Park)
                    .constant(FieldPoses.Blue.Parking.ParkHead);
        }
    }
}
