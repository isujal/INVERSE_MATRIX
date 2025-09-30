package org.firstinspires.ftc.teamcode.instantcommands;

import com.acmerobotics.roadrunner.InstantAction;
import com.acmerobotics.roadrunner.SequentialAction;
import com.acmerobotics.roadrunner.ftc.Actions;

import org.firstinspires.ftc.teamcode.subsystem.ElevatorSubsystem;

public class ClutchCommand {
    public ClutchCommand(ElevatorSubsystem elevator, ElevatorSubsystem.CLutchState state) {
        Actions.runBlocking(new SequentialAction(
                new InstantAction( () -> elevator.updateState(state))
        ));
    }
    
}
