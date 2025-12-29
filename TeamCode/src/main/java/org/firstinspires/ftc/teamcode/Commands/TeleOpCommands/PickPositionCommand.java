package org.firstinspires.ftc.teamcode.Commands.TeleOpCommands;

import com.acmerobotics.dashboard.config.Config;
import com.arcrobotics.ftclib.command.SequentialCommandGroup;
import com.arcrobotics.ftclib.command.WaitCommand;

import org.firstinspires.ftc.teamcode.Subsystems.Grabber.GrabberSliderSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.Grabber.GrabberSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.Grabber.GrabberSubsystem.Positions;
import org.firstinspires.ftc.teamcode.Constants.GrabberConstants;

@Config
public class PickPositionCommand extends SequentialCommandGroup {

    public static int WAIT_MS = 1000;

    /**
     * Command that sets the whole grabber system to PICK position
     * @param slider Grabber Slider Subsystem
     * @param grabber Grabber Subsystem
     */
    public PickPositionCommand(GrabberSliderSubsystem slider, GrabberSubsystem grabber) {
        addCommands(
                grabber.runOpenClaw(),
                new WaitCommand(300),
                grabber.runGrabberWithStates(Positions.PICK),
                new WaitCommand(100),
                grabber.runCloseClaw()
                        .alongWith(slider.runSlider(GrabberConstants.SLIDER_PICK)),
                new WaitCommand(WAIT_MS),
                grabber.runOpenClaw()
        );

        addRequirements(
                grabber,
                slider
        );
    }

}
