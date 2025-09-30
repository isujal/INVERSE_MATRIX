package org.firstinspires.ftc.teamcode.instantcommands;

import com.acmerobotics.roadrunner.InstantAction;
import com.acmerobotics.roadrunner.SequentialAction;
import com.acmerobotics.roadrunner.ftc.Actions;

import org.firstinspires.ftc.teamcode.subsystem.ElevatorSubsystem;
import org.firstinspires.ftc.teamcode.subsystem.KElevatorSubsystem;

public class ElevatorCommand {
    public ElevatorCommand(ElevatorSubsystem elevator, ElevatorSubsystem.ElevatorState state) {
        // Update the elevator state immediately
        Actions.runBlocking(new SequentialAction(
                new InstantAction( () -> elevator.updateState(state))
        ));
    }
    public ElevatorCommand(KElevatorSubsystem elevator, KElevatorSubsystem.ElevatorState state,boolean killVelocity) {
        // Update the elevator state immediately
        Actions.runBlocking(new SequentialAction(
                new InstantAction( () -> elevator.updateState(state,killVelocity))
        ));
    }

}
