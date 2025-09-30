package org.firstinspires.ftc.teamcode.Sequences.autoseq;

import com.acmerobotics.roadrunner.InstantAction;
import com.acmerobotics.roadrunner.SequentialAction;
import com.acmerobotics.roadrunner.SleepAction;
import com.acmerobotics.roadrunner.ftc.Actions;

import org.firstinspires.ftc.teamcode.instantcommands.SpecimenArmCommand;
import org.firstinspires.ftc.teamcode.instantcommands.SpecimenGripCommand;
import org.firstinspires.ftc.teamcode.instantcommands.SpecimenWristCommand;
import org.firstinspires.ftc.teamcode.subsystem.SpecimenSubsystem;

public class AutoSpecimenDropSeq {

    public enum SpeciDropState{
        TELE,
        AUTO,
    }
    public AutoSpecimenDropSeq(SpecimenSubsystem specimen, double timer, int i) {
        if (i == 1) {//full cycle
            Actions.runBlocking(
                    new SequentialAction(

                            new InstantAction(() -> new SpecimenArmCommand(specimen, SpecimenSubsystem.SpecimenArmState.SPECIMEN_DROP)),
                            new SleepAction(0.2),
                            new InstantAction(() -> new SpecimenGripCommand(specimen, SpecimenSubsystem.SpecimenGripState.GRIP_OPEN)),
                            new SleepAction(timer),
                            new InstantAction(() -> new SpecimenArmCommand(specimen, SpecimenSubsystem.SpecimenArmState.SPECIMEN_PICK)),
                            new InstantAction(() -> new SpecimenWristCommand(specimen, SpecimenSubsystem.SpecimenWristState.SPECIMEN_PICK))

                    ));
        }
        else if (i == 2) {
            Actions.runBlocking(
                    new SequentialAction(

                            new InstantAction(() -> new SpecimenArmCommand(specimen, SpecimenSubsystem.SpecimenArmState.SPECIMEN_DROP)),//SPECIMEN_DROP TODO OG
                            new SleepAction(timer),
                            new InstantAction(() -> new SpecimenGripCommand(specimen, SpecimenSubsystem.SpecimenGripState.GRIP_OPEN))
                    ));
        } else if (i == 3) {
            Actions.runBlocking(
                    new SequentialAction(

                            new InstantAction(() -> new SpecimenArmCommand(specimen, SpecimenSubsystem.SpecimenArmState.SPECIMEN_DROP)),
                            new SleepAction(timer),
                            new InstantAction(() -> new SpecimenGripCommand(specimen, SpecimenSubsystem.SpecimenGripState.GRIP_OPEN))
//                            new InstantAction(() -> new SpecimenArmCommand(specimen, SpecimenSubsystem.SpecimenArmState.SPECIMEN_AFTER_DROP))
//if needed uncomment above one later
                    ));
        }

        else if (i == 4) {
            Actions.runBlocking(
                    new SequentialAction(
                            new InstantAction(() -> new SpecimenArmCommand(specimen, SpecimenSubsystem.SpecimenArmState.SPECIMEN_DROP))
                    ));
        }
    }


}

