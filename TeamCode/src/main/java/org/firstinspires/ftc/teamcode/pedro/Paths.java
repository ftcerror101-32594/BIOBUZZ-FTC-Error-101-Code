package org.firstinspires.ftc.teamcode.pedro;

import static com.pedropathing.api.Paths.*;

import com.bylazar.configurables.annotations.Configurable;
import com.pedropathing.paths.Path;
import com.pedropathing.paths.interpolator.Interpolator;

/**
 * Paths builds executable Pedro Pathing Path objects using coordinates from Poses.
 * Organized by Red and Blue Alliance sub-classes.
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
                    .constant(Poses.Red.Flowers.Flower2Head);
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

        public static Path Shoot2ToGarden() {
            return curve(
                    Poses.Red.Shooting.Shoot2,
                    Poses.Red.Flowers.GardenCtrl,
                    Poses.Red.Flowers.Garden
            ).constant(Poses.Red.Flowers.GardenHead);
        }

        public static Path GardenToPark() {
            return curve(
                    Poses.Red.Flowers.Garden,
                    Poses.Red.Parking.GardenToParkCtrl1,
                    Poses.Red.Parking.Park
            ).heading(Interpolator.piecewise()
                    .until(0.25, Interpolator.constant(Poses.Red.Headings.GardenToParkSeg1Heading))
                    .until(1.00, Interpolator.linear(Poses.Red.Headings.GardenToParkSeg2Start, Poses.Red.Headings.GardenToParkSeg2End)));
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

        public static Path Start1ToShoot1() {
            return line(Poses.Blue.Starting.Start, Poses.Blue.Shooting.Shoot1)
                    .constant(Poses.Blue.Shooting.Shoot1Head);
        }

        public static Path Shoot1ToFlower1() {
            return line(Poses.Blue.Shooting.Shoot1, Poses.Blue.Flowers.Flower1)
                    .linear(Poses.Blue.Shooting.Shoot1Head, Poses.Blue.Flowers.Flower1Head);
        }

        public static Path Flower1ToShoot2() {
            return curve(
                    Poses.Blue.Flowers.Flower1,
                    Poses.Blue.Flowers.Flower1ToShoot2Ctrl1,
                    Poses.Blue.Flowers.Flower1ToShoot2Ctrl2,
                    Poses.Blue.Shooting.Shoot2
            ).linear(Poses.Blue.Flowers.Flower1Head, Poses.Blue.Shooting.Shoot2Head);
        }

        public static Path Shoot2ToFlower2() {
            return line(Poses.Blue.Shooting.Shoot2, Poses.Blue.Flowers.Flower2)
                    .constant(Poses.Blue.Flowers.Flower2Head);
        }

        public static Path Flower2ToShoot2() {
            return curve(
                    Poses.Blue.Flowers.Flower2,
                    Poses.Blue.Flowers.Flower2ToShoot2Ctrl1,
                    Poses.Blue.Shooting.Shoot2
            ).heading(Interpolator.piecewise()
                    .until(0.25, Interpolator.constant(Poses.Blue.Headings.Flower2ToShoot2Seg1Heading))
                    .until(1.00, Interpolator.linear(Poses.Blue.Headings.Flower2ToShoot2Seg2Start, Poses.Blue.Headings.Flower2ToShoot2Seg2End)));
        }

        public static Path Shoot2ToGarden() {
            return curve(
                    Poses.Blue.Shooting.Shoot2,
                    Poses.Blue.Flowers.GardenCtrl,
                    Poses.Blue.Flowers.Garden
            ).constant(Poses.Blue.Flowers.GardenHead);
        }

        public static Path GardenToPark() {
            return curve(
                    Poses.Blue.Flowers.Garden,
                    Poses.Blue.Parking.GardenToParkCtrl1,
                    Poses.Blue.Parking.Park
            ).heading(Interpolator.piecewise()
                    .until(0.25, Interpolator.constant(Poses.Blue.Headings.GardenToParkSeg1Heading))
                    .until(1.00, Interpolator.linear(Poses.Blue.Headings.GardenToParkSeg2Start, Poses.Blue.Headings.GardenToParkSeg2End)));
        }

        public static Path ShootToPark() {
            return line(Poses.Blue.Shooting.Shoot1, Poses.Blue.Parking.Park)
                    .constant(Poses.Blue.Parking.ParkHead);
        }
    }
}
