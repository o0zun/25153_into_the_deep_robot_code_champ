package org.firstinspires.ftc.teamcode.Subsystems.Drive;

import com.arcrobotics.ftclib.command.Command;
import com.arcrobotics.ftclib.command.RunCommand;
import com.arcrobotics.ftclib.command.SubsystemBase;
import com.arcrobotics.ftclib.geometry.Pose2d;
import com.pedropathing.follower.Follower;
import com.pedropathing.localization.Pose;
import com.pedropathing.localization.PoseUpdater;
import com.pedropathing.pathgen.BezierCurve;
import com.pedropathing.pathgen.PathBuilder;
import com.pedropathing.pathgen.PathChain;
import com.pedropathing.pathgen.Point;
import com.pedropathing.util.Drawing;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.pedroPathing.constants.FConstants;
import org.firstinspires.ftc.teamcode.pedroPathing.constants.LConstants;

/**
 * This subsystem is responsible for monitoring robot's position and orientation.
 *
 */
public class Odometry extends SubsystemBase {
    private PoseUpdater poseUpdater;
    private Follower follower;
    private Telemetry telemetry;

    public static PathBuilder builder = new PathBuilder();

    public Odometry(HardwareMap hardwareMap, Telemetry telemetry) {
        follower = new Follower(hardwareMap, FConstants.class, LConstants.class);
        poseUpdater = new PoseUpdater(hardwareMap, FConstants.class, LConstants.class);
        poseUpdater.resetHeadingToIMU();

        poseUpdater.setStartingPose(new Pose(1.4,0,0)); // Starting position offset

        this.telemetry = telemetry;

        Drawing.drawRobot(poseUpdater.getPose(), "#4CAF50");
        Drawing.sendPacket();
    }

    @Override
    public void periodic() {
        poseUpdater.update();
        follower.update();

        telemetry.addData("x", poseUpdater.getPose().getX());
        telemetry.addData("y", poseUpdater.getPose().getY());
        telemetry.addData("heading", poseUpdater.getPose().getHeading());
        telemetry.addData("total heading", poseUpdater.getTotalHeading());
        telemetry.update();

        Drawing.drawRobot(poseUpdater.getPose().getAsFTCStandardCoordinates(), "#4CAF50");
        Drawing.sendPacket();
    }

    public Command run() {
        PathChain line1 = builder
                .addPath(
                        new BezierCurve(
                                new Point(8.523, 72.224, Point.CARTESIAN),
                                new Point(40, 72.000, Point.CARTESIAN)
                        )
                )
                .setLinearHeadingInterpolation(Math.toRadians(0), Math.toRadians(0))
                .build();

        return new RunCommand(()-> follower.followPath(line1, false));
    }

    public Pose getPose() {
        return poseUpdater.getPose();
    }
    public void setPose(Pose pose){
        poseUpdater.setPose(pose);
    }
}
