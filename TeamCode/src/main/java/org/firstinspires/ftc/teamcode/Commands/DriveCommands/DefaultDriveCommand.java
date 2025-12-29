package org.firstinspires.ftc.teamcode.Commands.DriveCommands;

import com.arcrobotics.ftclib.command.CommandBase;

import org.firstinspires.ftc.teamcode.Subsystems.Drive.Drivetrain;

import java.util.function.DoubleSupplier;

public class DefaultDriveCommand extends CommandBase {
    private final Drivetrain drivetrain;

    private final DoubleSupplier xSupplier;
    private final DoubleSupplier ySupplier;
    private final DoubleSupplier angularSupplier;
    /**
     * This command is used for the teleop drive of the robot.
     * @param drivetrain Drivetrain subsystem.
     * @param xSupplier Sideways control variable
     * @param ySupplier Forward control variable
     * @param angularSupplier Rotation control variable
     */
    public DefaultDriveCommand(
            Drivetrain drivetrain,
            DoubleSupplier xSupplier,
            DoubleSupplier ySupplier,
            DoubleSupplier angularSupplier
    ){
        this.drivetrain = drivetrain;

        this.xSupplier = xSupplier;
        this.ySupplier = ySupplier;
        this.angularSupplier = angularSupplier;

        addRequirements(drivetrain); // Uses drivetrain subsystem.
    }

    // Method that will be executed in every command scheduler cycle.
    @Override
    public void execute() {
        drivetrain.drive(
                xSupplier.getAsDouble(),
                ySupplier.getAsDouble(),
                angularSupplier.getAsDouble() * -1
                // Value is multiplied with -1 here because the robot was rotating in the opposite direction
                // when it was reassembled after the champs for some reason.

        );
    }


}