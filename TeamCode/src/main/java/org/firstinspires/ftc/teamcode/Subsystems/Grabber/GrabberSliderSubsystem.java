package org.firstinspires.ftc.teamcode.Subsystems.Grabber;

import androidx.core.math.MathUtils;

import com.arcrobotics.ftclib.command.Command;
import com.arcrobotics.ftclib.command.InstantCommand;
import com.arcrobotics.ftclib.command.SubsystemBase;
import com.arcrobotics.ftclib.controller.PIDController;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DigitalChannel;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.VoltageSensor;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.Constants.GrabberConstants;
import org.firstinspires.ftc.teamcode.Utils.MotorUtils;

/**
 * This subsystem controls the grabber slider with PID.
 */
public class GrabberSliderSubsystem extends SubsystemBase {

    private final DcMotor leftSliderMotor;
    private final DcMotor rightSliderMotor;
    private final DigitalChannel limitSwitch;
    private final VoltageSensor voltageSensor;

    private double lastLimitedOutput = 0.0;
    private static final double MAX_CHANGE_PER_CYCLE = 0.02;

    private final PIDController controller = new PIDController(
            GrabberConstants.kP,
            GrabberConstants.kI,
            GrabberConstants.kD
    );

    private final Telemetry telemetry;

    public GrabberSliderSubsystem(HardwareMap hardwareMap, Telemetry telemetry) {

        // setting up motors
        leftSliderMotor = hardwareMap.dcMotor.get(GrabberConstants.LEFT_SLIDER_MOTOR);
        rightSliderMotor = hardwareMap.dcMotor.get(GrabberConstants.RIGHT_SLIDER_MOTOR);

        leftSliderMotor.setDirection(GrabberConstants.LEFT_SLIDER_DIRECTION);
        rightSliderMotor.setDirection(GrabberConstants.RIGHT_SLIDER_DIRECTION);


        MotorUtils.resetMotorEncoders(leftSliderMotor, false);
        MotorUtils.resetMotorEncoders(rightSliderMotor, false);
        // We only want our pid controller to control the motors so we use RUN_WITHOUT_ENCODER mode.
        // This mode only disables the power given to the motor by the encoder and
        // doesn't cause encoder to be disabled completely.

        leftSliderMotor.setZeroPowerBehavior(GrabberConstants.LEFT_MOTOR_ZERO_POWER_BEHAVIOR);
        rightSliderMotor.setZeroPowerBehavior(GrabberConstants.RIGHT_MOTOR_ZERO_POWER_BEHAVIOR);

        controller.setTolerance(GrabberConstants.CONTROLLER_TOLERANCE);

        voltageSensor = hardwareMap.voltageSensor.iterator().next();

        limitSwitch = hardwareMap.digitalChannel.get("limitSwitchGrabber");

        this.telemetry = telemetry;
    }

    @Override
    public void periodic() {

        // Checking if limit switch is pressed. If yes, then it resets the motor encoders
        if(limitSwitch.getState() && getCurrentPosition() != 0) {
            MotorUtils.resetMotorEncoders(leftSliderMotor,false);
            MotorUtils.resetMotorEncoders(rightSliderMotor,false);

            leftSliderMotor.setDirection(GrabberConstants.LEFT_SLIDER_DIRECTION);
            rightSliderMotor.setDirection(GrabberConstants.RIGHT_SLIDER_DIRECTION);
            // To make sure the direction is not changed. Write to Orhun if ou want to hear an anecdote. :)
        }

        double output = controller.calculate(getCurrentPosition());
        double voltageComp = 13.0 / voltageSensor.getVoltage();

        output = MathUtils.clamp(output, GrabberConstants.MIN_OUTPUT, GrabberConstants.MAX_OUTPUT);

        double limited = clampRate(output, lastLimitedOutput, MAX_CHANGE_PER_CYCLE);
        lastLimitedOutput = limited;

        setMotorPowers(output * voltageComp);

        // Telemetry stuff
        telemetry.addData("Grabber Slider Position", getCurrentPosition());
        telemetry.addData("VoltageC", voltageComp);
        telemetry.addData("Error", controller.getSetPoint() - getCurrentPosition());
        telemetry.addData("Output (comp)", output * voltageComp);
        telemetry.addData("Power", leftSliderMotor.getPower());
        telemetry.addData("Grabber Slider Limit Switch", limitSwitch.getState());
        telemetry.update();

    }

    private double clampRate(double desired, double current, double maxChange) {
        double delta = desired - current;
        if (Math.abs(delta) > maxChange) {
            delta = Math.signum(delta) * maxChange;
        }
        return current + delta;
    }

    public void setMotorPowers(double power) {
        leftSliderMotor.setPower(power);
        rightSliderMotor.setPower(power);
    }

    public double getCurrentPosition() {
        return leftSliderMotor.getCurrentPosition();
    }

    public void setSliderGoal(double ticks) {
        controller.setSetPoint(ticks);
    }

    public boolean atGoal() {
        return controller.atSetPoint();
    }

    /**
     *
     * @param ticks Setpoint in ticks
     * @return Command that sets slider setpoint
     */
    public Command runSlider(double ticks) {
        return new InstantCommand(() -> setSliderGoal(ticks));
    }


}
