package org.firstinspires.ftc.teamcode.Sequences.autoseq;

import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.InstantAction;
import com.acmerobotics.roadrunner.ParallelAction;
import com.acmerobotics.roadrunner.SequentialAction;
import com.acmerobotics.roadrunner.SleepAction;
import com.acmerobotics.roadrunner.ftc.Actions;

import org.firstinspires.ftc.teamcode.instantcommands.BucketCommand;
import org.firstinspires.ftc.teamcode.instantcommands.ClutchCommand;
import org.firstinspires.ftc.teamcode.instantcommands.ElbowCommand;
import org.firstinspires.ftc.teamcode.instantcommands.ElevatorCommand;
import org.firstinspires.ftc.teamcode.instantcommands.IntakeGripperCommand;
import org.firstinspires.ftc.teamcode.instantcommands.ShoulderCommand;
import org.firstinspires.ftc.teamcode.instantcommands.SpecimenArmCommand;
import org.firstinspires.ftc.teamcode.instantcommands.SpecimenGripCommand;
import org.firstinspires.ftc.teamcode.instantcommands.SpecimenWristCommand;
import org.firstinspires.ftc.teamcode.instantcommands.ViperCommand;
import org.firstinspires.ftc.teamcode.instantcommands.WristCommand;
import org.firstinspires.ftc.teamcode.instantcommands.XExtensionCommand;
import org.firstinspires.ftc.teamcode.subsystem.ElevatorSubsystem;
import org.firstinspires.ftc.teamcode.subsystem.IntakeSubsystem;
import org.firstinspires.ftc.teamcode.subsystem.SpecimenSubsystem;

public class InitialInitSeq {

    //TODO TELEOP INIT
    public InitialInitSeq(IntakeSubsystem intake, SpecimenSubsystem specimen, ElevatorSubsystem elevator) {
        Actions.runBlocking(new SequentialAction(

                        new InstantAction(() -> new ClutchCommand(elevator, ElevatorSubsystem.CLutchState.INIT)),
                        new InstantAction(() -> new XExtensionCommand(intake, IntakeSubsystem.XExtensionState.HOME)),
                        new InstantAction(() -> new ViperCommand(intake, IntakeSubsystem.ViperState.INIT)),
                        new InstantAction(() -> new BucketCommand(specimen, SpecimenSubsystem.BucketState.INIT)),
//                        new InstantAction(() -> new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HOME)),
                        new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN)),
                        new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.INIT)),
                        new InstantAction(() -> new ElbowCommand(intake, IntakeSubsystem.ElbowState.INIT)),
                        new InstantAction(() -> new WristCommand(intake, IntakeSubsystem.WristState.INIT)),

                        //todo specimen
//                        new InstantAction(() -> new SpecimenGripCommand(specimen, SpecimenSubsystem.SpecimenGripState.GRIP_OPEN)),
                        new SleepAction(0.25),//TODO UNDO THHIS
                        new InstantAction(() -> new SpecimenWristCommand(specimen, SpecimenSubsystem.SpecimenWristState.SPECIMEN_PICK)),
                        new InstantAction(() -> new SpecimenArmCommand(specimen, SpecimenSubsystem.SpecimenArmState.AUTO_SPECIMEN_ARM_INIT)),
                        new SleepAction(2.5),
                        new InstantAction(() -> new SpecimenGripCommand(specimen, SpecimenSubsystem.SpecimenGripState.GRIP_CLOSE))


                        )
        );
    }


    public static void InitialInitSeqLime(IntakeSubsystem intake, SpecimenSubsystem specimen, ElevatorSubsystem elevator) {
        Actions.runBlocking(new ParallelAction(

                        new InstantAction(() -> new ClutchCommand(elevator, ElevatorSubsystem.CLutchState.INIT)),
                        new InstantAction(() -> new XExtensionCommand(intake, IntakeSubsystem.XExtensionState.HOME)),
                        new InstantAction(() -> new ViperCommand(intake, IntakeSubsystem.ViperState.INIT)),
                        new InstantAction(() -> new BucketCommand(specimen, SpecimenSubsystem.BucketState.INIT)),
//                        new InstantAction(() -> new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HOME)),
                        new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN)),
                        new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.INIT)),
                        new InstantAction(() -> new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_PICK)),
                        new InstantAction(() -> new WristCommand(intake, IntakeSubsystem.WristState.INIT)),

                        //todo specimen
