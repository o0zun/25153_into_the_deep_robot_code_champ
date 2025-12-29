package org.firstinspires.ftc.teamcode.Commands.TeleOpCommands;

import androidx.core.math.MathUtils;

import com.arcrobotics.ftclib.command.CommandBase;

import org.firstinspires.ftc.teamcode.Subsystems.Intake.IntakeSliderSubsystem;

import java.util.function.DoubleSupplier;

public class SliderJoystickCommand extends CommandBase {

    private final IntakeSliderSubsystem intake;
    private final DoubleSupplier distanceSupp;

    /**
     * Command that runs the intake slider with joystick input
     * @param intake Intake Slider Subsystem
     * @param distanceSupp Power to be given to the motor that is clamped afterwards.
     */
    public SliderJoystickCommand(IntakeSliderSubsystem intake, DoubleSupplier distanceSupp){
        this.intake = intake;
        this.distanceSupp = distanceSupp;

        addRequirements(intake);
    }

    @Override
    public void execute() {
        double power = MathUtils.clamp(distanceSupp.getAsDouble(), -0.6,0.6);
        intake.setMotorPowers(power);
    }

}