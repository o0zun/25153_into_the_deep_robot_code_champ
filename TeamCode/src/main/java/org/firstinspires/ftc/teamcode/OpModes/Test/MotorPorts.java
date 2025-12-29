package org.firstinspires.ftc.teamcode.OpModes.Test;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

import org.firstinspires.ftc.teamcode.Constants;

@Disabled
@TeleOp(name = "Motor Port Test")
public class MotorPorts extends OpMode {
    private DcMotor frontleftMotor;
    private DcMotor frontRightMotor;
    private DcMotor backRightMotor;
    private DcMotor backLeftMotor;
    @Override
    public void init() {
        frontleftMotor = hardwareMap.get(DcMotor.class, Constants.DrivetrainConstants.frontLeftMotorName);
        frontRightMotor = hardwareMap.get(DcMotor.class, Constants.DrivetrainConstants.frontRightMotorName);
        backRightMotor = hardwareMap.get(DcMotor.class, Constants.DrivetrainConstants.backRightMotorName);
        backLeftMotor = hardwareMap.get(DcMotor.class, Constants.DrivetrainConstants.backLeftMotorName);
    }

    @Override
    public void loop() {
        if (gamepad1.cross){
            frontleftMotor.setPower(0.5);
        }
        if (gamepad1.square){
            frontRightMotor.setPower(0.5);
        }
        if (gamepad1.triangle){
            backRightMotor.setPower(0.5);
        }
        if (gamepad1.circle){
            backLeftMotor.setPower(0.5);
        }
        else {
            backLeftMotor.setPower(0);
            frontleftMotor.setPower(0);
            frontRightMotor.setPower(0);
            backRightMotor.setPower(0);
        }
    }
}
