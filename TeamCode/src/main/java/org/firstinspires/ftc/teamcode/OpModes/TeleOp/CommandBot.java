package org.firstinspires.ftc.teamcode.OpModes.TeleOp;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.arcrobotics.ftclib.command.CommandOpMode;
import com.arcrobotics.ftclib.command.InstantCommand;
import com.arcrobotics.ftclib.command.WaitCommand;
import com.arcrobotics.ftclib.gamepad.GamepadEx;
import com.arcrobotics.ftclib.gamepad.GamepadKeys;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.VoltageSensor;

import org.firstinspires.ftc.teamcode.Commands.DriveCommands.DefaultDriveCommand;
import org.firstinspires.ftc.teamcode.Commands.TeleOpCommands.IntakeSliderCommand;
import org.firstinspires.ftc.teamcode.Commands.TeleOpCommands.ClimbCommand;
import org.firstinspires.ftc.teamcode.Commands.TeleOpCommands.PickPositionCommand;
import org.firstinspires.ftc.teamcode.Commands.TeleOpCommands.ScoringPositionCommand;
import org.firstinspires.ftc.teamcode.Commands.TeleOpCommands.SliderJoystickCommand;
import org.firstinspires.ftc.teamcode.Constants;
import org.firstinspires.ftc.teamcode.Constants.IntakePositions;
import org.firstinspires.ftc.teamcode.Subsystems.Drive.Drivetrain;
import org.firstinspires.ftc.teamcode.Subsystems.Grabber.GrabberSliderSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.Grabber.GrabberSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.Drive.Odometry;
import org.firstinspires.ftc.teamcode.Subsystems.Intake.IntakeSliderSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.Intake.IntakeSubsystem;


@Config
@TeleOp(name = "Teleop")
/**
 * This is the teleop opmode that was used in the match. It includes all the driver and operator controls.
 */
public class CommandBot extends CommandOpMode {

    private Drivetrain drive;
    private GrabberSliderSubsystem grabberSlider;
    private GrabberSubsystem grabber;

    private IntakeSliderSubsystem intakeSlider;
    private IntakeSubsystem intake;
    private VoltageSensor voltageSensor;
    private Odometry odometry;

    private GamepadEx gamepad;
    private GamepadEx gamepadCo;

    @Override
    public void initialize() {

        // initializing and setting things up
        Constants.DrivetrainConstants.Max_Auto_Speed_X = 0.7;
        Constants.DrivetrainConstants.Max_Auto_Speed_Y = 0.7;
        Constants.DrivetrainConstants.Max_Auto_Speed_Yaw = 0.45;
        telemetry = new MultipleTelemetry(FtcDashboard.getInstance().getTelemetry(), telemetry);
        voltageSensor = hardwareMap.voltageSensor.iterator().next();
        odometry = new Odometry(hardwareMap, telemetry);
        grabberSlider = new GrabberSliderSubsystem(hardwareMap, telemetry);
        grabber = new GrabberSubsystem(hardwareMap, telemetry);
        intakeSlider = new IntakeSliderSubsystem(hardwareMap, telemetry);
        intake = new IntakeSubsystem(hardwareMap,telemetry);
        drive = new Drivetrain(hardwareMap, telemetry);

        gamepad = new GamepadEx(gamepad1);
        gamepadCo = new GamepadEx(gamepad2);
        configureBindings();
    }

