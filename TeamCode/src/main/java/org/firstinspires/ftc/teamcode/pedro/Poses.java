package org.firstinspires.ftc.teamcode.pedro;

import com.bylazar.configurables.annotations.Configurable;
import com.pedropathing.math.Pose;

@Configurable
public class Poses {

    @Configurable
    public static class StartPoses {

        public static Pose Start = new Pose(7, 64);

        public static Pose getStart() {
            return new Pose(7, 64, Math.toRadians(0));
        }

        public static Pose TripStart = new Pose(54, 7);

        public static Pose getTripStart() {
            return new Pose(54, 7, Math.toRadians(90));
        }

        public static Pose SideStart = new Pose(31, 7);

        public static Pose getSideStart() {
            return new Pose(31, 7, Math.toRadians(90));
        }
    }

    @Configurable
    public static class Push1TipParkPoses {

        public static Pose PartnerPark = new Pose(11, 83);
        public static double PartnerParkHead = Math.toRadians(0);
        public static Pose Launch1 = new Pose(56, 18);
        public static double Launch1Head = Math.toRadians(90);
        public static Pose GardenPreInt = new Pose(7, 22);
        public static Pose GardenInt = new Pose(8, 7.7);
        public static double GardenIntHead = Math.toRadians(270);
        public static Pose Launch2 = new Pose(56, 125);
        public static double Launch2Head = Math.toRadians(270);
        public static Pose Launch2Ctrl1 = new Pose(48, 24);
        public static Pose Launch2Ctrl2 = new Pose(22, 132);
        public static Pose ParkL = new Pose(16, 119);
        public static Pose ParkR = new Pose(11, 94);
        public static Pose ParkRCtrl = new Pose(21, 51);
        public static double ParkHeadR = Math.toRadians(0);
        public static double ParkHeadL = Math.toRadians(0);
    }

    @Configurable
    public static class Solo1TipParkPoses {

        public static Pose Launch = new Pose(56, 18);
        public static double LaunchHead = Math.toRadians(90);
        public static Pose GardenPreInt = new Pose(22, 7);
        public static Pose GardenInt = new Pose(9, 7);
        public static double GardenIntHead = Math.toRadians(180);
        public static Pose Park = new Pose(0, 94);
        public static Pose ParkCtrl = new Pose(21, 51);
        public static double ParkHead = Math.toRadians(0);
    }

    @Configurable
    public static class Park2TipPoses {

        public static Pose PartnerPark = new Pose(10, 79);
        public static double PartnerParkHead = Math.toRadians(0);
        public static Pose Launch1 = new Pose(52, 25);
        public static double Launch1Head = Math.toRadians(90);
        public static Pose GardenPreInt = new Pose(7, 19);
        public static Pose GardenInt = new Pose(6.7, 7.4);
        public static double GardenIntHead = Math.toRadians(270);
        public static Pose Launch2 = new Pose(48.5, 121);
        public static double Launch2Head = Math.toRadians(255);
        public static Pose NearFlowerPreInt = new Pose(24, 47);
        public static Pose NearFlowerPreIntCtrl1 = new Pose(28, 105);
        //public static Pose NearFlowerPreIntCtrl2 = new Pose(67.5, 10.5);
        public static Pose NearFlowerInt = new Pose(12.7, 47);
        public static double NearFlowerIntHead = Math.toRadians(180);
        public static Pose Launch3 = new Pose(58, 121);
        public static Pose Launch3Ctrl1 = new Pose(32, 47);
        public static Pose Launch3Ctrl2 = new Pose(24, 108);
        public static double Launch3Head = Math.toRadians(270);
        public static Pose SideFlowerPreInt = new Pose(47, 118);
        public static Pose SideFlowerInt = new Pose(47, 131.0);
        public static double SideFlowerIntHead = Math.toRadians(90);
        public static Pose SidePark = new Pose(14, 122);
        public static double SideParkHead = Math.toRadians(0);
        public static Pose MidPark = new Pose(15, 94.5);
        public static double MidParkHead = Math.toRadians(0);
    }

    @Configurable
    public static class Synced3TipParkPose {

        public static Pose Launch1 = new Pose(54, 18);
        public static double Launch1Head = Math.toRadians(180);
        public static Pose GardenPreInt = new Pose(7, 18);
        public static Pose GardenInt = new Pose(6.7, 7.4);
        public static double GardenIntHead = Math.toRadians(270);
        public static Pose Launch2 = new Pose(43, 118);
        public static double Launch2Head = Math.toRadians(250);
        public static Pose SideFlowerPreInt = new Pose(47, 118);
        public static Pose SideFlowerInt = new Pose(47, 131.0);
        public static double SideFlowerIntHead = Math.toRadians(90);
        public static Pose Launch3 = new Pose(58, 118);
        public static double Launch3Head = Math.toRadians(180);
        public static Pose NearFlowerInt = new  Pose(11, 47);
        public static Pose NearFlowerIntCtrl1 = new Pose(15, 100);
        public static Pose NearFlowerIntCtrl2 = new Pose(39, 38);
        public static double NearFlowerIntHead = Math.toRadians(180);
        public static Pose Launch4 = new Pose(36, 12);
        public static Pose Launch4Ctrl = new Pose(33, 46);
        public static double Launch4Head = Math.toRadians(58);
        public static Pose SweepInt = new Pose(36,126);
        public static Pose SweepIntCtrl1 = new Pose(86,88);
        public static Pose SweepIntCtrl2 = new Pose(54,126);
        public static Pose Launch5 = new Pose(56,20);
        public static Pose Launch5Ctrl = new Pose(72,114);
        public static double Launch5Head = Math.toRadians(85);
        public static Pose Park = new Pose(10, 114);
        public static Pose ParkCtrl = new Pose(32, 32);
        public static double ParkHead = Math.toRadians(0);
    }
}
