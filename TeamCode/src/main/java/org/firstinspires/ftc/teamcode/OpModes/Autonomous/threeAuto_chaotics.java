package org.firstinspires.ftc.teamcode.OpModes.Autonomous;

import com.arcrobotics.ftclib.command.CommandOpMode;
import com.arcrobotics.ftclib.command.WaitCommand;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.Commands.DriveCommands.DriveToPoseCommand;
import org.firstinspires.ftc.teamcode.Commands.TeleOpCommands.PickPositionCommand;
import org.firstinspires.ftc.teamcode.Commands.TeleOpCommands.ScoringPositionCommand;
import org.firstinspires.ftc.teamcode.Commands.TeleOpCommands.ScoringPositionCommand_chaotics;
import org.firstinspires.ftc.teamcode.Constants;
import org.firstinspires.ftc.teamcode.Subsystems.Drive.Drivetrain;
import org.firstinspires.ftc.teamcode.Subsystems.Drive.Odometry;
import org.firstinspires.ftc.teamcode.Subsystems.Grabber.GrabberSliderSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.Grabber.GrabberSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.Intake.IntakeSubsystem;

// only thing different for this is the first scoring position command has a lower slider position.
@Autonomous(name = "threeAuto ilk sample altta")
public class threeAuto_chaotics extends CommandOpMode {
    private Drivetrain drive;
    private GrabberSliderSubsystem grabberSlider;
    private GrabberSubsystem grabber;
    private IntakeSubsystem intakeSubsystem;
    private Odometry odometry;

    @Override
    public void waitForStart() {
        super.waitForStart();
        intakeSubsystem.setIntakePosition(Constants.IntakePositions.DEFAULT);
        grabber.closeClaw();
        Constants.DrivetrainConstants.Max_Auto_Speed_X = 0.75;
        Constants.DrivetrainConstants.Max_Auto_Speed_Y = 0.75;
        Constants.DrivetrainConstants.Max_Auto_Speed_Yaw = 0.75;
    }

    @Override
    public void initialize() {
        drive = new Drivetrain(hardwareMap, telemetry);
        grabberSlider = new GrabberSliderSubsystem(hardwareMap, telemetry);
        grabber = new GrabberSubsystem(hardwareMap, telemetry);
        intakeSubsystem = new IntakeSubsystem(hardwareMap, telemetry);
        odometry = new Odometry(hardwareMap, telemetry);

        schedule(
                (new ScoringPositionCommand_chaotics(grabberSlider, grabber, 1400)) // normalde 1425
                        .andThen(new WaitCommand(1300))
                        .andThen(new DriveToPoseCommand(drive, odometry,33,0,0, telemetry).withTimeout(4000))
                        .andThen(grabber.runOpenClaw()) // First piece release grabber
                        .andThen(new WaitCommand(100))
                        .andThen(new DriveToPoseCommand(drive, odometry, 25,0,0,telemetry, 6,6,0.6,false  )) // Go back
                        .andThen(new DriveToPoseCommand(drive, odometry, 25,-35,0, telemetry) // Drive sideways to samples
                                .alongWith(new PickPositionCommand(grabberSlider,grabber)))
                        .andThen(new DriveToPoseCommand(drive, odometry,48,-35,0, telemetry)) // second sample left corner
                        .andThen(new DriveToPoseCommand(drive, odometry,48,-45,0, telemetry)) // second sample top
                        .andThen(new DriveToPoseCommand(drive, odometry,12.5,-45,0, telemetry))  // second sample drag to human
                        .andThen(new DriveToPoseCommand(drive, odometry,15,-30,0, telemetry)) // leave the zone for human to pick the sample
                        .andThen(new DriveToPoseCommand(drive, odometry,0.2,-40,0, telemetry).withTimeout(4000)) // Go to human for sample
                        .andThen(new WaitCommand(1300))
                        // second score
                        .andThen(new ScoringPositionCommand(grabberSlider, grabber))
                        .andThen(new DriveToPoseCommand(drive, odometry,20,0,0, telemetry,10,10,0.6, false))
                        .andThen(new DriveToPoseCommand(drive, odometry,33,3,0, telemetry).withTimeout(4000))
                        .andThen(grabber.runOpenClaw())
                        .andThen(new WaitCommand(100))
                        // third score
                        .andThen(new DriveToPoseCommand(drive, odometry,0.3,-40,0, telemetry)
                                .alongWith(new PickPositionCommand(grabberSlider, grabber)))
                        .andThen(new WaitCommand(1300))
                        .andThen(new ScoringPositionCommand(grabberSlider, grabber))
                        .andThen(new DriveToPoseCommand(drive, odometry,20,0,0, telemetry,10,10,0.6, false))
                        .andThen(new DriveToPoseCommand(drive, odometry,33.5,6,0, telemetry).withTimeout(4000))
                        .andThen(grabber.runOpenClaw())
                        .andThen(new WaitCommand(100))
                        .andThen(new DriveToPoseCommand(drive, odometry,16,-16,0, telemetry, 10,10,0.6, false)
                                .alongWith(new PickPositionCommand(grabberSlider, grabber)))
                        .andThen(new DriveToPoseCommand(drive, odometry,0.3,-40,0, telemetry))
                        .andThen(new WaitCommand(100))
        );
    }
}
