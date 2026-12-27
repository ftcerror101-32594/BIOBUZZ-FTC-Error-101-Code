package org.firstinspires.ftc.teamcode.pedro;

import com.bylazar.configurables.annotations.Configurable;
import com.pedropathing.math.Pose;

/**
 * Poses holds field waypoint coordinates and control points for Pedro Pathing.
 * Organized by Alliance (Red / Blue) and categories:
 * - Starting: Robot initialization poses.
 * - Shooting: Scoring positions and headings.
 * - Flowers: Intake positions and headings.
 * - Parking: Park locations at the end of autonomous routines.
 * - Headings: Complex segment heading interpolations.
 */
@Configurable
public class Poses {

    /**
     * Optional helper method to reflect any Red Pose to a Blue Pose across field center (144x144).
     */
    public static Pose reflect(Pose pose) {
        return new Pose(
                144 - pose.x(),
                144 - pose.y(),
                pose.heading() + Math.PI
        );
    }

    // =========================================================================
    // RED ALLIANCE POSES
    // =========================================================================
    @Configurable
    public static class Red {

        @Configurable
        public static class Starting {
            public static Pose Start = new Pose(56, 7, Math.toRadians(90));
        }

        @Configurable
        public static class Shooting {
            public static Pose Shoot1 = new Pose(56, 28);
            public static Pose Shoot2 = new Pose(56, 116);
            public static double Shoot1Head = Math.toRadians(90);
            public static double Shoot2Head = Math.toRadians(270);
        }

        @Configurable
        public static class Flowers {
            public static Pose Garden = new Pose(7, 7);
            public static double GardenHead = Math.toRadians(270);
            public static Pose GardenCtrl = new Pose(25, 110);

            public static Pose Flower1 = new Pose(8, 47);
            public static double Flower1Head = Math.toRadians(180);
            public static Pose Flower1ToShoot2Ctrl1 = new Pose(45, 40);
            public static Pose Flower1ToShoot2Ctrl2 = new Pose(5, 115);

            public static Pose Flower2 = new Pose(47, 133);
            public static double Flower2Head = Math.toRadians(90);
            public static Pose Flower2ToShoot2Ctrl1 = new Pose(45, 115);
        }

        @Configurable
        public static class Parking {
            public static Pose Park = new Pose(8, 95);
            public static double ParkHead = Math.toRadians(0);
            public static Pose GardenToParkCtrl1 = new Pose(50, 55);
        }

        @Configurable
        public static class Headings {
            public static Pose Flower2ToShoot2Seg1Heading = new Pose(56, 116, Math.toRadians(90));
            public static Pose Flower2ToShoot2Seg2Start = new Pose(56, 116, Math.toRadians(90));
            public static Pose Flower2ToShoot2Seg2End = new Pose(56, 116, Math.toRadians(270));

            public static Pose GardenToParkSeg1Heading = new Pose(8, 95, Math.toRadians(270));
            public static Pose GardenToParkSeg2Start = new Pose(8, 95, Math.toRadians(-90));
            public static Pose GardenToParkSeg2End = new Pose(8, 95, Math.toRadians(0));
        }
    }

    // =========================================================================
    // BLUE ALLIANCE POSES (Reflected across 144x144 field center)
    // =========================================================================
    @Configurable
    public static class Blue {

        @Configurable
        public static class Starting {
            public static Pose Start = new Pose(88, 137, Math.toRadians(270));
        }

        @Configurable
        public static class Shooting {
            public static Pose Shoot1 = new Pose(88, 116);
            public static Pose Shoot2 = new Pose(88, 28);
            public static double Shoot1Head = Math.toRadians(270);
            public static double Shoot2Head = Math.toRadians(90);
        }

        @Configurable
        public static class Flowers {
            public static Pose Garden = new Pose(137, 137);
            public static double GardenHead = Math.toRadians(90);
            public static Pose GardenCtrl = new Pose(119, 34);

            public static Pose Flower1 = new Pose(136, 97);
            public static double Flower1Head = Math.toRadians(0);
            public static Pose Flower1ToShoot2Ctrl1 = new Pose(99, 104);
            public static Pose Flower1ToShoot2Ctrl2 = new Pose(139, 29);

            public static Pose Flower2 = new Pose(97, 11);
            public static double Flower2Head = Math.toRadians(270);
            public static Pose Flower2ToShoot2Ctrl1 = new Pose(99, 29);
        }

        @Configurable
        public static class Parking {
            public static Pose Park = new Pose(136, 49);
            public static double ParkHead = Math.toRadians(180);
            public static Pose GardenToParkCtrl1 = new Pose(94, 89);
        }

        @Configurable
        public static class Headings {
            public static Pose Flower2ToShoot2Seg1Heading = new Pose(88, 28, Math.toRadians(270));
            public static Pose Flower2ToShoot2Seg2Start = new Pose(88, 28, Math.toRadians(270));
            public static Pose Flower2ToShoot2Seg2End = new Pose(88, 28, Math.toRadians(90));

            public static Pose GardenToParkSeg1Heading = new Pose(136, 49, Math.toRadians(90));
            public static Pose GardenToParkSeg2Start = new Pose(136, 49, Math.toRadians(90));
            public static Pose GardenToParkSeg2End = new Pose(136, 49, Math.toRadians(180));
        }
    }
}
