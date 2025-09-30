package org.firstinspires.ftc.teamcode.instantcommands;

import com.acmerobotics.roadrunner.InstantAction;
import com.acmerobotics.roadrunner.SequentialAction;
import com.acmerobotics.roadrunner.ftc.Actions;

import org.firstinspires.ftc.teamcode.subsystem.ElevatorSubsystem;

public class HangerCommand {
    // Implementation of the elbow command


    public HangerCommand(ElevatorSubsystem elevator, ElevatorSubsystem.HangerState state) {
        // Use Actions.runBlocking to execute the command
        Actions.runBlocking(new SequentialAction(
                new InstantAction( () -> elevator.updateState(state))
        ));
    }
}
