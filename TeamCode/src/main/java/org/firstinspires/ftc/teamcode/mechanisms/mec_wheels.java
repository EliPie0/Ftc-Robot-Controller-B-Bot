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

    //private DcMotor intake_wheels;
    double EqualizationPower;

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

//        intake_wheels = hwMap.get(DcMotor.class,"intake_wheels");
//        intake_wheels.setDirection(DcMotorSimple.Direction.REVERSE);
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

//    public void intakeMode(boolean intakeToggle, double intakeSpeed){
//        if (intakeToggle) {
//            intake_wheels.setPower(intakeSpeed);
//        } else {
//            intake_wheels.setPower(0);
//        }
//    }

    public void main(
            double x_axis,
            double y_axis,
            double rotation,
            double powerMulti) {

        // Apply rotation scaling independently
        rotation *= powerMulti;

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

