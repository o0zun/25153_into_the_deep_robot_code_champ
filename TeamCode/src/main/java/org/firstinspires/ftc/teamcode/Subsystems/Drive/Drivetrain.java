package org.firstinspires.ftc.teamcode.Subsystems.Drive;

import com.arcrobotics.ftclib.command.SubsystemBase;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.IMU;
import com.qualcomm.robotcore.hardware.VoltageSensor;
import com.qualcomm.robotcore.util.Range;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.teamcode.Constants.DrivetrainConstants;

/**
 * This is the subsystem that controls the drivetrain for robot movement.
 */
public class Drivetrain extends SubsystemBase {

    // Motor references
    private   final DcMotor frontLeftMotor;
    private final DcMotor frontRightMotor;
    private final DcMotor backLeftMotor;
    private final DcMotor backRightMotor;

    // IMU for heading
    private final IMU imu;
    private IMU.Parameters imuParams;

    private final Telemetry telemetry;

    // Voltage sensor
    private final VoltageSensor voltageSensor;
    private double currentVoltage = 12.0; // just a default fallback

    private double desiredHeading = 0.0;

    public Drivetrain(HardwareMap hardwareMap, Telemetry telemetry) {
        this.telemetry = telemetry;

        // Initialize motors
        frontLeftMotor = hardwareMap.get(DcMotor.class, DrivetrainConstants.frontLeftMotorName);
        backLeftMotor  = hardwareMap.get(DcMotor.class, DrivetrainConstants.backLeftMotorName);
        frontRightMotor= hardwareMap.get(DcMotor.class, DrivetrainConstants.frontRightMotorName);
        backRightMotor = hardwareMap.get(DcMotor.class, DrivetrainConstants.backRightMotorName);

        // Directions
        frontLeftMotor.setDirection(DrivetrainConstants.frontLeftMotorDirection);
        backLeftMotor.setDirection(DrivetrainConstants.backLeftMotorDirection);
        frontRightMotor.setDirection(DrivetrainConstants.frontRightMotorDirection);
        backRightMotor.setDirection(DrivetrainConstants.backRightMotorDirection);

        // Zero power behavior
        setAllZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        imu = hardwareMap.get(IMU.class, "imu");
        initIMUParameters();
        imu.initialize(imuParams);

        voltageSensor = hardwareMap.voltageSensor.iterator().next();
    }

    @Override
    public void periodic() {
        // Read battery voltage
        currentVoltage = voltageSensor.getVoltage();

        // Show debug info
        telemetry.addData("IMU Heading (deg)", getHeadingDegrees());
        telemetry.addData("Voltage", currentVoltage);
        telemetry.update();
    }

    /**
     * Initialize IMU parameters according to the imu orientation.
     */
    private void initIMUParameters() {
        imuParams = new IMU.Parameters(new RevHubOrientationOnRobot(
                RevHubOrientationOnRobot.LogoFacingDirection.UP,
                RevHubOrientationOnRobot.UsbFacingDirection.BACKWARD
        ));
    }

