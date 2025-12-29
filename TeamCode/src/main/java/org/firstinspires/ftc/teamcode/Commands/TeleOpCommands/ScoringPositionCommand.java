package org.firstinspires.ftc.teamcode.Commands.TeleOpCommands;

import com.acmerobotics.dashboard.config.Config;
import com.arcrobotics.ftclib.command.InstantCommand;
import com.arcrobotics.ftclib.command.SequentialCommandGroup;
import com.arcrobotics.ftclib.command.WaitCommand;

import org.firstinspires.ftc.teamcode.Constants.GrabberConstants;
import org.firstinspires.ftc.teamcode.Subsystems.Grabber.GrabberSliderSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.Grabber.GrabberSubsystem;

@Config
public class ScoringPositionCommand extends SequentialCommandGroup {

    public static int WAIT_MS1 = 300;
    public static int WAIT_MS2 = 100;

    /**
     * Command that sets the whole grabber system to the high bar scoring position
     * @param slider Grabber Slider Subsystem
     * @param grabber Grabber Subsystem
     */
    public ScoringPositionCommand(GrabberSliderSubsystem slider, GrabberSubsystem grabber) {

        addCommands(
                grabber.runCloseClaw(),
                new WaitCommand(WAIT_MS1),
                slider.runSlider(GrabberConstants.SLIDER_HIGH_BAR),
                new WaitCommand(WAIT_MS2),
                grabber.runGrabberWithStates(GrabberSubsystem.Positions.HIGH_BAR),
                new InstantCommand(()-> grabber.setAutoScoreEnabled(true))
        );

        addRequirements(
                slider,
                grabber
        );
    }

}
