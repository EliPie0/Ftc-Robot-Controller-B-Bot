
package org.firstinspires.ftc.teamcode.pedroPathing;

import com.pedropathing.algorithm.Foresight;
import com.pedropathing.algorithm.ForesightConfig;
import com.pedropathing.follower.Follower;
import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.revhub.drivetrains.MecanumConfig;
import com.pedropathing.revhub.localizers.PinpointConfig;
import com.pedropathing.revhub.localizers.PinpointLocalizer;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Constants {

    // Change to true ONLY after completing all tuning.
    public static final boolean TUNING_COMPLETE = false;

    // DRIVETRAIN CONFIGURATION
    public static MecanumConfig drivetrainConfig =
            new MecanumConfig(c -> {

                // Match your Driver Station motor names.
                c.frontLeftName.set("left_front");
                c.backLeftName.set("left_back");
                c.frontRightName.set("right_front");
                c.backRightName.set("right_back");

                c.frontLeftDirection.set(
                        DcMotorSimple.Direction.REVERSE);
                c.backLeftDirection.set(
                        DcMotorSimple.Direction.REVERSE);
                c.frontRightDirection.set(
                        DcMotorSimple.Direction.FORWARD);
                c.backRightDirection.set(
                        DcMotorSimple.Direction.FORWARD);

                c.manualBrakeMode.set(true);
            });

    // ODOMETRY CONFIGURATION
    // Replace with generated Pinpoint tuning results.
    public static PinpointConfig localizerConfig =
            new PinpointConfig(c -> {

                c.name.set("odometry");

                c.xPodOffset.set(0.0);
                c.yPodOffset.set(0.0);

                c.xPodDirection.set(
                        GoBildaPinpointDriver.EncoderDirection.FORWARD);

                c.yPodDirection.set(
                        GoBildaPinpointDriver.EncoderDirection.FORWARD);
            });

    // PATH FOLLOWING CONFIGURATION
    // Replace with generated Foresight tuning results.
    public static ForesightConfig foresightConfig =
            new ForesightConfig(c -> {
                // AutoTune results go here.
            });

    // CREATE THE PEDRO PATHING FOLLOWER
    public static Follower create(HardwareMap h) {

        if (!TUNING_COMPLETE) {
            throw new IllegalStateException(
                    "Complete Pedro Pathing AutoTune first."
            );
        }

        return new Follower(
                new PinpointLocalizer(h, localizerConfig),
                new Mecanum(h, drivetrainConfig),
                new Foresight(foresightConfig)
        );
    }
}
