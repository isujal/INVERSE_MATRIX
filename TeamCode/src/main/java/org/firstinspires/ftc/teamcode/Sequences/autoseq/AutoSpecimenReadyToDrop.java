package org.firstinspires.ftc.teamcode.Sequences.autoseq;

import com.acmerobotics.roadrunner.InstantAction;
import com.acmerobotics.roadrunner.SequentialAction;
import com.acmerobotics.roadrunner.SleepAction;
import com.acmerobotics.roadrunner.ftc.Actions;

import org.firstinspires.ftc.teamcode.instantcommands.SpecimenArmCommand;
import org.firstinspires.ftc.teamcode.instantcommands.SpecimenGripCommand;
import org.firstinspires.ftc.teamcode.instantcommands.SpecimenWristCommand;
import org.firstinspires.ftc.teamcode.subsystem.SpecimenSubsystem;

public class AutoSpecimenReadyToDrop {
    public AutoSpecimenReadyToDrop(SpecimenSubsystem specimen,double timer) {
        Actions.runBlocking(
                new SequentialAction(
                        new InstantAction(() -> new SpecimenGripCommand(specimen, SpecimenSubsystem.SpecimenGripState.GRIP_CLOSE)),
                        new InstantAction(() -> new SpecimenArmCommand(specimen, SpecimenSubsystem.SpecimenArmState.SPECIMEN_PRE_DROP)),
                        new SleepAction(timer),//0.3
                        new InstantAction(() -> new SpecimenWristCommand(specimen, SpecimenSubsystem.SpecimenWristState.SPECIMEN_DROP))
                ));
    }
}
