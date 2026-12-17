package org.firstinspires.ftc.teamcode.pedro;

import static com.pedropathing.api.Paths.*;

import com.bylazar.configurables.annotations.Configurable;
import com.pedropathing.paths.Path;

@Configurable
public class Paths {

    // Push1TipParkPoses
    public static Path StartToPartnerPark() {
        return line(Poses.StartPoses.Start, Poses.Push1TipParkPoses.PartnerPark).constant(Poses.Push1TipParkPoses.PartnerParkHead);
    }

    public static Path PartnerParkToLaunch1() {
        return line(Poses.Push1TipParkPoses.PartnerPark, Poses.Push1TipParkPoses.Launch1).constant(Poses.Push1TipParkPoses.Launch1Head);
    }

    public static Path Launch1ToGardenPreInt() {
        return line(Poses.Push1TipParkPoses.Launch1, Poses.Push1TipParkPoses.GardenPreInt).constant(Poses.Push1TipParkPoses.GardenIntHead);
    }

    public static Path GardenPreIntToGardenInt() {
        return line(Poses.Push1TipParkPoses.GardenPreInt, Poses.Push1TipParkPoses.GardenInt).constant(Poses.Push1TipParkPoses.GardenIntHead);
    }

    public static Path GardenIntToLaunch2() {
        return curve(Poses.Push1TipParkPoses.GardenInt, Poses.Push1TipParkPoses.Launch2Ctrl1, Poses.Push1TipParkPoses.Launch2Ctrl2, Poses.Push1TipParkPoses.Launch2).constant(
                Poses.Push1TipParkPoses.Launch2Head
        );
    }

    public static Path GardenIntToLaunch1() {
        return line(Poses.Push1TipParkPoses.GardenInt, Poses.Push1TipParkPoses.Launch1).constant(Poses.Push1TipParkPoses.Launch1Head);
    }

    public static Path Launch2ToParkL() {
        return line(Poses.Push1TipParkPoses.Launch2, Poses.Push1TipParkPoses.ParkL).constant(Poses.Push1TipParkPoses.ParkHeadL);
    }

    public static Path Launch1ToParkR() {
        return curve(Poses.Push1TipParkPoses.Launch1, Poses.Push1TipParkPoses.ParkRCtrl, Poses.Push1TipParkPoses.ParkR).constant(Poses.Push1TipParkPoses.ParkHeadR);
    }

    // Solo1TipParkPoses
    public static Path SStartToLaunch() {
        return line(Poses.StartPoses.SideStart, Poses.Solo1TipParkPoses.Launch).constant(Poses.Solo1TipParkPoses.LaunchHead);
    }

    public static Path SLaunchToGardenPreInt() {
        return line(Poses.Solo1TipParkPoses.Launch, Poses.Solo1TipParkPoses.GardenPreInt).constant(Poses.Solo1TipParkPoses.GardenIntHead);
    }

    public static Path SGardenPreIntToGardenInt() {
        return line(Poses.Solo1TipParkPoses.GardenPreInt, Poses.Solo1TipParkPoses.GardenInt).constant(Poses.Solo1TipParkPoses.GardenIntHead);
    }

    public static Path SGardenIntToLaunch() {
        return line(Poses.Solo1TipParkPoses.GardenInt, Poses.Solo1TipParkPoses.Launch).constant(Poses.Solo1TipParkPoses.LaunchHead);
    }

    public static Path SLaunchToPark() {
        return curve(Poses.Solo1TipParkPoses.Launch, Poses.Solo1TipParkPoses.ParkCtrl, Poses.Solo1TipParkPoses.Park).constant(Poses.Solo1TipParkPoses.ParkHead);
    }

    // Park2TipPoses
    public static Path DStartToPartnerPark() {
        return line(Poses.StartPoses.Start, Poses.Park2TipPoses.PartnerPark).constant(Poses.Park2TipPoses.PartnerParkHead);
    }

    public static Path DStartToLaunch1() {
        return line(Poses.StartPoses.Start, Poses.Park2TipPoses.Launch1).linear(Poses.Park2TipPoses.PartnerParkHead, Poses.Park2TipPoses.Launch1Head);
    }

    public static Path DPartnerParkToLaunch1() {
        return line(Poses.Park2TipPoses.PartnerPark, Poses.Park2TipPoses.Launch1).linear(Poses.Park2TipPoses.PartnerParkHead, Poses.Park2TipPoses.Launch1Head);
    }

    public static Path DLaunch1ToGardenPreInt() {
        return line(Poses.Park2TipPoses.Launch1, Poses.Park2TipPoses.GardenPreInt).linear(Poses.Park2TipPoses.Launch1Head, Poses.Park2TipPoses.GardenIntHead);
    }

    public static Path DGardenPreIntToGardenInt() {
        return line(Poses.Park2TipPoses.GardenPreInt, Poses.Park2TipPoses.GardenInt).constant(Poses.Park2TipPoses.GardenIntHead);
    }

    public static Path DGardenIntToLaunch2() {
        return line(Poses.Park2TipPoses.GardenInt, Poses.Park2TipPoses.Launch2).linear(Poses.Park2TipPoses.GardenIntHead, Poses.Park2TipPoses.Launch2Head);
    }

    public static Path DLaunch2ToNearFlowerPreInt() {
        return curve(
                Poses.Park2TipPoses.Launch2,
                Poses.Park2TipPoses.NearFlowerPreIntCtrl1,
                Poses.Park2TipPoses.NearFlowerPreInt
        ).linear(Poses.Park2TipPoses.Launch2Head, Poses.Park2TipPoses.NearFlowerIntHead);
    }

