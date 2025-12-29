package org.firstinspires.ftc.teamcode.OpModes.Autonomous;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.arcrobotics.ftclib.command.CommandOpMode;
import com.arcrobotics.ftclib.command.WaitCommand;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.hardware.VoltageSensor;

import org.firstinspires.ftc.teamcode.Commands.DriveCommands.DriveToPoseCommand;
import org.firstinspires.ftc.teamcode.Commands.TeleOpCommands.PickPositionCommand;
import org.firstinspires.ftc.teamcode.Commands.TeleOpCommands.ScoringPositionCommand;
import org.firstinspires.ftc.teamcode.Constants;
import org.firstinspires.ftc.teamcode.Subsystems.Drive.Drivetrain;
import org.firstinspires.ftc.teamcode.Subsystems.Drive.Odometry;
import org.firstinspires.ftc.teamcode.Subsystems.Grabber.GrabberSliderSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.Grabber.GrabberSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.Intake.IntakeSliderSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.Intake.IntakeSubsystem;


@Disabled
@com.qualcomm.robotcore.eventloop.opmode.Autonomous
/**
 * This opmode is the 5 piece autonomous program.
 */
public class Autonomous extends CommandOpMode {

    private Drivetrain drive;
    private GrabberSliderSubsystem grabberSlider;
    private GrabberSubsystem grabber;

    private IntakeSliderSubsystem intakeSlider;
    private IntakeSubsystem intake;
    private VoltageSensor voltageSensor;
    private Odometry odometry;


    @Override
    public void waitForStart() {
        super.waitForStart();
        intake.setIntakePosition(Constants.IntakePositions.DEFAULT);
        grabber.closeClaw();
    }

    @Override
    public void initialize() {
        telemetry = new MultipleTelemetry(FtcDashboard.getInstance().getTelemetry(), telemetry);
        voltageSensor = hardwareMap.voltageSensor.iterator().next();
        odometry = new Odometry(hardwareMap, telemetry);
        grabberSlider = new GrabberSliderSubsystem(hardwareMap, telemetry);
        grabber = new GrabberSubsystem(hardwareMap, telemetry);
        intakeSlider = new IntakeSliderSubsystem(hardwareMap, telemetry);
        intake = new IntakeSubsystem(hardwareMap,telemetry);
        drive = new Drivetrain(hardwareMap, telemetry);

        schedule(
                (new ScoringPositionCommand(grabberSlider, grabber)) // Set the grabber system for scoring the first specimen
                        .andThen(new WaitCommand(700))
                        .andThen(new DriveToPoseCommand(drive, odometry,32,0,0, telemetry)) // Score first specimen
                        .andThen(grabber.runOpenClaw())
                        .andThen(new WaitCommand(100))

                        // Movement for sample dragging
                        .andThen(new DriveToPoseCommand(drive, odometry, 25,0,0,telemetry, 6,6,0.6,false  ))
                        .andThen(new DriveToPoseCommand(drive, odometry, 25,-35,0, telemetry)
                                .alongWith(new PickPositionCommand(grabberSlider,grabber)))
                        .andThen(new DriveToPoseCommand(drive, odometry,48,-35,0, telemetry))
                        .andThen(new DriveToPoseCommand(drive, odometry,48,-45,0, telemetry))
                        .andThen(new DriveToPoseCommand(drive, odometry,12.5,-45,0, telemetry))
                        .andThen(new DriveToPoseCommand(drive, odometry,48,-45,0, telemetry))
                        .andThen(new DriveToPoseCommand(drive, odometry,48,-55,0, telemetry))
                        .andThen(new DriveToPoseCommand(drive, odometry,12.5,-55,0, telemetry))
                        .andThen(new DriveToPoseCommand(drive, odometry,48,-55,0, telemetry))
                        .andThen(new DriveToPoseCommand(drive, odometry,50,-63,0, telemetry))
                        .andThen(new DriveToPoseCommand(drive, odometry,12.5,-63,0, telemetry))
                        .andThen(new DriveToPoseCommand(drive, odometry,10,-35,0, telemetry))
                        .andThen(new DriveToPoseCommand(drive, odometry,0.2,-35,0, telemetry))

                        // Go to human player and score second specimen
                        .andThen(new WaitCommand(50))
                        .andThen(new ScoringPositionCommand(grabberSlider, grabber))
                        .andThen(new DriveToPoseCommand(drive, odometry,20,0,0, telemetry,25,25,0.6, false))
                        .andThen(new DriveToPoseCommand(drive, odometry,32,3,0, telemetry))
                        .andThen(grabber.runOpenClaw())
                        .andThen(new WaitCommand(100))

                        // Go to human player and score third specimen
                        //.andThen(new DriveToPoseCommand(drive, odometry,12.5,-35,0, telemetry,30,30,0.6,false))
                        .andThen(new DriveToPoseCommand(drive, odometry,0.3,-35,0, telemetry)
                                .alongWith(new PickPositionCommand(grabberSlider, grabber)))
                        .andThen(new WaitCommand(50))
                        .andThen(new ScoringPositionCommand(grabberSlider, grabber))
                        .andThen(new DriveToPoseCommand(drive, odometry,20,0,0, telemetry,25,25,0.6, false))
                        .andThen(new DriveToPoseCommand(drive, odometry,32,6,0, telemetry))
                        .andThen(grabber.runOpenClaw())
                        .andThen(new WaitCommand(100))

                        // Go to human player and score fourth specimen
                        //.andThen(new DriveToPoseCommand(drive, odometry,12.5,-35,0, telemetry,30,30,0.6,false))
                        .andThen(new DriveToPoseCommand(drive, odometry,0.3,-35,0, telemetry)
                                .alongWith(new PickPositionCommand(grabberSlider, grabber)))
                        .andThen(new WaitCommand(50))
                        .andThen(new ScoringPositionCommand(grabberSlider, grabber))
                        .andThen(new DriveToPoseCommand(drive, odometry,20,0,0, telemetry, 25,25,0.6, false))
                        .andThen(new DriveToPoseCommand(drive, odometry,32,0,0, telemetry))
                        .andThen(grabber.runOpenClaw())
                        .andThen(new WaitCommand(100))

                        // Go to human player and score fifth specimen
                        //.andThen(new DriveToPoseCommand(drive, odometry,12.5,-35,0, telemetry,30,30,0.6,false))
                        .andThen(new DriveToPoseCommand(drive, odometry,0.3,-35,0, telemetry)
                                .alongWith(new PickPositionCommand(grabberSlider, grabber)))
                        .andThen(new WaitCommand(50))
                        .andThen(new ScoringPositionCommand(grabberSlider, grabber))
                        .andThen(new DriveToPoseCommand(drive, odometry,20,0,0, telemetry, 25, 25, 0.6, false))
                        .andThen(new DriveToPoseCommand(drive, odometry,32,0,0, telemetry))
                        .andThen(grabber.runOpenClaw())
                        .andThen(new WaitCommand(100))

                        // Go to park
                        .andThen(new DriveToPoseCommand(drive, odometry, 7, -37, 0, telemetry)
                                .alongWith(new PickPositionCommand(grabberSlider, grabber)))
        );

    }
}
