package org.firstinspires.ftc.teamcode.Commands.TeleOpCommands;

import com.arcrobotics.ftclib.command.RunCommand;
import com.arcrobotics.ftclib.command.SequentialCommandGroup;

import org.firstinspires.ftc.teamcode.Commands.DriveCommands.DefaultDriveCommand;
import org.firstinspires.ftc.teamcode.Subsystems.Drive.Drivetrain;
import org.firstinspires.ftc.teamcode.Subsystems.Grabber.GrabberSubsystem;

public class AutoScoreCommand extends SequentialCommandGroup {

    public AutoScoreCommand(Drivetrain drive, GrabberSubsystem grabber) {

        addCommands(
                new RunCommand(()->drive.drive(0,1,0))
            );

        addRequirements(
                drive,
                grabber
        );
    }

}
