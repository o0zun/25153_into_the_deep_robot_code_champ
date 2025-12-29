package org.firstinspires.ftc.teamcode.OpModes.Test;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.arcrobotics.ftclib.command.CommandOpMode;
import com.arcrobotics.ftclib.command.InstantCommand;
import com.arcrobotics.ftclib.gamepad.GamepadEx;
import com.arcrobotics.ftclib.gamepad.GamepadKeys.Button;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Constants;
import org.firstinspires.ftc.teamcode.Subsystems.Grabber.GrabberSliderSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.Grabber.GrabberSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.Intake.IntakeSubsystem;

@Config
@TeleOp
public class IntakeTestBot extends CommandOpMode {

    private IntakeSubsystem grabber;
    public static double[] grabberPosition = {0.55, 0, 0.24, 0.5};
    public static IntakeSubsystem.IntakePositions enumPos = IntakeSubsystem.IntakePositions.START;

    private GamepadEx gamepad;
    @Override
    public void initialize() {
        telemetry = new MultipleTelemetry(FtcDashboard.getInstance().getTelemetry(), telemetry);
        grabber = new IntakeSubsystem(hardwareMap, telemetry);
        gamepad = new GamepadEx(gamepad1);

        configureBindings();

    }

    public void configureBindings() {
        gamepad.getGamepadButton(Button.A).whenPressed(grabber.runIntake(grabberPosition));

        gamepad.getGamepadButton(Button.B).whenPressed(grabber.runGrabberRotator(grabberPosition[0]));

        gamepad.getGamepadButton(Button.Y).whenPressed(grabber.runHookRotator(grabberPosition[1]));

        gamepad.getGamepadButton(Button.X).whenPressed(grabber.runClawRotator(grabberPosition[2]));

        gamepad.getGamepadButton(Button.LEFT_BUMPER).whenPressed(grabber.runOpenClaw());

        gamepad.getGamepadButton(Button.RIGHT_BUMPER).whenPressed(grabber.runCloseClaw());
        /*
        gamepad.getGamepadButton(Button.DPAD_UP)
                .whenPressed(new InstantCommand(()->{
            switch (enumPos)
            {
                case START:
                    grabberPosition = Constants.IntakePositions.START;
                    break;
                case PICK:
                    grabberPosition = Constants.IntakePositions.PICK;
                    break;
                case PREPICK:
                    grabberPosition = Constants.IntakePositions.PREPICK;
                    break;
                case DROP:
                    grabberPosition = Constants.IntakePositions.DROP;
                    break;
                case TRANSFER:
                    grabberPosition = Constants.IntakePositions.TRANSFER;
                    break;
            }
        }));
        gamepad.getGamepadButton(Button.DPAD_DOWN).whenPressed(new InstantCommand(()->{
            enumPos = enumPos;
        }));

         */
        gamepad.getGamepadButton(Button.DPAD_DOWN).whenPressed(grabber.runIntake(Constants.IntakePositions.START));
        gamepad.getGamepadButton(Button.DPAD_LEFT).whenPressed(grabber.runIntake(Constants.IntakePositions.PICK));
        gamepad.getGamepadButton(Button.DPAD_UP).whenPressed(grabber.runIntake(Constants.IntakePositions.PREPICK));
        gamepad.getGamepadButton(Button.DPAD_RIGHT).whenPressed(grabber.runIntake(Constants.IntakePositions.DROP));


    }

}