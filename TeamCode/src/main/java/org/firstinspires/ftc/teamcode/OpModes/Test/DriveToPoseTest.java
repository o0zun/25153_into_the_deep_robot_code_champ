package org.firstinspires.ftc.teamcode.OpModes.Test;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.arcrobotics.ftclib.command.CommandOpMode;
import com.arcrobotics.ftclib.command.InstantCommand;
import com.arcrobotics.ftclib.gamepad.GamepadEx;
import com.arcrobotics.ftclib.gamepad.GamepadKeys;
import com.pedropathing.localization.Pose;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Commands.DriveCommands.DriveToPoseCommand;
import org.firstinspires.ftc.teamcode.Subsystems.Drive.Drivetrain;
import org.firstinspires.ftc.teamcode.Subsystems.Drive.Odometry;

@Disabled
@TeleOp
public class DriveToPoseTest extends CommandOpMode {
    private Drivetrain drivetrain;
    private Odometry odometry;
    private GamepadEx gamepadEx;

    @Override
    public void initialize() {
        drivetrain = new Drivetrain(hardwareMap, telemetry);
        odometry = new Odometry(hardwareMap, telemetry);
        gamepadEx = new GamepadEx(gamepad1);
        telemetry = new MultipleTelemetry(FtcDashboard.getInstance().getTelemetry(), telemetry);

        gamepadEx.getGamepadButton(GamepadKeys.Button.LEFT_BUMPER)
                .whenPressed(new InstantCommand(()->{
                    odometry.setPose(new Pose(0,0,0));
                }));
        gamepadEx.getGamepadButton(GamepadKeys.Button.DPAD_UP)
                .whenPressed(new DriveToPoseCommand(drivetrain, odometry,
                        10,0,0,telemetry));
        gamepadEx.getGamepadButton(GamepadKeys.Button.DPAD_LEFT)
                .whenPressed(new DriveToPoseCommand(drivetrain, odometry,
                        0,-10,0,telemetry));
        gamepadEx.getGamepadButton(GamepadKeys.Button.DPAD_RIGHT)
                .whenPressed(new DriveToPoseCommand(drivetrain, odometry,
                        0,10,0,telemetry));
        gamepadEx.getGamepadButton(GamepadKeys.Button.DPAD_DOWN)
                .whenPressed(new DriveToPoseCommand(drivetrain, odometry,
                        -10,0,0,telemetry));
        gamepadEx.getGamepadButton(GamepadKeys.Button.LEFT_STICK_BUTTON)
                .whenPressed(new DriveToPoseCommand(drivetrain, odometry,
                        0,0,0,telemetry));
    }
}