    public static Path DLaunch3ToNearFlowerPreInt() {
        return curve(
                Poses.Park2TipPoses.Launch3,
                Poses.Park2TipPoses.NearFlowerPreIntCtrl1,
                Poses.Park2TipPoses.NearFlowerPreInt
        ).tangent();
    }

    public static Path DNearFlowerPreIntToNearFlowerInt() {
        return line(Poses.Park2TipPoses.NearFlowerPreInt, Poses.Park2TipPoses.NearFlowerInt).constant(Poses.Park2TipPoses.NearFlowerIntHead);
    }

    public static Path DNearFlowerIntToLaunch3() {
        return curve(
                Poses.Park2TipPoses.NearFlowerInt,
                Poses.Park2TipPoses.Launch3Ctrl1,
                Poses.Park2TipPoses.Launch3Ctrl2,
                Poses.Park2TipPoses.Launch3
        ).reverseTangent();
    }

    public static Path DLaunch3ToSideFlowerPreInt() {
        return line(Poses.Park2TipPoses.Launch3, Poses.Park2TipPoses.SideFlowerPreInt).constant(Poses.Park2TipPoses.SideFlowerIntHead);
    }

    public static Path DSideFlowerPreIntToSideFlowerInt() {
        return line(Poses.Park2TipPoses.SideFlowerPreInt, Poses.Park2TipPoses.SideFlowerInt).constant(Poses.Park2TipPoses.SideFlowerIntHead);
    }

    public static Path DSideFlowerIntToLaunch3() {
        return line(Poses.Park2TipPoses.SideFlowerInt, Poses.Park2TipPoses.Launch3).linear(Poses.Park2TipPoses.SideFlowerIntHead, Poses.Park2TipPoses.MidParkHead);
    }

    public static Path DLaunch3ToSidePark() {
        return line(Poses.Park2TipPoses.Launch3, Poses.Park2TipPoses.SidePark).constant(Poses.Park2TipPoses.SideParkHead);
    }

    public static Path DLaunch3ToMidPark() {
        return line(Poses.Park2TipPoses.Launch3, Poses.Park2TipPoses.MidPark).constant(Poses.Park2TipPoses.MidParkHead);
    }

    // Synced3TipParkPose
    public static Path PStartToLaunch1() {
        return line(Poses.StartPoses.TripStart, Poses.Synced3TipParkPose.Launch1).constant(Poses.Synced3TipParkPose.Launch1Head);
    }

    public static Path PLaunch1ToGardenPreInt() {
        return line(Poses.Synced3TipParkPose.Launch1, Poses.Synced3TipParkPose.GardenPreInt).linear(Poses.Synced3TipParkPose.Launch1Head, Poses.Synced3TipParkPose.GardenIntHead);
    }

    public static Path PGardenPreIntToGardenInt() {
        return line(Poses.Synced3TipParkPose.GardenPreInt, Poses.Synced3TipParkPose.GardenInt).constant(Poses.Synced3TipParkPose.GardenIntHead);
    }

    public static Path PGardenIntToLaunch2() {
        return line(Poses.Synced3TipParkPose.GardenInt, Poses.Synced3TipParkPose.Launch2).linear(Poses.Synced3TipParkPose.GardenIntHead, Poses.Synced3TipParkPose.Launch2Head);
    }

    public static Path PLaunch2ToSideFlowerPreInt() {
        return line(Poses.Synced3TipParkPose.Launch2, Poses.Synced3TipParkPose.SideFlowerPreInt).constant(Poses.Synced3TipParkPose.SideFlowerIntHead);
    }

    public static Path PSideFlowerPreIntToSideFlowerInt() {
        return line(Poses.Synced3TipParkPose.SideFlowerPreInt, Poses.Synced3TipParkPose.SideFlowerInt).constant(Poses.Synced3TipParkPose.SideFlowerIntHead);
    }

    public static Path PSideFlowerIntToLaunch3() {
        return line(Poses.Synced3TipParkPose.SideFlowerInt, Poses.Synced3TipParkPose.Launch3).constant(Poses.Synced3TipParkPose.Launch3Head);
    }

    public static Path PLaunch3ToNearFlowerInt() {
        return curve(
                Poses.Synced3TipParkPose.Launch3,
                Poses.Synced3TipParkPose.NearFlowerIntCtrl1,
                Poses.Synced3TipParkPose.NearFlowerIntCtrl2,
                Poses.Synced3TipParkPose.NearFlowerInt
        ).constant(Poses.Synced3TipParkPose.NearFlowerIntHead);
    }

    public static Path PNearFlowerIntToLaunch4() {
        return curve(
                Poses.Synced3TipParkPose.NearFlowerInt,
                Poses.Synced3TipParkPose.Launch4Ctrl,
                Poses.Synced3TipParkPose.Launch4
        ).linear(Poses.Synced3TipParkPose.NearFlowerIntHead, Poses.Synced3TipParkPose.Launch4Head);
    }

    public static Path PLaunch4ToSweepInt() {
        return curve(
                Poses.Synced3TipParkPose.Launch4,
                Poses.Synced3TipParkPose.SweepIntCtrl1,
                Poses.Synced3TipParkPose.SweepIntCtrl2,
                Poses.Synced3TipParkPose.SweepInt
        ).tangent();
    }

    public static Path PSweepIntToLaunch5() {
        return curve(
                Poses.Synced3TipParkPose.SweepInt,
                Poses.Synced3TipParkPose.Launch5Ctrl,
                Poses.Synced3TipParkPose.Launch5
        ).reverseTangent();
    }

    public static Path PLaunch5ToPark() {
        return curve(
                Poses.Synced3TipParkPose.Launch5,
                Poses.Synced3TipParkPose.ParkCtrl,
                Poses.Synced3TipParkPose.Park
        ).linear(Poses.Synced3TipParkPose.Launch5Head, Poses.Synced3TipParkPose.ParkHead);
    }
}