    public double getHeadingRadians() {
        return imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.RADIANS);
    }

    public double getHeadingDegrees() {
        return imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.DEGREES);
    }

    public void resetHeading() {
        imu.initialize(imuParams);
        imu.resetYaw();
        desiredHeading = 0.0;
    }

    /**
     * Method that applies voltage compensation to the motor powers.
     * @param basePower Power value which the compensation is applied to
     * @return Power value after voltage compensation
     */
    private double applyVoltageCompensation(double basePower) {
        double nominalVoltage = DrivetrainConstants.nominalVoltage; // e.g. 12.6
        if (currentVoltage < 1.0) {
            // fallback to avoid division by zero if sensor fails
            return basePower;
        }
        double scale = nominalVoltage / currentVoltage;
        double compensated = basePower * scale;
        // clamp final
        return Range.clip(compensated, -1.0, 1.0);
    }

    /**
     * Method that drives the robot field oriented
     * @param x sideways
     * @param y forwards
     * @param r rotation
     */
    public void drive(double x, double y, double r) {
       x = applyDeadbandAndScaling(x);
       y = applyDeadbandAndScaling(y);
       r = applyDeadbandAndScaling(r);

        double botHeading = getHeadingRadians();
        double rotX = x * Math.cos(-botHeading) - y * Math.sin(-botHeading);
        double rotY = x * Math.sin(-botHeading) + y * Math.cos(-botHeading);


        rotX *= DrivetrainConstants.strafeRatioCompensation;

        rotX = Range.clip(rotX, -DrivetrainConstants.Max_Auto_Speed_X, DrivetrainConstants.Max_Auto_Speed_X);
        rotY = Range.clip(rotY, -DrivetrainConstants.Max_Auto_Speed_Y, DrivetrainConstants.Max_Auto_Speed_Y);
        r    = Range.clip(r,   -DrivetrainConstants.Max_Auto_Speed_Yaw, DrivetrainConstants.Max_Auto_Speed_Yaw);

        double fl = (rotY + rotX + r);
        double bl = (rotY - rotX + r);
        double fr = (rotY - rotX - r);
        double br = (rotY + rotX - r);

        double max = Math.max(Math.abs(rotY) + Math.abs(rotX) + Math.abs(r), 1);

        double flV = fl / max;
        double blV = bl / max;
        double frV = fr / max;
        double brV = br / max;

        fl = applyVoltageCompensation(fl);
        bl = applyVoltageCompensation(bl);
        fr = applyVoltageCompensation(fr);
        br = applyVoltageCompensation(br);

        setMotorPowers(fl, bl, fr, br);
    }

    /**
     * Method that drives the robot, robot centric
     * @param x sideways
     * @param y forwards
     * @param r rotation
     */
    public void driveRobotCentric(double x, double y, double r) {

        double rotX = x;
        double rotY = y;

        rotX *= DrivetrainConstants.strafeRatioCompensation;

        rotX = Range.clip(rotX, -DrivetrainConstants.Max_Auto_Speed_X, DrivetrainConstants.Max_Auto_Speed_X);
        rotY = Range.clip(rotY, -DrivetrainConstants.Max_Auto_Speed_Y, DrivetrainConstants.Max_Auto_Speed_Y);
        r    = Range.clip(r,   -DrivetrainConstants.Max_Auto_Speed_Yaw, DrivetrainConstants.Max_Auto_Speed_Yaw);

        double fl = (rotY + rotX + r);
        double bl = (rotY - rotX + r);
        double fr = (rotY - rotX - r);
        double br = (rotY + rotX - r);

        double max = Math.max(Math.abs(fl), Math.max(Math.abs(fr),
                Math.max(Math.abs(bl), Math.abs(br))));
        if (max < 1.0) max = 1.0;

        double flV = fl / max;
        double blV = bl / max;
        double frV = fr / max;
        double brV = br / max;

        fl = applyVoltageCompensation(fl);
        bl = applyVoltageCompensation(bl);
        fr = applyVoltageCompensation(fr);
        br = applyVoltageCompensation(br);

        setMotorPowers(fl, bl, fr, br);
    }

    // Reusable method to set powers

    /**
     * Method that sets the motor powers for all drivetrain motors
     * @param fl front left
     * @param bl back left
     * @param fr front right
     * @param br back right
     */
    public void setMotorPowers(double fl, double bl, double fr, double br) {
        frontLeftMotor.setPower(fl);
        backLeftMotor.setPower(bl);
        frontRightMotor.setPower(fr);
        backRightMotor.setPower(br);
    }

    /**
     * Basic approach: if absolute value below deadband -> 0, else do cubic scaling.
     */
    private double applyDeadbandAndScaling(double value) {
        double deadband = DrivetrainConstants.joystickDeadband;
        if (Math.abs(value) < deadband) {
            return 0.0;
        }
        double scaled = Math.pow(Math.abs(value), DrivetrainConstants.inputExponent);
        return Math.copySign(scaled, value);
    }

    private double normalizeRadians(double angle) {
        while (angle > Math.PI)  angle -= 2.0 * Math.PI;
        while (angle < -Math.PI) angle += 2.0 * Math.PI;
        return angle;
    }

    public void setAllZeroPowerBehavior(DcMotor.ZeroPowerBehavior behavior) {
        frontLeftMotor.setZeroPowerBehavior(behavior);
        backLeftMotor.setZeroPowerBehavior(behavior);
        frontRightMotor.setZeroPowerBehavior(behavior);
        backRightMotor.setZeroPowerBehavior(behavior);
    }

}