    // Configures the driver controls
    public void configureBindings() {

        /*** ------------------------------------First Driver Settings--------------------------------------------- ***/
        drive.setDefaultCommand(
                new DefaultDriveCommand(
                        drive,
                        gamepad::getLeftX,
                        gamepad::getLeftY,
                        gamepad::getRightX
        ));

        // Resets robot heading
        gamepad.getGamepadButton(GamepadKeys.Button.LEFT_BUMPER).whenPressed(drive::resetHeading);

        // Specimen pick position
        gamepad
                .getGamepadButton(GamepadKeys.Button.B)
                .whenPressed(new PickPositionCommand(grabberSlider, grabber));

        // Specimen scoring position
        gamepad
                .getGamepadButton(GamepadKeys.Button.A)
                .whenPressed(new ScoringPositionCommand(grabberSlider, grabber));

        // Opening grabber claw
        gamepad
                .getGamepadButton(GamepadKeys.Button.RIGHT_BUMPER)
                .whenPressed(grabber.runOpenClaw());

        // Climb command
        gamepad
                .getGamepadButton(GamepadKeys.Button.Y)
                .whenPressed(new ClimbCommand(grabberSlider, true))
                .whenReleased(new ClimbCommand(grabberSlider, false));

        // Turbo mode for drivetrain
        gamepad.getGamepadButton(GamepadKeys.Button.LEFT_STICK_BUTTON)
                .whenPressed(new InstantCommand(()->{
                    Constants.DrivetrainConstants.Max_Auto_Speed_X = 0.9;
                    Constants.DrivetrainConstants.Max_Auto_Speed_Y = 0.9;
                    Constants.DrivetrainConstants.Max_Auto_Speed_Yaw = 0.55;
                }))
                .whenReleased(new InstantCommand(()->{
                    Constants.DrivetrainConstants.Max_Auto_Speed_X = 0.7;
                    Constants.DrivetrainConstants.Max_Auto_Speed_Y = 0.7;
                    Constants.DrivetrainConstants.Max_Auto_Speed_Yaw = 0.45;
                }));

        // Manual grabber slider control
        gamepad.getGamepadButton(GamepadKeys.Button.DPAD_UP).whenPressed(
                ()->grabberSlider.setMotorPowers(-0.3)
        ).whenReleased(
                ()->grabberSlider.setMotorPowers(0)
        );

//        gamepad.getGamepadButton(GamepadKeys.Button.DPAD_RIGHT).whenPressed(
//                new DriveToPoseCommand(drive, odometry,40,0,0, telemetry, 20,0.4,1)
//        );
//
//        gamepad.getGamepadButton(GamepadKeys.Button.DPAD_LEFT).whenPressed(
//                new DriveToPoseCommand(drive, odometry,0,0,0, telemetry,0.2,0.2,0.2)
        //);

        /*** ------------------------------------Drive Pid Tuning-------------------------------------------------- ***/

        /**
          gamepad.getGamepadButton(GamepadKeys.Button.DPAD_RIGHT).whenPressed(
                  new DriveToPoseCommand(drive, odometry,10,0,0, telemetry)
          );

          gamepad.getGamepadButton(GamepadKeys.Button.DPAD_LEFT).whenPressed(
                  new DriveToPoseCommand(drive, odometry,40,0,0, telemetry)
          );

          gamepad.getGamepadButton(GamepadKeys.Button.RIGHT_BUMPER).whenPressed(
                  new DriveToPoseCommand(drive, odometry,0,0,0, telemetry)
        **/


        /*** ------------------------------------Second Driver Settings--------------------------------------------- ***/

        // PICK
        gamepadCo.getGamepadButton(GamepadKeys.Button.A).whenPressed(
                intake.runIntake(IntakePositions.PICK)
        );
        // PICK AND CLOSE
        gamepadCo.getGamepadButton(GamepadKeys.Button.B).whenPressed(
                intake.runCloseClaw()
        ).whenReleased(
                intake.runIntake(IntakePositions.DEFAULT)
                        .andThen(intake.runCloseClaw())
                        .andThen(new IntakeSliderCommand(intakeSlider,0))
                        .andThen(intake.runIntake(IntakePositions.DEFAULT))
        );
        // DEFAULT
        gamepadCo.getGamepadButton(GamepadKeys.Button.X).whenPressed(
                intake.runIntake(IntakePositions.DEFAULT)
        );
        // DROP
        gamepadCo.getGamepadButton(GamepadKeys.Button.Y).whenPressed(
                new IntakeSliderCommand(intakeSlider, 400)
                        .andThen(intake.runIntake(IntakePositions.DROP))
                        .andThen(new WaitCommand(100))
                        .andThen(intake.runOpenClaw())
        ).whenReleased(
                intake.runIntake(IntakePositions.DEFAULT)
                        .andThen(new WaitCommand(200))
                        .andThen(new IntakeSliderCommand(intakeSlider,0))
        );;

        // Claw Intake
        gamepadCo.getGamepadButton(GamepadKeys.Button.RIGHT_BUMPER).whenPressed(
                intake.runCloseClaw()
        );
        // Claw Shoot
        gamepadCo.getGamepadButton(GamepadKeys.Button.LEFT_BUMPER).whenPressed(
                intake.runOpenClaw()
        );
        // Claw Transfer
        gamepadCo.getGamepadButton(GamepadKeys.Button.DPAD_UP).whenPressed(
                new IntakeSliderCommand(intakeSlider,60)
                        .alongWith(intake.runIntake(IntakePositions.TRANSFER))
                        .alongWith(grabber.runGrabber(Constants.GrabberPositions.TRANSFER))
                        .andThen(new WaitCommand(300))
                        .andThen(grabber.runOpenClaw())
                        .andThen(new WaitCommand(1200))
                        .andThen(grabber.runCloseClaw()
                                .alongWith(intake.runOpenClaw()))
                        .andThen(new WaitCommand(500))
                        .andThen(new IntakeSliderCommand(intakeSlider,0)
                                .alongWith(intake.runIntake(IntakePositions.DEFAULT))
                                .alongWith(grabber.runGrabber(Constants.GrabberPositions.BASKET))
                                .alongWith(grabberSlider.runSlider(Constants.GrabberConstants.SLIDER_BASKET)))
        );




        intakeSlider.setDefaultCommand(new SliderJoystickCommand(intakeSlider, ()->gamepadCo.getLeftY()));



    }



}