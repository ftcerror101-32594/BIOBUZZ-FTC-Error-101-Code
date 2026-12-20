package org.firstinspires.ftc.teamcode.pedro;

import static com.pedropathing.api.Paths.*;

import com.bylazar.configurables.annotations.Configurable;
import com.pedropathing.paths.Path;

/**
 * Paths builds executable Pedro Pathing Path objects using coordinates from Poses.
 * Clean starter template organized by Red and Blue Alliance sub-classes.
 */
@Configurable
public class Paths {

    // =========================================================================
    // RED ALLIANCE PATHS
    // =========================================================================
    public static class Red {

        public static Path StartToShoot() {
            return line(Poses.Red.Starting.Start, Poses.Red.Shooting.Shoot1)
                    .constant(Poses.Red.Shooting.Shoot1Head);
        }

        public static Path ShootToIntake() {
            return curve(
                    Poses.Red.Shooting.Shoot1,
                    Poses.Red.Flowers.Intake1Ctrl1,
                    Poses.Red.Flowers.Intake1
            ).constant(Poses.Red.Flowers.Intake1Head);
        }

        public static Path IntakeToShoot() {
            return line(Poses.Red.Flowers.Intake1, Poses.Red.Shooting.Shoot1)
                    .constant(Poses.Red.Shooting.Shoot1Head);
        }

        public static Path ShootToPark() {
            return line(Poses.Red.Shooting.Shoot1, Poses.Red.Parking.Park)
                    .constant(Poses.Red.Parking.ParkHead);
        }
    }

    // =========================================================================
    // BLUE ALLIANCE PATHS
    // =========================================================================
    public static class Blue {

        public static Path StartToShoot() {
            return line(Poses.Blue.Starting.Start, Poses.Blue.Shooting.Shoot1)
                    .constant(Poses.Blue.Shooting.Shoot1Head);
        }

        public static Path ShootToIntake() {
            return curve(
                    Poses.Blue.Shooting.Shoot1,
                    Poses.Blue.Flowers.Intake1Ctrl1,
                    Poses.Blue.Flowers.Intake1
            ).constant(Poses.Blue.Flowers.Intake1Head);
        }

        public static Path IntakeToShoot() {
            return line(Poses.Blue.Flowers.Intake1, Poses.Blue.Shooting.Shoot1)
                    .constant(Poses.Blue.Shooting.Shoot1Head);
        }

        public static Path ShootToPark() {
            return line(Poses.Blue.Shooting.Shoot1, Poses.Blue.Parking.Park)
                    .constant(Poses.Blue.Parking.ParkHead);
        }
    }
}
