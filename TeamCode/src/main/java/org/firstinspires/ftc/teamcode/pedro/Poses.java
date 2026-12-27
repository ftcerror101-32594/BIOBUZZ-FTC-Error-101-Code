package org.firstinspires.ftc.teamcode.pedro;

import com.bylazar.configurables.annotations.Configurable;
import com.pedropathing.math.Pose;

/**
 * Poses holds field waypoint coordinates and control points for Pedro Pathing.
 * Clean starter template organized by Alliance (Red / Blue) and categories:
 * - Starting: Robot initialization poses.
 * - Shooting: Scoring positions and headings.
 * - Flowers: Intake positions and headings.
 * - Parking: Park locations at the end of autonomous routines.
 * - Headings: Complex segment heading interpolations.
 */
@Configurable
public class Poses {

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
            public static Pose Intake1 = new Pose(8, 8);
            public static double Intake1Head = Math.toRadians(270);
            public static Pose Intake1Ctrl1 = new Pose(30, 20);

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
            public static Pose Park = new Pose(11, 83);
            public static double ParkHead = Math.toRadians(0);
        }

        @Configurable
        public static class Headings {
            public static Pose Shoot2ToFlower2Seg1Start = new Pose(47, 133, Math.toRadians(270));
            public static Pose Shoot2ToFlower2Seg1End = new Pose(47, 133, Math.toRadians(90));
            public static Pose Shoot2ToFlower2Seg2Heading = new Pose(47, 133, Math.toRadians(90));

            public static Pose Flower2ToShoot2Seg1Heading = new Pose(56, 116, Math.toRadians(90));
            public static Pose Flower2ToShoot2Seg2Start = new Pose(56, 116, Math.toRadians(90));
            public static Pose Flower2ToShoot2Seg2End = new Pose(56, 116, Math.toRadians(270));
        }
    }

    // =========================================================================
    // BLUE ALLIANCE POSES
    // =========================================================================
    @Configurable
    public static class Blue {

        @Configurable
        public static class Starting {
            public static Pose Start = new Pose(137, 80, Math.toRadians(180));
        }

        @Configurable
        public static class Shooting {
            public static Pose Shoot1 = new Pose(88, 126);
            public static double Shoot1Head = Math.toRadians(270);
        }

        @Configurable
        public static class Flowers {
            public static Pose Intake1 = new Pose(136, 136);
            public static double Intake1Head = Math.toRadians(90);
            public static Pose Intake1Ctrl1 = new Pose(114, 124);
        }

        @Configurable
        public static class Parking {
            public static Pose Park = new Pose(133, 61);
            public static double ParkHead = Math.toRadians(180);
        }
    }
}
