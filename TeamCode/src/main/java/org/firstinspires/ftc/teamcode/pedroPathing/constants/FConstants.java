package org.firstinspires.ftc.teamcode.pedroPathing.constants;

import com.pedropathing.localization.Localizers;
import com.pedropathing.follower.FollowerConstants;
import com.pedropathing.util.CustomFilteredPIDFCoefficients;
import com.pedropathing.util.CustomPIDFCoefficients;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

import org.firstinspires.ftc.teamcode.Constants.DrivetrainConstants;

public class FConstants {
    static {
        FollowerConstants.localizers = Localizers.PINPOINT;

        FollowerConstants.leftFrontMotorName = DrivetrainConstants.frontLeftMotorName;
        FollowerConstants.leftRearMotorName = DrivetrainConstants.backLeftMotorName;
        FollowerConstants.rightFrontMotorName = DrivetrainConstants.frontRightMotorName;
        FollowerConstants.rightRearMotorName = DrivetrainConstants.backRightMotorName;

        FollowerConstants.leftFrontMotorDirection = DrivetrainConstants.frontLeftMotorDirection;
        FollowerConstants.leftRearMotorDirection = DrivetrainConstants.backLeftMotorDirection;
        FollowerConstants.rightFrontMotorDirection = DrivetrainConstants.frontRightMotorDirection;
        FollowerConstants.rightRearMotorDirection = DrivetrainConstants.backRightMotorDirection;

        FollowerConstants.mass = 6;

        FollowerConstants.xMovement = 73.76692555962607;
        FollowerConstants.yMovement = 63.11296109937079;

        FollowerConstants.forwardZeroPowerAcceleration = -33.47451719256594;
        FollowerConstants.lateralZeroPowerAcceleration = -34.818450682365594;

        FollowerConstants.translationalPIDFCoefficients.setCoefficients(0.1,0,0.01,0);
        FollowerConstants.useSecondaryTranslationalPID = false;
        FollowerConstants.secondaryTranslationalPIDFCoefficients.setCoefficients(0.1,0,0.01,0); // Not being used, @see useSecondaryTranslationalPID

        FollowerConstants.headingPIDFCoefficients.setCoefficients(2,0,0.1,0);
        FollowerConstants.useSecondaryHeadingPID = false;
        FollowerConstants.secondaryHeadingPIDFCoefficients.setCoefficients(2,0,0.1,0); // Not being used, @see useSecondaryHeadingPID

        FollowerConstants.drivePIDFCoefficients.setCoefficients(0.01,0,0.0,0.6,0);
        FollowerConstants.useSecondaryDrivePID = false;
        FollowerConstants.secondaryDrivePIDFCoefficients.setCoefficients(0.1,0,0,0.6,0); // Not being used, @see useSecondaryDrivePID

        FollowerConstants.zeroPowerAccelerationMultiplier = 4;
        FollowerConstants.centripetalScaling = 0.0005;

        FollowerConstants.pathEndTimeoutConstraint = 500;
        FollowerConstants.pathEndTValueConstraint = 0.995;
        FollowerConstants.pathEndVelocityConstraint = 0.1;
        FollowerConstants.pathEndTranslationalConstraint = 0.1;
        FollowerConstants.pathEndHeadingConstraint = 0.007;
    }
}
