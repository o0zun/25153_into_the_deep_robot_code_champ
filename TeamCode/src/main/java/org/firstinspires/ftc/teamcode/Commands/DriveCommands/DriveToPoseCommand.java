package org.firstinspires.ftc.teamcode.Commands.DriveCommands;

import androidx.core.math.MathUtils;

import com.acmerobotics.dashboard.config.Config;
import com.arcrobotics.ftclib.command.CommandBase;
import com.arcrobotics.ftclib.controller.PIDController;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.Subsystems.Drive.Odometry;
import org.firstinspires.ftc.teamcode.Subsystems.Drive.Drivetrain;
/*
 * This command is used for moving the robot to a pose.
 */

@Config
public class DriveToPoseCommand extends CommandBase {
    private final Odometry odometry;

    public static double DEFAULT_X_TOL = 2, DEFAULT_Y_TOL = 2, DEFAULT_RX_TOL = 0.1;

    private final Drivetrain drivetrain;
    private boolean isFinished = false;
    private double x_tolerance, y_tolerance, rx_tolerance;
    private boolean stopAtEnd;

    public static double  pX = 0.065, dX = 0.009;
    public static double  pY = 0.12, dY = 0.015;
    public static double  pH = 0.3;


    private PIDController xController = new PIDController(pX,0, dX);
    private PIDController yController = new PIDController(pY, 0, dY);

    private double xSupplier;
    private double ySupplier;
    private double rxSupplier;

    private Telemetry telemetry;


    public DriveToPoseCommand(
            Drivetrain drivetrain,
            Odometry odometry,
            double xSupplier,
            double ySupplier,
            double rxSupplier,
            Telemetry telemetry
    ){
        this(drivetrain,odometry,xSupplier,ySupplier,rxSupplier,telemetry,
                DriveToPoseCommand.DEFAULT_X_TOL,
                DriveToPoseCommand.DEFAULT_Y_TOL,
                DriveToPoseCommand.DEFAULT_RX_TOL, true);
    }

    /**
     * This command is used to move the robot to a pose relative to the robot.
     * @param drivetrain Drivetrain subsystem
     * @param odometry Odometry subsystem
     * @param telemetry Telemetry object
     * @param xSupplier x value for the point to drive to
     * @param ySupplier y value for the point to drive to
     * @param rxSupplier heading value for the point to drive to
     * @param xTol_ Tolerance for x position (inches)
     * @param yTol_ Tolerance for y position (inches)
     * @param rxTol_ Tolerance for rotation (radians)
     * @param stopAtEnd_ Whether to set all motor powers to 0 at the end of the command
     */
    public DriveToPoseCommand(
            Drivetrain drivetrain,
            Odometry odometry,
            double xSupplier,
            double ySupplier,
            double rxSupplier,
            Telemetry telemetry,
            double xTol_, double yTol_, double rxTol_, boolean stopAtEnd_
    ){

        this.drivetrain = drivetrain;
        this.odometry = odometry;
        this.xSupplier = xSupplier;
        this.ySupplier = ySupplier;
        this.rxSupplier = rxSupplier;
        this.x_tolerance = xTol_;
        this.y_tolerance = yTol_;
        this.rx_tolerance = rxTol_;
        this.telemetry = telemetry;
        this.stopAtEnd = stopAtEnd_;

        xController.setPID(pX, 0, dX);
        yController.setPID(pY, 0, dY);

        addRequirements(drivetrain);
    }


    @Override
    public void execute() {

        driveToPoseRobotCentricOdometry(xSupplier, ySupplier, rxSupplier);
        xController.setPID(pX, 0, dX);
        yController.setPID(pY, 0, dY);


    }
    /**
     * Robot centric drive command for odometry.
     */
    public void driveToPoseRobotCentricOdometry(double x, double y, double rx){
        double error_x = xController.calculate(odometry.getPose().getX(),x);
        double error_y = yController.calculate(odometry.getPose().getY(), y);
        double error_rx =  odometry.getPose().getHeading()-rx;

        error_x = MathUtils.clamp(error_x, -0.9,0.9);
        error_y = MathUtils.clamp(error_y, -1,1);

        double delta_rx = error_rx;
        if(delta_rx > Math.PI) {
            delta_rx -= 2*Math.PI;
        } else if (delta_rx < -Math.PI) {
            delta_rx += 2*Math.PI;
        }

        telemetry.addData("errorx", error_x);
        telemetry.addData("errory", error_y);
        telemetry.addData("errorrx", error_rx);
        telemetry.addData("deltarx", delta_rx);
        telemetry.addData("xtol",x_tolerance);
        telemetry.addData("ytol", y_tolerance);
        telemetry.addData("rxtol", rx_tolerance);
        telemetry.update();

     if (Math.abs(xSupplier-odometry.getPose().getX()) < (x_tolerance) &&
             Math.abs(ySupplier - odometry.getPose().getY())< (y_tolerance) &&
             Math.abs(delta_rx) < rx_tolerance){
            isFinished = true;
     } else {
        drivetrain.driveRobotCentric(-error_y, error_x, -delta_rx * pH);
      }


    }

    @Override
    public void end(boolean interrupted) {
        if (stopAtEnd) {
            drivetrain.setMotorPowers(0, 0, 0, 0);
        }
    }

    @Override
    public boolean isFinished() {
        return isFinished;
    }


}