package org.firstinspires.ftc.teamcode.instantcommands;

import com.acmerobotics.roadrunner.InstantAction;
import com.acmerobotics.roadrunner.SequentialAction;
import com.acmerobotics.roadrunner.ftc.Actions;

import org.firstinspires.ftc.teamcode.subsystem.SpecimenSubsystem;

public class SpecimenWristCommand {
    public SpecimenWristCommand(SpecimenSubsystem specimen, SpecimenSubsystem.SpecimenWristState state) {
        // Use Actions.runBlocking to execute the command
        Actions.runBlocking(new SequentialAction(
                new InstantAction( () -> specimen.updateState(state))
        ));
    }
}
