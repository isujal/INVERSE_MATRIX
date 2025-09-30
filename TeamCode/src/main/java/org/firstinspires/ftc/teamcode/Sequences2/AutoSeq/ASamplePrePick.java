package org.firstinspires.ftc.teamcode.Sequences2.AutoSeq;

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

//TODO USED IN SPECIMEN FOR PRESET ADD MORE IN THIS
public class ASamplePrePick {

    public ASamplePrePick(IntakeSubsystem in, String st) {
        if (st== "FIRST_PRE_PICK") {
            Actions.runBlocking(
                    new ParallelAction( //TODO OG SEQUEN INDIA
                            new InstantAction(() -> new WristCommand(in, IntakeSubsystem.WristState.AUTO_1ST_SAMPLE)),
                            new InstantAction(() -> new XExtensionCommand(in, IntakeSubsystem.XExtensionState.HIGH)),
                            new InstantAction(() -> new ElbowCommand(in, IntakeSubsystem.ElbowState.AUTO_1ST_SAMPLE)),
                            new InstantAction(() -> new ShoulderCommand(in, IntakeSubsystem.ShoulderState.AUTO_1ST_SAMPLE))
                    ));
        }
        if(st=="AFTER_PICK"){
            Actions.runBlocking(
                    new ParallelAction(
                            in.Elbow(IntakeSubsystem.ElbowState.SAMPLE_PREPICK),
                            in.Shoulder(IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK)
                    )
            );
        }
        if(st=="TEST"){
            Actions.runBlocking(
                    new ParallelAction(
                            in.XExtension(IntakeSubsystem.XExtensionState.HIGH),
                            in.Wrist(IntakeSubsystem.WristState.SAMPLE_PICK),
                            in.Elbow(IntakeSubsystem.ElbowState.SAMPLE_PREPICK),
                            in.Shoulder(IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK)
                    )
            );
        }

    }

}
