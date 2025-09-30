package org.firstinspires.ftc.teamcode.Sequences.Specimen;

import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.InstantAction;
import com.acmerobotics.roadrunner.SequentialAction;
import com.acmerobotics.roadrunner.SleepAction;
import com.acmerobotics.roadrunner.ftc.Actions;

import org.firstinspires.ftc.teamcode.instantcommands.SpecimenArmCommand;
import org.firstinspires.ftc.teamcode.instantcommands.SpecimenGripCommand;
import org.firstinspires.ftc.teamcode.instantcommands.SpecimenWristCommand;
import org.firstinspires.ftc.teamcode.subsystem.IntakeSubsystem;
import org.firstinspires.ftc.teamcode.subsystem.SpecimenSubsystem;

public class SpecimenDropSeq {
    public SpecimenDropSeq(SpecimenSubsystem specimen, double timer) {
        Actions.runBlocking(
                new SequentialAction(
                        new InstantAction(() -> new SpecimenArmCommand(specimen, SpecimenSubsystem.SpecimenArmState.SPECIMEN_DROP)),
                        new SleepAction(timer),
                        new InstantAction(() -> new SpecimenGripCommand(specimen, SpecimenSubsystem.SpecimenGripState.GRIP_OPEN)),
                        new SleepAction(0.35),
                        //GO FOR PICK
                        new InstantAction(() -> new SpecimenArmCommand(specimen, SpecimenSubsystem.SpecimenArmState.SPECIMEN_PICK)),
                        new InstantAction(() -> new SpecimenWristCommand(specimen, SpecimenSubsystem.SpecimenWristState.SPECIMEN_PICK))


                ));
    }


    public static Action SpecimenDropSeqAction(SpecimenSubsystem specimen, double timer, double timer2, double timer3) {
        return new SequentialAction(
                new InstantAction(() -> new SpecimenGripCommand(specimen, SpecimenSubsystem.SpecimenGripState.GRIP_CLOSE)), //remove this later

                new InstantAction(() -> new SpecimenArmCommand(specimen, SpecimenSubsystem.SpecimenArmState.SPECIMEN_DROP)),
                new SleepAction(timer),
                new InstantAction(() -> new SpecimenGripCommand(specimen, SpecimenSubsystem.SpecimenGripState.GRIP_OPEN)),
                new InstantAction(() -> new SpecimenWristCommand(specimen, SpecimenSubsystem.SpecimenWristState.SPECIMEN_AFTER_DROP)),
                new SleepAction(timer2),
                //GO FOR PICK
                new InstantAction(() -> new SpecimenWristCommand(specimen, SpecimenSubsystem.SpecimenWristState.SPECIMEN_PICK)),
                new InstantAction(() -> new SpecimenArmCommand(specimen, SpecimenSubsystem.SpecimenArmState.SPECIMEN_PICK))


        );
    }


    //TODO CURRENTLY USING IN TELEOP
    public static Action SpecimenDropSeqAction(SpecimenSubsystem specimen, double timer) {
        return new SequentialAction(

                new InstantAction(() -> new SpecimenArmCommand(specimen, SpecimenSubsystem.SpecimenArmState.SPECIMEN_DROP)),
                new SleepAction(timer),
                new InstantAction(() -> new SpecimenGripCommand(specimen, SpecimenSubsystem.SpecimenGripState.GRIP_OPEN)),
                new InstantAction(() -> new SpecimenArmCommand(specimen, SpecimenSubsystem.SpecimenArmState.SPECIMEN_AFTER_DROP))
        );
    }

    //ROBOKINGS
    public static Action SpecimenDropSeqAction(SpecimenSubsystem specimen, IntakeSubsystem intake, double timer) {
        return new SequentialAction(
                new InstantAction(() -> new SpecimenArmCommand(specimen, SpecimenSubsystem.SpecimenArmState.SPECIMEN_DROP)),
                new SleepAction(timer),
                new InstantAction(() -> new SpecimenGripCommand(specimen, SpecimenSubsystem.SpecimenGripState.GRIP_OPEN)),
                new InstantAction(() -> new SpecimenArmCommand(specimen, SpecimenSubsystem.SpecimenArmState.SPECIMEN_AFTER_DROP))
        );
    }

}

/*
     new InstantAction(() -> new SpecimenGripCommand(specimen, SpecimenSubsystem.SpecimenGripState.GRIP_CLOSE)), //remove this later

                new InstantAction(() -> new SpecimenArmCommand(specimen, SpecimenSubsystem.SpecimenArmState.SPECIMEN_DROP)),
                new SleepAction(timer),
                new InstantAction(() -> new SpecimenGripCommand(specimen, SpecimenSubsystem.SpecimenGripState.GRIP_OPEN)),
                new InstantAction(() -> new SpecimenWristCommand(specimen, SpecimenSubsystem.SpecimenWristState.SPECIMEN_AFTER_DROP)),
                new SleepAction(timer2),
                //GO FOR PICK
                new InstantAction(() -> new SpecimenWristCommand(specimen, SpecimenSubsystem.SpecimenWristState.SPECIMEN_PICK)),
                new InstantAction(() -> new SpecimenArmCommand(specimen, SpecimenSubsystem.SpecimenArmState.SPECIMEN_PICK))

 */