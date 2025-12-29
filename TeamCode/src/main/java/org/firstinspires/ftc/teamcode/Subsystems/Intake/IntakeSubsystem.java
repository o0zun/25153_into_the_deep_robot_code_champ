package org.firstinspires.ftc.teamcode.Subsystems.Intake;

import com.arcrobotics.ftclib.command.Command;
import com.arcrobotics.ftclib.command.InstantCommand;
import com.arcrobotics.ftclib.command.SubsystemBase;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.Constants;
import org.firstinspires.ftc.teamcode.Constants.IntakeConstants;
import org.firstinspires.ftc.teamcode.Constants.IntakePositions;

import org.firstinspires.ftc.robotcore.external.Telemetry;

/**
 * This subsystem has all the servos of the intake system and it only includes servo control.
 */
public class IntakeSubsystem extends SubsystemBase {
    private final Servo extensionRotator;
    private final Servo hookRotator;
    private final Servo clawRotator;
    private final Servo claw;

    // Same control system with grabber but for some reason it was not used
    public enum IntakePositions {
        PICK,
        DROP,
        TRANSFER,
        START,
        PREPICK
    }

    private final Telemetry telemetry;

    public IntakeSubsystem(HardwareMap hardwareMap, Telemetry telemetry) {
        this.telemetry = telemetry;

        extensionRotator = hardwareMap.servo.get(IntakeConstants.EXTENSION_NAME);
        hookRotator = hardwareMap.servo.get(IntakeConstants.HOOK_NAME);
        clawRotator = hardwareMap.servo.get(IntakeConstants.CLAW_ROTATOR_NAME);
        claw = hardwareMap.servo.get(IntakeConstants.CLAW_NAME);

        extensionRotator.setDirection(IntakeConstants.EXTENSION_DIRECTION);
        hookRotator.setDirection(IntakeConstants.HOOK_DIRECTION);
        clawRotator.setDirection(IntakeConstants.CLAW_ROTATOR_DIRECTION);
        claw.setDirection(IntakeConstants.CLAW_DIRECTION);

    }

    public void setIntakePosition(double[] position) {
        setExtensionRotator(position[0]);
        setHookRotator(position[1]);
        setClawRotator(position[2]);
        setClaw(position[3]);
    }

    // Methods and commands to set servo positions
    public void openClaw() {
        claw.setPosition(Constants.IntakePositions.clawOpen);
    }

    public void closeClaw() {
        claw.setPosition(Constants.IntakePositions.clawClose);
    }

    public void setExtensionRotator(double position) {
        extensionRotator.setPosition(position);
    }

    public void setHookRotator(double position) {
        hookRotator.setPosition(position);
    }

    public void setClawRotator(double position) {
        clawRotator.setPosition(position);
    }

    public void setClaw(double position) { claw.setPosition(position);}

    /**
     *
     * @param position array that has the position
     * @return Command that takes an array and sets every servo's position
     */
    public Command runIntake(double[] position) {
        return new InstantCommand(() -> setIntakePosition(position));
    }

    public Command runGrabberRotator(double position) {
        return new InstantCommand(() -> setExtensionRotator(position));
    }

    public Command runHookRotator(double position) {
        return new InstantCommand(() -> setHookRotator(position));
    }

    public Command runClawRotator(double position) {
        return new InstantCommand(() -> setClawRotator(position));
    }

    public Command runClaw(double position) {
        return new InstantCommand(() -> setClaw(position));
    }


    public Command runOpenClaw() {
        return new InstantCommand(() -> openClaw());
    }

    public Command runCloseClaw() {
        return new InstantCommand(() -> closeClaw());
    }
}
