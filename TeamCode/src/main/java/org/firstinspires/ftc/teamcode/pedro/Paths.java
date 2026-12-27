package org.firstinspires.ftc.teamcode.pedro;

import static com.pedropathing.api.Paths.*;

import com.bylazar.configurables.annotations.Configurable;
import com.pedropathing.paths.Path;
import com.pedropathing.paths.interpolator.Interpolator;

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

        public static Path Start1ToShoot1() {
            return line(Poses.Red.Starting.Start, Poses.Red.Shooting.Shoot1)
                    .constant(Poses.Red.Shooting.Shoot1Head);
        }

        public static Path Shoot1ToFlower1() {
            return line(Poses.Red.Shooting.Shoot1, Poses.Red.Flowers.Flower1)
                    .linear(Poses.Red.Shooting.Shoot1Head, Poses.Red.Flowers.Flower1Head);
        }

        public static Path Flower1ToShoot2() {
            return curve(
                    Poses.Red.Flowers.Flower1,
                    Poses.Red.Flowers.Flower1ToShoot2Ctrl1,
                    Poses.Red.Flowers.Flower1ToShoot2Ctrl2,
                    Poses.Red.Shooting.Shoot2
            ).linear(Poses.Red.Flowers.Flower1Head, Poses.Red.Shooting.Shoot2Head);
        }

        public static Path Shoot2ToFlower2() {
            return line(Poses.Red.Shooting.Shoot2, Poses.Red.Flowers.Flower2)
                    .heading(Interpolator.piecewise()
                            .until(0.25, Interpolator.linear(Poses.Red.Headings.Shoot2ToFlower2Seg1Start, Poses.Red.Headings.Shoot2ToFlower2Seg1End))
                            .until(1.00, Interpolator.constant(Poses.Red.Headings.Shoot2ToFlower2Seg2Heading)));
        }

        public static Path Flower2ToShoot2() {
            return curve(
                    Poses.Red.Flowers.Flower2,
                    Poses.Red.Flowers.Flower2ToShoot2Ctrl1,
                    Poses.Red.Shooting.Shoot2
            ).heading(Interpolator.piecewise()
                    .until(0.25, Interpolator.constant(Poses.Red.Headings.Flower2ToShoot2Seg1Heading))
                    .until(1.00, Interpolator.linear(Poses.Red.Headings.Flower2ToShoot2Seg2Start, Poses.Red.Headings.Flower2ToShoot2Seg2End)));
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
