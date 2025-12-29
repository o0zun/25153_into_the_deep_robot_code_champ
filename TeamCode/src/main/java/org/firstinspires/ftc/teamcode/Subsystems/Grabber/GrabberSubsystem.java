package org.firstinspires.ftc.teamcode.Subsystems.Grabber;

import static org.firstinspires.ftc.teamcode.Constants.GrabberPositions;
import static org.firstinspires.ftc.teamcode.Constants.GrabberConstants;

import com.arcrobotics.ftclib.command.Command;
import com.arcrobotics.ftclib.command.InstantCommand;
import com.arcrobotics.ftclib.command.SubsystemBase;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.Telemetry;

/**
 * This subsystem has all the servos of the grabber system and it only includes servo control.
 */
public class GrabberSubsystem extends SubsystemBase {
    private final Servo grabberRotator;
    private final Servo hookRotator;
    private final Servo clawRotator;

    private boolean autoScoreEnabled = false;

    private final Telemetry telemetry;

    public enum Positions {
        PICK,
        HIGH_BAR,
        BASKET,
        TRANSFER

    }

    public GrabberSubsystem(HardwareMap hardwareMap, Telemetry telemetry) {

        // setting up servos
        grabberRotator = hardwareMap.get(Servo.class, GrabberConstants.GRABBER_NAME);
        hookRotator = hardwareMap.get(Servo.class, GrabberConstants.HOOK_NAME);
        clawRotator = hardwareMap.get(Servo.class, GrabberConstants.CLAW_NAME);

        grabberRotator.setDirection(GrabberConstants.GRABBER_DIRECTION);
        hookRotator.setDirection(GrabberConstants.HOOK_DIRECTION);
        clawRotator.setDirection(GrabberConstants.CLAW_DIRECTION);

        this.telemetry = telemetry;
    }

    @Override
    public void periodic() {
        telemetry.addData("autoScore", autoScoreEnabled);
        telemetry.update();
    }

    /**
     * Method to set all servo positions of the system
     * @param grabberPosition an array that contains 3 servo position
     */
    public void setGrabberPosition(double[] grabberPosition) {
        setGrabberRotator(grabberPosition[0]);
        setHookRotator(grabberPosition[1]);
        setClawRotator(grabberPosition[2]);
    }

    public void openClaw() {
        clawRotator.setPosition(GrabberPositions.clawOpen);
    }

    public void closeClaw() {
        clawRotator.setPosition(GrabberPositions.clawClose);
    }

    public void setGrabberRotator(double position) {
        grabberRotator.setPosition(position);
    }

    public void setHookRotator(double position) {
        hookRotator.setPosition(position);
    }

    public void setClawRotator(double position) {
        clawRotator.setPosition(position);
    }

    public void setAutoScoreEnabled(boolean enabled) {
        autoScoreEnabled = enabled;
    }

    public boolean isAutoScoreEnabled() {
        return autoScoreEnabled;
    }


    /**
     *
     * @param positions enum that sets the position of the grabber
     * @return Command that takes grabber position enum and sets the grabber position
     */
    public Command runGrabberWithStates(Positions positions) {
        double[] goalPose = {0, 0, 0};

        switch (positions) {
            case PICK:
                goalPose = GrabberPositions.PICK;
                break;
            case HIGH_BAR:
                goalPose = GrabberPositions.HIGH_BAR;
                break;
            case BASKET:
                goalPose = GrabberPositions.BASKET;
                break;
            case TRANSFER:
                goalPose = GrabberPositions.TRANSFER;
                break;
        }


        double[] finalGoalPose = goalPose;
        return new InstantCommand(() -> setGrabberPosition(finalGoalPose));
    }


    // Commands that run individual servos of the grabber subsystem
    public Command runGrabber(double[] position) {
        return new InstantCommand(() -> setGrabberPosition(position));
    }

    public Command runGrabberRotator(double position) {
        return new InstantCommand(() -> setGrabberRotator(position));
    }

    public Command runHookRotator(double position) {
        return new InstantCommand(() -> setHookRotator(position));
    }

    public Command runClawRotator(double position) {
        return new InstantCommand(() -> setClawRotator(position));
    }

    public Command runOpenClaw() {
        return new InstantCommand(() -> openClaw());
    }

    public Command runCloseClaw() {
        return new InstantCommand(() -> closeClaw());
    }
}