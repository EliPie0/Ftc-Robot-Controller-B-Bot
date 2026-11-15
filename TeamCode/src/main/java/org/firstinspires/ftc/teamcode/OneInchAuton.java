
package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.mechanisms.mec_wheels;

@Autonomous(name = "One Inch Auton")
public class OneInchAuton extends OpMode {

    mec_wheels drive = new mec_wheels();
    ElapsedTime timer = new ElapsedTime();

    @Override
    public void init() {
        drive.init(hardwareMap);
        drive.turboMode(false);
    }

    @Override
    public void start() {
        timer.reset();
    }

    @Override
    public void loop() {

        if (timer.seconds() < 0.5) {
            // Move forward slowly for half a second
            drive.main(0, 0.3, 0, 1);
        } else {
            // Stop
            drive.main(0, 0, 0, 1);
        }
    }

    @Override
    public void stop() {
        drive.main(0, 0, 0, 1);
    }
}
