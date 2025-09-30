package org.firstinspires.ftc.teamcode.instantcommands;

import com.acmerobotics.roadrunner.InstantAction;
import com.acmerobotics.roadrunner.SequentialAction;
import com.acmerobotics.roadrunner.ftc.Actions;

import org.firstinspires.ftc.teamcode.subsystem.SpecimenSubsystem;

public class BucketFlapCommand {
    public BucketFlapCommand(SpecimenSubsystem specimen, SpecimenSubsystem.BuckFlapState state) {
        Actions.runBlocking(new SequentialAction(
                        new InstantAction(() -> specimen.updateState(state))
                ));
    }
}
