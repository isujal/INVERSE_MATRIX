package org.firstinspires.ftc.teamcode.Sequences.Sample;

import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.InstantAction;
import com.acmerobotics.roadrunner.ParallelAction;
import com.acmerobotics.roadrunner.SequentialAction;
import com.acmerobotics.roadrunner.SleepAction;
import com.acmerobotics.roadrunner.ftc.Actions;

import org.firstinspires.ftc.teamcode.instantcommands.BucketCommand;
import org.firstinspires.ftc.teamcode.instantcommands.BucketFlapCommand;
import org.firstinspires.ftc.teamcode.instantcommands.ElbowCommand;
import org.firstinspires.ftc.teamcode.instantcommands.ElevatorCommand;
import org.firstinspires.ftc.teamcode.instantcommands.IntakeGripperCommand;
import org.firstinspires.ftc.teamcode.instantcommands.ShoulderCommand;
import org.firstinspires.ftc.teamcode.instantcommands.ViperCommand;
import org.firstinspires.ftc.teamcode.instantcommands.WristCommand;
import org.firstinspires.ftc.teamcode.instantcommands.XExtensionCommand;
import org.firstinspires.ftc.teamcode.subsystem.ElevatorSubsystem;
import org.firstinspires.ftc.teamcode.subsystem.IntakeSubsystem;
import org.firstinspires.ftc.teamcode.subsystem.SpecimenSubsystem;

public class SamplePrePickSeq {
    public SamplePrePickSeq(IntakeSubsystem intake) {
        Actions.runBlocking(new ParallelAction(
                new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN)),
                new InstantAction(() -> new WristCommand(intake, IntakeSubsystem.WristState.SAMPLE_PICK)),
                new InstantAction(() -> new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_PREPICK)),
                new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK))
        ));
    }

    public static Action UpdtaedSamplePrePickSeqAction(IntakeSubsystem intake, IntakeSubsystem.XExtensionState xtension, double xtendTime) {
        return new ParallelAction(
                new InstantAction(() -> new XExtensionCommand(intake, xtension)),
                new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK)),
                new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN)),
                new InstantAction(() -> new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_PREPICK)),
                new InstantAction(() -> new WristCommand(intake, IntakeSubsystem.WristState.SAMPLE_PICK))
        );
//        return new SequentialAction(
//                new InstantAction(() -> new XExtensionCommand(intake, xtension)),
//                new SleepAction(xtendTime),//0.3
//                new ParallelAction(
//                        new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK)),
//                        new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN)),
//                        new InstantAction(() -> new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_PREPICK)),
//                        new InstantAction(() -> new WristCommand(intake, IntakeSubsystem.WristState.SAMPLE_PICK))
//                )
//        );
    }

    public static Action UpdtaedSamplePrePickSeqAction(IntakeSubsystem intake, IntakeSubsystem.XExtensionState xtension, double xtendTime, String prepick) {
        if (prepick == "SAMPLE") {
            return new SequentialAction(
                    new InstantAction(() -> new XExtensionCommand(intake, xtension)),
                    new SleepAction(xtendTime),//0.3
                    new ParallelAction(
                            new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK)),
                            new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN)),
                            new InstantAction(() -> new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_PREPICK)),
                            new InstantAction(() -> new WristCommand(intake, IntakeSubsystem.WristState.SAMPLE_PICK))
                    )
            );
        } else if (prepick == "SPECIMEN") {
            return new ParallelAction(
                    new InstantAction(() -> new XExtensionCommand(intake, xtension)),
                    new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK)),
                    new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN)),
                    new InstantAction(() -> new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_PREPICK)),
                    new InstantAction(() -> new WristCommand(intake, IntakeSubsystem.WristState.SAMPLE_PICK))
            );
        } else {
            // Default return action (can be an empty ParallelAction or an exception)
            throw new IllegalArgumentException("Invalid mode: ");
            // return new ParallelAction(); // Alternative: return an empty action instead of throwing
        }
    }


}


