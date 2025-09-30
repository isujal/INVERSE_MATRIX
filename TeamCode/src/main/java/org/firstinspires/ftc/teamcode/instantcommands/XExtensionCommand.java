package org.firstinspires.ftc.teamcode.instantcommands;

import com.acmerobotics.roadrunner.InstantAction;
import com.acmerobotics.roadrunner.SequentialAction;
import com.acmerobotics.roadrunner.ftc.Actions;

import org.firstinspires.ftc.teamcode.subsystem.IntakeSubsystem;

public class XExtensionCommand {
    public XExtensionCommand(IntakeSubsystem intake,IntakeSubsystem.XExtensionState state) {
        Actions.runBlocking(new SequentialAction(
                new InstantAction( () -> intake.updateState(state))
        ));
    }
    public XExtensionCommand(IntakeSubsystem intake,IntakeSubsystem.XExtensionState state,double power) {
        Actions.runBlocking(new SequentialAction(
                new InstantAction( () -> intake.updateState(state,power))
        ));
    }

}
