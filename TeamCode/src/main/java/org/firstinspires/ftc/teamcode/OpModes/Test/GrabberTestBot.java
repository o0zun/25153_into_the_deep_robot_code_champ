package org.firstinspires.ftc.teamcode.OpModes.Test;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.arcrobotics.ftclib.command.CommandOpMode;
import com.arcrobotics.ftclib.gamepad.GamepadEx;
import com.arcrobotics.ftclib.gamepad.GamepadKeys.Button;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Subsystems.Grabber.GrabberSliderSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.Grabber.GrabberSubsystem;

@Disabled
@Config
@TeleOp
public class GrabberTestBot extends CommandOpMode {

    private GrabberSubsystem grabber;
    private GrabberSliderSubsystem grabberSlider;
    public static int sliderPosition = 0;
    public static double[] grabberPosition = {0, 0, 0};

    private GamepadEx gamepad;
    @Override
    public void initialize() {
        telemetry = new MultipleTelemetry(FtcDashboard.getInstance().getTelemetry(), telemetry);
        grabber = new GrabberSubsystem(hardwareMap, telemetry);
        grabberSlider = new GrabberSliderSubsystem(hardwareMap, telemetry);

        gamepad = new GamepadEx(gamepad1);

        configureBindings();
    }

    public void configureBindings() {
        gamepad.getGamepadButton(Button.A).whenPressed(grabber.runGrabber(grabberPosition));

        gamepad.getGamepadButton(Button.B).whenPressed(grabber.runGrabberRotator(grabberPosition[0]));

        gamepad.getGamepadButton(Button.Y).whenPressed(grabber.runHookRotator(grabberPosition[1]));

        gamepad.getGamepadButton(Button.X).whenPressed(grabber.runClawRotator(grabberPosition[2]));

        gamepad.getGamepadButton(Button.LEFT_BUMPER).whenPressed(grabber.runOpenClaw());

        gamepad.getGamepadButton(Button.RIGHT_BUMPER).whenPressed(grabber.runCloseClaw());

        gamepad.getGamepadButton(Button.DPAD_UP).whenPressed(grabberSlider.runSlider(sliderPosition));



    }

}