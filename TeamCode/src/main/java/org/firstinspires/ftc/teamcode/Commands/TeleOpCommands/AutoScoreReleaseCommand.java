package org.firstinspires.ftc.teamcode.Commands.TeleOpCommands;

import com.arcrobotics.ftclib.command.InstantCommand;
import com.arcrobotics.ftclib.command.RunCommand;
import com.arcrobotics.ftclib.command.SequentialCommandGroup;

import org.firstinspires.ftc.teamcode.Commands.DriveCommands.DefaultDriveCommand;
import org.firstinspires.ftc.teamcode.Subsystems.Drive.Drivetrain;
import org.firstinspires.ftc.teamcode.Subsystems.Grabber.GrabberSubsystem;

public class AutoScoreReleaseCommand extends SequentialCommandGroup {

    public AutoScoreReleaseCommand(GrabberSubsystem grabber, Drivetrain drive) {

         addCommands(
                    grabber.runOpenClaw()
            );



            addRequirements(
                    grabber
            );


    }}
