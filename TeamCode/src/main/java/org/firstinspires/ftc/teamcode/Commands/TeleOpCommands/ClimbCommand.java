package org.firstinspires.ftc.teamcode.Commands.TeleOpCommands;

import com.arcrobotics.ftclib.command.InstantCommand;
import com.arcrobotics.ftclib.command.SequentialCommandGroup;

import org.firstinspires.ftc.teamcode.Constants;
import org.firstinspires.ftc.teamcode.Constants.GrabberConstants;
import org.firstinspires.ftc.teamcode.Subsystems.Grabber.GrabberSliderSubsystem;

public class ClimbCommand extends SequentialCommandGroup {
    /**
     * Climb command that is used for both opening the slider to climb position and setting the slider to hold position.
     * @param slider Slider subsystem
     * @param HoldOrClimb True: Set slider to HOLD position, False: Set slider to CLIMB position.
     */
    public ClimbCommand(GrabberSliderSubsystem slider, boolean HoldOrClimb) {
        if(HoldOrClimb) {
            addCommands(
                    slider.runSlider(GrabberConstants.SLIDER_HOLD)
            );
        }
        else {
            addCommands(
                    new InstantCommand(()-> GrabberConstants.MAX_OUTPUT = 0.5),
                    slider.runSlider(GrabberConstants.SLIDER_CLIMB)
            );
        }

        addRequirements(
                slider
        );
    }
}
