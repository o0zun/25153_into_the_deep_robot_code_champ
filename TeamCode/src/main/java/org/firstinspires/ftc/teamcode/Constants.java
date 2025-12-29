package org.firstinspires.ftc.teamcode;

import android.os.ParcelUuid;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo.Direction;

/**
 * This is the class that includes every variable that subsystems and other stuff use.
 * It has child classes for specific subsystems
 * This is really important because it enables us to modify the value of a variable and have it changed for all stuff that uses it.
 * With that, we don't have to hunt down the thing we want to change in every file.
 *
 */
public class Constants {

    public static class GrabberPositions {
        public static double[] PICK = {0.11, 1, 0.9};
        public static double[] HIGH_BAR = {0.82, 0.8, 0.9};
        public static double[] BASKET = {0.6, 0.9, 0.9};
        public static double[] TRANSFER = {0.98, 0.9, 0.9};

        public static double clawOpen = 0.45;
        public static double clawClose = 0.9;
    }

    @Config
    public static class GrabberConstants {

        public static String LEFT_SLIDER_MOTOR = "leftSliderMotor";
        public static String RIGHT_SLIDER_MOTOR = "rightSliderMotor";

        public static DcMotorSimple.Direction LEFT_SLIDER_DIRECTION = DcMotorSimple.Direction.REVERSE;
        public static DcMotorSimple.Direction RIGHT_SLIDER_DIRECTION = DcMotorSimple.Direction.FORWARD;

        public static DcMotor.ZeroPowerBehavior LEFT_MOTOR_ZERO_POWER_BEHAVIOR = DcMotor.ZeroPowerBehavior.BRAKE;
        public static DcMotor.ZeroPowerBehavior RIGHT_MOTOR_ZERO_POWER_BEHAVIOR = DcMotor.ZeroPowerBehavior.BRAKE;

        public static double MAX_OUTPUT = 0.75;
        public static double MIN_OUTPUT = -0.75;

        public static double kP = 0.009;
        public static double kI = 0.0;
        public static double kD = 0.0;
        public static double CONTROLLER_TOLERANCE = 0.0;

        public static String GRABBER_NAME = "grabberRotator";
        public static String HOOK_NAME = "hookRotator";
        public static String CLAW_NAME = "clawRotator";

        public static Direction GRABBER_DIRECTION = Direction.FORWARD;
        public static Direction HOOK_DIRECTION = Direction.FORWARD;
        public static Direction CLAW_DIRECTION = Direction.FORWARD;

        public static int SLIDER_PICK = 0;
        public static int SLIDER_HIGH_BAR = 1425;
        public static int SLIDER_BASKET = 2550;
        public static int SLIDER_TRANSFER = 0;
        public static int SLIDER_CLIMB = 1400;
        public static int SLIDER_HOLD = 2400;

    }

    @Config
    public static class IntakePositions {
        public static double[] START = {0.50, 0, 0.24, 0.5};
        public static double[] PICK = {0.50, 0.87, 0.21, 0.5};
        public static double[] DEFAULT = {0.50,0,0.8,0.5};
        public static double[] PREPICK = {0.50,0.4,0.24,0.5};
        public static double[] DROP = {0.85 ,0.5, 0.24, 0.5};
        public static double[] TRANSFER = {0.58, 0, 0.79, 0.5};

        public static double clawOpen = 1;
        public static double clawClose = 0;
    }


    @Config
    public static class IntakeConstants {

        public static String INTAKE_SLIDER_MOTOR = "IntakeSliderMotor";
        public static DcMotorSimple.Direction INTAKE_SLIDER_DIRECTION = DcMotorSimple.Direction.REVERSE;
        public static DcMotor.ZeroPowerBehavior INTAKE_MOTOR_ZERO_POWER_BEHAVIOR = DcMotor.ZeroPowerBehavior.BRAKE;

        public static double MAX_OUTPUT = 0.8;
        public static double MIN_OUTPUT = -0.8;

        public static double kP = 0.006;
        public static double kI = 0.0;
        public static double kD = 0.0;
        public static double CONTROLLER_TOLERANCE = 0.0;

        public static String EXTENSION_NAME = "IntakeExtensionRotator";
        public static String HOOK_NAME = "IntakeHookRotator";
        public static String CLAW_ROTATOR_NAME = "IntakeClawRotator";
        public static String CLAW_NAME = "IntakeClaw";

        public static Direction EXTENSION_DIRECTION = Direction.FORWARD;
        public static Direction HOOK_DIRECTION = Direction.FORWARD;
        public static Direction CLAW_ROTATOR_DIRECTION = Direction.FORWARD;
        public static Direction CLAW_DIRECTION = Direction.FORWARD;


    }



    @Config
    public static class DrivetrainConstants {

        public static String frontLeftMotorName = "frontLeftMotor";
        public static String backLeftMotorName = "backLeftMotor";
        public static String frontRightMotorName = "frontRightMotor";
        public static String backRightMotorName = "backRightMotor";

        public static DcMotor.Direction frontLeftMotorDirection = DcMotor.Direction.REVERSE;
        public static DcMotor.Direction backLeftMotorDirection = DcMotor.Direction.REVERSE;
        public static DcMotor.Direction frontRightMotorDirection = DcMotor.Direction.FORWARD;
        public static DcMotor.Direction backRightMotorDirection = DcMotor.Direction.FORWARD;

        public static double strafeRatioCompensation = 1.0;

        public static double Max_Auto_Speed_X = 0.7;
        public static double Max_Auto_Speed_Y = 0.7;
        public static double Max_Auto_Speed_Yaw = 0.7;

        public static double joystickDeadband = 0.05;
        public static double inputExponent = 3.0;

        public static double nominalVoltage = 13.0;



    }
}