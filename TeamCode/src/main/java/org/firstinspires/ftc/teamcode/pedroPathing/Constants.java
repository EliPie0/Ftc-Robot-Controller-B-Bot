
package org.firstinspires.ftc.teamcode.pedroPathing;

import com.pedropathing.algorithm.Foresight;
import com.pedropathing.algorithm.ForesightConfig;
import com.pedropathing.controllers.Controller;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Matrix;
import com.pedropathing.math.Vector2D;
import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.revhub.drivetrains.MecanumConfig;
import com.pedropathing.revhub.localizers.PinpointConfig;
import com.pedropathing.revhub.localizers.PinpointLocalizer;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

public class Constants {

    // Change to true ONLY after completing all tuning.
    public static final boolean TUNING_COMPLETE = true;

    // DRIVETRAIN CONFIGURATION
    public static MecanumConfig drivetrainConfig = new MecanumConfig(c -> {
        c.frontLeftName.set("back_left");
        c.frontRightName.set("back_right");
        c.backLeftName.set("front_left");
        c.backRightName.set("front_right");
        c.frontLeftDirection.set(DcMotorSimple.Direction.REVERSE);
        c.frontRightDirection.set(DcMotorSimple.Direction.REVERSE);
        c.backLeftDirection.set(DcMotorSimple.Direction.REVERSE);
        c.backRightDirection.set(DcMotorSimple.Direction.FORWARD);
    });

    // ODOMETRY CONFIGURATION
    // Replace with generated Pinpoint tuning results.
    public static PinpointConfig localizerConfig = new PinpointConfig(c -> {
        c.name.set("odometry");
        c.podType.set(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_SWINGARM_POD);
        c.xPodOffset.set(-6.806700098232961);
        c.yPodOffset.set(-3.1391110758143146);
        c.xPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD);
        c.yPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD);
        c.globalDistanceUnit.set(DistanceUnit.INCH);
        c.offsetUnits.set(DistanceUnit.INCH);
    });

    // PATH FOLLOWING CONFIGURATION
    // Replace with generated Foresight tuning results.
    public static ForesightConfig foresightConfig = new ForesightConfig(
            c -> {
                Controller primaryTranslationalForward = Controller.proportional(0.4409986116785003);
                Controller secondaryTranslationalForward = Controller.proportional(0.1629372033152783);
                Controller primaryTranslationalLateral = Controller.proportional(0.3);
                Controller secondaryTranslationalLateral = Controller.proportional(0.1);

                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));

                c.coast.set(Controller.proportionalFeedforward(0.02398409177792801));
                c.brake.set(Controller.proportionalFeedforward(0.020386478011238808));

                c.headingFeedback.set(Controller.proportional(3.8095699720104976));
                c.headingBrakeCoefficients.set(Vector2D.cartesian(0.04892252490256204, 0.008356417915983167));

                c.linearBrakeCoefficients.set(Matrix.diag(0.09046084872639691, 0.005221065668932975));
                c.quadraticBrakeCoefficients.set(Matrix.diag(0.0034955539478028303, 3.8086940576172634E-4));

                c.maxAchievableForwardVelocity.set(41.71539927695215);
                c.maxAchievableStrafeVelocity.set(17.12500838085079);
                c.naturalForwardDeceleration.set(14.62962705600814);
                c.naturalStrafeDeceleration.set(20.316455303450546);
            }
    );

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
