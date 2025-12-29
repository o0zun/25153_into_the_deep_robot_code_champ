package org.firstinspires.ftc.teamcode.Subsystems.Intake;

import androidx.core.math.MathUtils;

import com.arcrobotics.ftclib.command.Command;
import com.arcrobotics.ftclib.command.InstantCommand;
import com.arcrobotics.ftclib.command.RunCommand;
import com.arcrobotics.ftclib.command.SubsystemBase;
import com.arcrobotics.ftclib.controller.PIDController;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DigitalChannel;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.VoltageSensor;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.Constants.IntakeConstants;
import org.firstinspires.ftc.teamcode.Utils.MotorUtils;

/**
 * This subsystem controls the intake slider with PID.
 */
public class IntakeSliderSubsystem extends SubsystemBase {

    private final DcMotor IntakeliderMotor;
    private final DigitalChannel limitSwitch;
    private final VoltageSensor voltageSensor;

    private double lastLimitedOutput = 0.0;
    private static final double MAX_CHANGE_PER_CYCLE = 0.005;

    private final PIDController controller = new PIDController(
            IntakeConstants.kP,
            IntakeConstants.kI,
            IntakeConstants.kD
    );

    private final Telemetry telemetry;

    public IntakeSliderSubsystem(HardwareMap hardwareMap, Telemetry telemetry) {

        // Setting up motors and etc.
        limitSwitch = hardwareMap.digitalChannel.get("limitSwitch");

        IntakeliderMotor = hardwareMap.dcMotor.get(IntakeConstants.INTAKE_SLIDER_MOTOR);

        IntakeliderMotor.setDirection(IntakeConstants.INTAKE_SLIDER_DIRECTION);

        MotorUtils.resetMotorEncoders(IntakeliderMotor, false);

        IntakeliderMotor.setZeroPowerBehavior(IntakeConstants.INTAKE_MOTOR_ZERO_POWER_BEHAVIOR);

        controller.setTolerance(IntakeConstants.CONTROLLER_TOLERANCE);

        voltageSensor = hardwareMap.voltageSensor.iterator().next();

        this.telemetry = telemetry;
    }

    @Override
    public void periodic() {
        // Checking the limit switch
        if(limitSwitch.getState() && getCurrentPosition() != 0) {
            MotorUtils.resetMotorEncoders(IntakeliderMotor,false);
            IntakeliderMotor.setDirection(IntakeConstants.INTAKE_SLIDER_DIRECTION);
        }

        // telemetry stuff
        telemetry.addData("Intake Slider Position", getCurrentPosition());
        telemetry.addData("Error", controller.getSetPoint() - getCurrentPosition());
        telemetry.addData("Power", IntakeliderMotor.getPower());
        telemetry.addData("Intake Slider Limit Switch", limitSwitch.getState());
        telemetry.update();

    }

    public void setMotorPowers(double power) {


        if (getCurrentPosition() >= 850){
            power = MathUtils.clamp(power, -0.5,0);
        }

        IntakeliderMotor.setPower(power);

        // If the slider position is grater or equal to 850, the given power is clamped between -0.5 and 0.
        // So the slider length is limited in the code and it can't go beyond the set point.
    }

    public double getCurrentPosition() {
        return IntakeliderMotor.getCurrentPosition();
    }

    public void setSliderGoal(double ticks) {
        controller.setSetPoint(ticks);
    }

    public boolean atGoal() {
        return controller.atSetPoint();
    }

    public void runSlider(double ticks) {
        double output = controller.calculate(getCurrentPosition(), ticks);
        double voltageConstant = 13/voltageSensor.getVoltage();

        output = MathUtils.clamp(output, IntakeConstants.MIN_OUTPUT, IntakeConstants.MAX_OUTPUT);

        double limited = clampRate(output, lastLimitedOutput, MAX_CHANGE_PER_CYCLE);
        lastLimitedOutput = limited;

        setMotorPowers(output*voltageConstant);


    }

    private double clampRate(double desired, double current, double maxChange) {
        double delta = desired - current;
        if (Math.abs(delta) > maxChange) {
            delta = Math.signum(delta) * maxChange;
        }
        return current + delta;
    }


}