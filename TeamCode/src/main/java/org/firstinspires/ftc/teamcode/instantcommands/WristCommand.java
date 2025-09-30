package org.firstinspires.ftc.teamcode.instantcommands;

import com.acmerobotics.roadrunner.InstantAction;
import com.acmerobotics.roadrunner.SequentialAction;
import com.acmerobotics.roadrunner.ftc.Actions;

import org.firstinspires.ftc.teamcode.subsystem.IntakeSubsystem;

public class WristCommand {
    public WristCommand(IntakeSubsystem intake, IntakeSubsystem.WristState state) {
        Actions.runBlocking(new SequentialAction(
                new InstantAction( () -> intake.updateState(state))
        ));
    }
}
