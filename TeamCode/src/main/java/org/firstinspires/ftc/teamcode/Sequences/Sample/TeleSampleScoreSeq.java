package org.firstinspires.ftc.teamcode.Sequences.Sample;

import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.InstantAction;
import com.acmerobotics.roadrunner.SequentialAction;
import com.acmerobotics.roadrunner.SleepAction;
import com.acmerobotics.roadrunner.ftc.Actions;

import org.firstinspires.ftc.teamcode.instantcommands.BucketCommand;
import org.firstinspires.ftc.teamcode.instantcommands.BucketFlapCommand;
import org.firstinspires.ftc.teamcode.instantcommands.ElevatorCommand;
import org.firstinspires.ftc.teamcode.instantcommands.ShoulderCommand;
import org.firstinspires.ftc.teamcode.subsystem.ElevatorSubsystem;
import org.firstinspires.ftc.teamcode.subsystem.IntakeSubsystem;
import org.firstinspires.ftc.teamcode.subsystem.SpecimenSubsystem;

public class TeleSampleScoreSeq {
    public TeleSampleScoreSeq(IntakeSubsystem intake, SpecimenSubsystem specimen, ElevatorSubsystem elevator) {
        Actions.runBlocking(
                new SequentialAction(
                        new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK)),
                        new InstantAction(() -> new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.OPEN)),
                        new SleepAction(0.2),//0.3B
                        new InstantAction(() -> new BucketCommand(specimen, SpecimenSubsystem.BucketState.INIT)),
                        new InstantAction(() -> new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HOME))
                ));
    }

    public static Action sampleScoreSeq(IntakeSubsystem intake, SpecimenSubsystem specimen, ElevatorSubsystem elevator,double flapTimer) {
        return new SequentialAction(
                new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK)),
                new InstantAction(() -> new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.OPEN)),
                new SleepAction(flapTimer),//0.3B
                new InstantAction(() -> new BucketCommand(specimen, SpecimenSubsystem.BucketState.INIT)),
                new InstantAction(() -> new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HOME))
        );
    }
}
