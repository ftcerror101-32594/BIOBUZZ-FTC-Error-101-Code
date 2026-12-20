package org.firstinspires.ftc.teamcode.pedro;

import com.bylazar.configurables.annotations.Configurable;
import com.pedropathing.math.Pose;

/**
 * FieldPoses holds field waypoint coordinates and control points for Pedro Pathing.
 * Clean starter template organized by Alliance (Red / Blue) and categories:
 * - Starting: Robot initialization poses.
 * - Shooting: Scoring positions and headings.
 * - Flowers: Intake positions and headings.
 * - Parking: Park locations at the end of autonomous routines.
 */
@Configurable
public class FieldPoses {

    // =========================================================================
    // RED ALLIANCE POSES
    // =========================================================================
    @Configurable
    public static class Red {

        @Configurable
        public static class Starting {
            public static Pose Start = new Pose(7, 64, Math.toRadians(0));
        }

        @Configurable
        public static class Shooting {
            public static Pose Shoot1 = new Pose(56, 18);
            public static double Shoot1Head = Math.toRadians(90);
        }

        @Configurable
        public static class Flowers {
            public static Pose Intake1 = new Pose(8, 8);
            public static double Intake1Head = Math.toRadians(270);
            public static Pose Intake1Ctrl1 = new Pose(30, 20);
        }

        @Configurable
        public static class Parking {
            public static Pose Park = new Pose(11, 83);
            public static double ParkHead = Math.toRadians(0);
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
