package org.firstinspires.ftc.teamcode.OpModes.Test;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.arcrobotics.ftclib.command.CommandOpMode;
import com.arcrobotics.ftclib.gamepad.GamepadEx;
import com.arcrobotics.ftclib.gamepad.GamepadKeys;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Gamepad;

import org.firstinspires.ftc.teamcode.Subsystems.Grabber.GrabberSliderSubsystem;

@Config
@Disabled
@TeleOp(name = "Slider Test")
public class SliderTest extends CommandOpMode {

    private GrabberSliderSubsystem slider;
    private GamepadEx gamepad;
    public static double down = 200, left = 400, right = 600, up = 800;
    @Override
    public void initialize() {
        gamepad = new GamepadEx(gamepad1);
        telemetry = new MultipleTelemetry(FtcDashboard.getInstance().getTelemetry(), telemetry);
        slider = new GrabberSliderSubsystem(hardwareMap, telemetry);

        configureBindings();

    }
    private void configureBindings(){
        gamepad.getGamepadButton
                (GamepadKeys.Button.DPAD_DOWN)
                .whenPressed(slider.runSlider(down));
        gamepad.getGamepadButton
                (GamepadKeys.Button.DPAD_LEFT)
                .whenPressed(slider.runSlider(left));
        gamepad.getGamepadButton
                (GamepadKeys.Button.DPAD_UP)
                .whenPressed(slider.runSlider(up));
        gamepad.getGamepadButton
                (GamepadKeys.Button.DPAD_RIGHT)
                .whenPressed(slider.runSlider(right));
    }
}
