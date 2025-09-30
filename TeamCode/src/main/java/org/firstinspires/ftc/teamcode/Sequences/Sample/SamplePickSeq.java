package org.firstinspires.ftc.teamcode.Sequences.Sample;

import android.view.Display;

import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.InstantAction;
import com.acmerobotics.roadrunner.ParallelAction;
import com.acmerobotics.roadrunner.SequentialAction;
import com.acmerobotics.roadrunner.SleepAction;
import com.acmerobotics.roadrunner.ftc.Actions;

import org.firstinspires.ftc.teamcode.instantcommands.ElbowCommand;
import org.firstinspires.ftc.teamcode.instantcommands.IntakeGripperCommand;
import org.firstinspires.ftc.teamcode.instantcommands.ShoulderCommand;
import org.firstinspires.ftc.teamcode.instantcommands.WristCommand;
import org.firstinspires.ftc.teamcode.instantcommands.XExtensionCommand;
import org.firstinspires.ftc.teamcode.subsystem.IntakeSubsystem;

public class SamplePickSeq {

    public enum PickState {
        FIRST_PRE_PICK,
        PICK,
        FIRST_PICK_AUTO,

    }

    public SamplePickSeq(IntakeSubsystem intake, int mode) {
        if (mode == 1) {
            Actions.runBlocking(
                    new ParallelAction(
                            new InstantAction(() -> new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_PICK)),
                            new InstantAction(() -> new WristCommand(intake, IntakeSubsystem.WristState.SAMPLE_PICK)),
                            new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK)),
                            new InstantAction(() -> new XExtensionCommand(intake, IntakeSubsystem.XExtensionState.HIGH))

                    ));
        } else if (mode == 2) {
            Actions.runBlocking(
                    new SequentialAction(
                            new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.GRIP_MODE)),
                            new InstantAction(() -> new WristCommand(intake, IntakeSubsystem.WristState.GRIP_MODE)),          //HORI
                            new InstantAction(() -> new ElbowCommand(intake, IntakeSubsystem.ElbowState.GRIP_MODE)),
                            new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.CLOSE))
                    ));
        } else if (mode == 3) { //Actual Pick
            Actions.runBlocking(
                    new SequentialAction(
                            new InstantAction(() -> new WristCommand(intake, IntakeSubsystem.WristState.AUTO_1ST_SAMPLE)),
                            new InstantAction(() -> new XExtensionCommand(intake, IntakeSubsystem.XExtensionState.HIGH)),
                            new InstantAction(() -> new ElbowCommand(intake, IntakeSubsystem.ElbowState.AUTO_1ST_SAMPLE)),
                            new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.AUTO_1ST_SAMPLE))
                    ));
        }
    }

    public SamplePickSeq(IntakeSubsystem intake, PickState state) {
        if (state == PickState.FIRST_PRE_PICK) {
            Actions.runBlocking(
                    new ParallelAction( //TODO OG SEQUEN INDIA
                            new InstantAction(() -> new WristCommand(intake, IntakeSubsystem.WristState.AUTO_1ST_SAMPLE)),
                            new InstantAction(() -> new XExtensionCommand(intake, IntakeSubsystem.XExtensionState.HIGH)),
                            new InstantAction(() -> new ElbowCommand(intake, IntakeSubsystem.ElbowState.AUTO_1ST_SAMPLE)),
                            new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.AUTO_1ST_SAMPLE))
                    ));
        }
        if (state == PickState.PICK) {
            Actions.runBlocking(
                    new SequentialAction(
                            new InstantAction(() -> new WristCommand(intake, IntakeSubsystem.WristState.AUTO_1ST_SAMPLE)),
                            new InstantAction(() -> new ElbowCommand(intake, IntakeSubsystem.ElbowState.AUTO_1ST_SAMPLE)),
                            new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.AUTO_1ST_SAMPLE))
                    ));
        }
    }


    public static Action SamplePickSeqActionLime(IntakeSubsystem intake) {
        return new SequentialAction(
                new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PICK)),
                new InstantAction(() -> new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_PICK)),
                new SleepAction(0.2),//0.125
                new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.CLOSE))

        );
    }

    public static Action SamplePickSeqActionLime(IntakeSubsystem intake, double wait) {
        return new SequentialAction(
                new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PICK)),
//                new InstantAction(() -> new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_PICK)),
                new SleepAction(wait),//0.125
                new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.CLOSE))

        );
    }

}
