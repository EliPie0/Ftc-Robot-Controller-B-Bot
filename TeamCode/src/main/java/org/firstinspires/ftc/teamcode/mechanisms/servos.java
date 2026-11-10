package org.firstinspires.ftc.teamcode.mechanisms;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.gamepad1;

import android.os.Binder;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class servos {

    private Servo pollen_gate;
    private Servo nectar_gate;

//    private CRServo indexer_wheel;
//    private DcMotor intake_wheels;
//    private DcMotor outake_wheel;
//    boolean lastIndexerToggle = false;

    public void init(HardwareMap hwMap) {
        pollen_gate = hwMap.get(Servo.class, "pollen_gate");
        nectar_gate = hwMap.get(Servo.class, "nectar_gate");
    }

    public void pollenGate(boolean gateMode) {
        pollen_gate.setPosition(gateMode ? 1.0 : 0.0);
    }

    public void nectarGate(boolean gateMode) {
        nectar_gate.setPosition(gateMode ? 1.0 : 0.0);
    }
}