//                        new InstantAction(() -> new SpecimenGripCommand(specimen, SpecimenSubsystem.SpecimenGripState.GRIP_OPEN)),
                        new SleepAction(0.25),//TODO UNDO THHIS
                        new InstantAction(() -> new SpecimenWristCommand(specimen, SpecimenSubsystem.SpecimenWristState.SPECIMEN_PICK)),
                        new InstantAction(() -> new SpecimenArmCommand(specimen, SpecimenSubsystem.SpecimenArmState.SPECIMEN_PICK)),
                        new SleepAction(1.2),
                        new InstantAction(() -> new SpecimenGripCommand(specimen, SpecimenSubsystem.SpecimenGripState.GRIP_CLOSE))


                        )
        );
    }


    //TODO CAN BE USED IN AUTO
    public InitialInitSeq(IntakeSubsystem intake, SpecimenSubsystem specimen, ElevatorSubsystem elevator, String Auto) {
        Actions.runBlocking(new ParallelAction(

                        new InstantAction(() -> new ClutchCommand(elevator, ElevatorSubsystem.CLutchState.INIT)),
                        new InstantAction(() -> new BucketCommand(specimen, SpecimenSubsystem.BucketState.INIT)),
                        new InstantAction(() -> new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HOME)),
//                        new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.CLOSE)),
                        new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.INIT)),
                        new InstantAction(() -> new ElbowCommand(intake, IntakeSubsystem.ElbowState.INIT)),
                        new InstantAction(() -> new WristCommand(intake, IntakeSubsystem.WristState.INIT)),

                        //todo specimen
                        new InstantAction(() -> new SpecimenGripCommand(specimen, SpecimenSubsystem.SpecimenGripState.GRIP_OPEN))
                )
        );
    }

    //TODO TO BE USED IN TELEOP FOR RESETTING NOT In INITIAL START
    public static Action InitSeqFastAction(IntakeSubsystem intake, SpecimenSubsystem specimen, ElevatorSubsystem elevator) {
        return new ParallelAction(
                //TODO INTAKE INIT
                new InstantAction(() -> new XExtensionCommand(intake, IntakeSubsystem.XExtensionState.HOME)),
                new InstantAction(() -> new BucketCommand(specimen, SpecimenSubsystem.BucketState.INIT)),
                new InstantAction(() -> new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HOME)),
                new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.CLOSE)),
                new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.INIT)),
                new InstantAction(() -> new ElbowCommand(intake, IntakeSubsystem.ElbowState.INIT)),
                new InstantAction(() -> new WristCommand(intake, IntakeSubsystem.WristState.INIT))
        );

    }
}



















/* OLD INIT
  return new ParallelAction(
                //TODO INTAKE INIT
                new InstantAction(() -> new XExtensionCommand(intake, IntakeSubsystem.XExtensionState.HOME)),
                new InstantAction(() -> new BucketCommand(specimen, SpecimenSubsystem.BucketState.INIT)),
                new InstantAction(() -> new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HOME)),
                new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN)),
                new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.INIT)),
                new InstantAction(() -> new ElbowCommand(intake, IntakeSubsystem.ElbowState.INIT)),
                new InstantAction(() -> new WristCommand(intake, IntakeSubsystem.WristState.INIT)),

                new SequentialAction(
                        new SleepAction(timer),  //start with 1
                        new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.INIT)),
                        new InstantAction(() -> new ElbowCommand(intake, IntakeSubsystem.ElbowState.INIT)),
                        new InstantAction(() -> new WristCommand(intake, IntakeSubsystem.WristState.INIT))
                )

        );
 */

