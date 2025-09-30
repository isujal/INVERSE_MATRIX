package org.firstinspires.ftc.teamcode.Sequences;

import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.InstantAction;
import com.acmerobotics.roadrunner.ParallelAction;
import com.acmerobotics.roadrunner.SequentialAction;
import com.acmerobotics.roadrunner.SleepAction;
import com.acmerobotics.roadrunner.ftc.Actions;

import org.firstinspires.ftc.teamcode.instantcommands.BucketCommand;
import org.firstinspires.ftc.teamcode.instantcommands.BucketFlapCommand;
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

public class InitSeq {


    //TODO TELEOP INIT
    public InitSeq(IntakeSubsystem intake, SpecimenSubsystem specimen, ElevatorSubsystem elevator) {
        Actions.runBlocking(new SequentialAction(

                        new InstantAction(() -> new ViperCommand(intake, IntakeSubsystem.ViperState.INIT)),
                        new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.AUTO_3RD_SAMPLE)),
                        new SleepAction(0.4),
                        new InstantAction(() -> new ClutchCommand(elevator, ElevatorSubsystem.CLutchState.INIT)),
                        new InstantAction(() -> new XExtensionCommand(intake, IntakeSubsystem.XExtensionState.HOME)),
                        new InstantAction(() -> new BucketCommand(specimen, SpecimenSubsystem.BucketState.INIT)),
                        new InstantAction(() -> new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.OPEN)),
                        new InstantAction(() -> new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HOME)),
                        new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN)),
                        new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.INIT)),
                        new InstantAction(() -> new ElbowCommand(intake, IntakeSubsystem.ElbowState.INIT)),
                        new InstantAction(() -> new WristCommand(intake, IntakeSubsystem.WristState.INIT)),

                        //todo specimen
                        new InstantAction(() -> new SpecimenGripCommand(specimen, SpecimenSubsystem.SpecimenGripState.GRIP_OPEN)),
                        new SleepAction(0.25),//TODO UNDO THIS
                        new InstantAction(() -> new SpecimenWristCommand(specimen, SpecimenSubsystem.SpecimenWristState.SPECIMEN_PICK)),
                        new InstantAction(() -> new SpecimenArmCommand(specimen, SpecimenSubsystem.SpecimenArmState.SPECIMEN_PICK))


                )
        );
    }


    //TODO CAN BE USED IN AUTO
    public InitSeq(IntakeSubsystem intake, SpecimenSubsystem specimen, ElevatorSubsystem elevator, String Auto) {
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
                new InstantAction(()-> new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.OPEN)),
                new InstantAction(() -> new BucketCommand(specimen, SpecimenSubsystem.BucketState.INIT)),
                new InstantAction(() -> new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HOME)),
                new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN)),
                new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_DROP)),
                new InstantAction(() -> new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_DROP)),
                new InstantAction(() -> new WristCommand(intake, IntakeSubsystem.WristState.INIT)),
                new InstantAction(() -> new ViperCommand(intake, IntakeSubsystem.ViperState.INIT))
        );
    }


    public static Action InitSeqFastAction(IntakeSubsystem intake, SpecimenSubsystem specimen, ElevatorSubsystem elevator,String initSeq) {
        if (initSeq == "SAMPLE") {
            return new ParallelAction(
                    new InstantAction(() -> new XExtensionCommand(intake, IntakeSubsystem.XExtensionState.HOME)),
                    new InstantAction(() -> new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.OPEN)),
                    new InstantAction(() -> new BucketCommand(specimen, SpecimenSubsystem.BucketState.INIT)),
                    new InstantAction(() -> new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HOME)),
                    new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN)),
                    new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_DROP)),
                    new InstantAction(() -> new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_DROP)),
                    new InstantAction(() -> new WristCommand(intake, IntakeSubsystem.WristState.INIT)),
                    new InstantAction(() -> new ViperCommand(intake, IntakeSubsystem.ViperState.INIT))
            );
        } else if (initSeq =="SPECIMEN") {
            return new ParallelAction(
                    new InstantAction(() -> new XExtensionCommand(intake, IntakeSubsystem.XExtensionState.HOME)),
                    new InstantAction(() -> new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.OPEN)),
                    new InstantAction(() -> new BucketCommand(specimen, SpecimenSubsystem.BucketState.INIT)),
                    new InstantAction(() -> new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HOME)),
                    new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN)),
                    new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_MOD_INIT)),
                    new InstantAction(() -> new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_MOD_INIT)),
                    new InstantAction(() -> new WristCommand(intake, IntakeSubsystem.WristState.INIT)),
                    new InstantAction(() -> new ViperCommand(intake, IntakeSubsystem.ViperState.INIT))
            );
        } else {
            // Default return action (can be an empty ParallelAction or an exception)
            throw new IllegalArgumentException("Invalid mode: ");
            // return new ParallelAction(); // Alternative: return an empty action instead of throwing
        }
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

