package org.firstinspires.ftc.teamcode.Commands.TeleOpCommands;

import androidx.core.math.MathUtils;

import com.arcrobotics.ftclib.command.CommandBase;

import org.firstinspires.ftc.teamcode.Subsystems.Intake.IntakeSliderSubsystem;

public class IntakeSliderCommand extends CommandBase {

    private IntakeSliderSubsystem intakeSubsystem;
    private int m_setpoint;
    private boolean isFinished = false;

    /**
     * Command that controls the intake slider with PID. Has max and min slider position values and
     * tolerance for finishing the command
     * @param intakeSubsystem Intake subsystem
     * @param setpoint Setpoint for slider
     *
     */

    public IntakeSliderCommand(IntakeSliderSubsystem intakeSubsystem, int setpoint){
        m_setpoint = MathUtils.clamp(setpoint, 0,2000); // Max and min position values for the slider
        this.intakeSubsystem = intakeSubsystem;

        addRequirements(intakeSubsystem);

    }

    @Override
    public void execute() {

        intakeSubsystem.runSlider(m_setpoint);

        double error = Math.abs(m_setpoint-intakeSubsystem.getCurrentPosition());
        isFinished = error < 50; // Tolerance (in ticks) for the command to finish
    }

    @Override
    public void end(boolean interrupted) {
        intakeSubsystem.setMotorPowers(0);
    }

    @Override
    public boolean isFinished() {
        return isFinished;
    }
}