package org.firstinspires.ftc.teamcode.mechanisms;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;


import org.firstinspires.ftc.robotcore.external.JavaUtil;

public class mec_wheels {

    //Motors
    private DcMotorEx front_left;
    double tprFrontLeft;
    double frontLPower;

    private DcMotorEx front_right;
    double tprFrontRight;
    double frontRPower;

    private DcMotorEx back_left;
    double tprBackLeft;
    double backLPower;

    private DcMotorEx back_right;
    double tprBackRight;
    double backRPower;

    private DcMotor intake_wheels;

    private DcMotorEx nectar_fw;
    private DcMotorEx pollen_fw;

    private double tprNectarFw;
    private double tprPollenFw;

    double driveSpeed;

    //init for everything
    public void init(HardwareMap hwMap){
        //DcMotor Init
        front_left = hwMap.get(DcMotorEx.class, "front_left");
        front_left.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
        front_left.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        tprFrontLeft = front_left.getMotorType().getTicksPerRev();
        front_left.setDirection(DcMotorEx.Direction.REVERSE);

        front_right = hwMap.get(DcMotorEx.class, "front_right");
        front_right.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
        front_right.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        front_right.setDirection(DcMotorEx.Direction.FORWARD);
        tprFrontRight = front_right.getMotorType().getTicksPerRev();

        back_left = hwMap.get(DcMotorEx.class, "back_left");
        back_left.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
        back_left.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        back_left.setDirection(DcMotorSimple.Direction.REVERSE);
        tprBackLeft = back_left.getMotorType().getTicksPerRev();

        back_right = hwMap.get(DcMotorEx.class, "back_right");
        back_right.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
        back_right.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        back_right.setDirection(DcMotorEx.Direction.REVERSE);
        tprBackRight = back_right.getMotorType().getTicksPerRev();

        intake_wheels = hwMap.get(DcMotor.class,"intake_wheels");
        intake_wheels.setDirection(DcMotorSimple.Direction.FORWARD);

        intake_wheels = hwMap.tryGet(DcMotor.class, "intake_wheels");

        if (intake_wheels == null) {
            throw new IllegalStateException(
                    "intake_wheels is missing from active hardware configuration!"
            );
        }

        nectar_fw = hwMap.get(DcMotorEx.class, "nectar_fw");
        nectar_fw.setDirection(DcMotorSimple.Direction.REVERSE);
        nectar_fw.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        nectar_fw.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        tprNectarFw = nectar_fw.getMotorType().getTicksPerRev();
        nectar_fw.setPower(0);

        pollen_fw = hwMap.get(DcMotorEx.class, "pollen_fw");
        pollen_fw.setDirection(DcMotorSimple.Direction.FORWARD);
        pollen_fw.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        pollen_fw.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        tprPollenFw = pollen_fw.getMotorType().getTicksPerRev();
        pollen_fw.setPower(0);
    }

    public void setFrontLeft(double power) {
        front_left.setPower(power);
    }

    public void setFrontRight(double power) {
        front_right.setPower(power);
    }

    public void setBackLeft(double power) {
        back_left.setPower(power);
    }

    public void setBackRight(double power) {
        back_right.setPower(power);
    }

    // Set intake power directly
    public void setIntake(double power) {
        intake_wheels.setPower(
                Math.max(-1.0, Math.min(1.0, power))
        );
    }

    // Toggle intake
    public void intakeMode(boolean intakeToggle, double intakeSpeed) {
        if (intakeToggle) {
            setIntake(intakeSpeed);
        } else {
            setIntake(0);
        }
    }

    // Set nectar flywheel power
    public void setNectarFw(double power) {
        nectar_fw.setPower(
                Math.max(-1.0, Math.min(1.0, power))
        );
    }

    // Set pollen flywheel power
    public void setPollenFw(double power) {
        pollen_fw.setPower(
                Math.max(-1.0, Math.min(1.0, power))
        );
    }

    public void nectarFwMode(boolean enabled, double speed) {
        setNectarFw(enabled ? speed : 0);
    }

    public void pollenFwMode(boolean enabled, double speed) {
        setPollenFw(enabled ? speed : 0);
    }

    // Get nectar flywheel speed in rotations per second
    public double returnNectarFwVelocity() {
        return nectar_fw.getVelocity() / tprNectarFw;
    }

    // Get pollen flywheel speed in rotations per second
    public double returnPollenFwVelocity() {
        return pollen_fw.getVelocity() / tprPollenFw;
    }

    // Stop all three motors
    public void stopMechanisms() {
        setIntake(0);
        setNectarFw(0);
        setPollenFw(0);
    }

    public double returnFrontLeftPower(){
        return front_left.getVelocity() / tprFrontLeft;
    }

    public double returnFrontRightPower(){
        return front_right.getVelocity() / tprFrontRight;
    }

    public double returnBackLeftPower(){
        return back_left.getVelocity() / tprBackLeft;
    }

    public double returnBackRightPower(){

        return back_right.getVelocity() / tprBackRight;
    }
    public void turboMode(boolean turboToggle){
        if (turboToggle){
            driveSpeed = 1;
        } else {
            driveSpeed = 0.6;
        }
    }

    public void main(
            double x_axis,
            double y_axis,
            double rotation,
            double powerMulti) {

        // Apply rotation scaling independently
        rotation *= powerMulti;

        x_axis = -x_axis;

        // Mecanum mixing
        frontLPower = y_axis + x_axis + rotation;
        frontRPower = y_axis - x_axis - rotation;
        backLPower  = y_axis - x_axis + rotation;
        backRPower  = y_axis + x_axis - rotation;

        // Normalize to keep every motor within [-1, 1]
        double maxPower = Math.max(
                1.0,
                Math.max(
                        Math.max(Math.abs(frontLPower),
                                Math.abs(frontRPower)),
                        Math.max(Math.abs(backLPower),
                                Math.abs(backRPower))
                )
        );

        frontLPower /= maxPower;
        frontRPower /= maxPower;
        backLPower /= maxPower;
        backRPower /= maxPower;

        // Apply normal/turbo speed
        setFrontLeft(frontLPower * driveSpeed);
        setFrontRight(frontRPower * driveSpeed);
        setBackLeft(backLPower * driveSpeed);
        setBackRight(backRPower * driveSpeed);
    }


}

