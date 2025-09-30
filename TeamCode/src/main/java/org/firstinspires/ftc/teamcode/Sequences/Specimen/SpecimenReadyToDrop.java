package org.firstinspires.ftc.teamcode.Sequences.Specimen;

import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.InstantAction;
import com.acmerobotics.roadrunner.SequentialAction;
import com.acmerobotics.roadrunner.SleepAction;
import com.acmerobotics.roadrunner.ftc.Actions;

import org.firstinspires.ftc.teamcode.instantcommands.ElbowCommand;
import org.firstinspires.ftc.teamcode.instantcommands.IntakeGripperCommand;
import org.firstinspires.ftc.teamcode.instantcommands.ShoulderCommand;
import org.firstinspires.ftc.teamcode.instantcommands.SpecimenArmCommand;
import org.firstinspires.ftc.teamcode.instantcommands.SpecimenGripCommand;
import org.firstinspires.ftc.teamcode.instantcommands.SpecimenWristCommand;
import org.firstinspires.ftc.teamcode.instantcommands.ViperCommand;
import org.firstinspires.ftc.teamcode.instantcommands.WristCommand;
import org.firstinspires.ftc.teamcode.instantcommands.XExtensionCommand;
import org.firstinspires.ftc.teamcode.hardware.RobotHardware;
import org.firstinspires.ftc.teamcode.subsystem.IntakeSubsystem;
import org.firstinspires.ftc.teamcode.subsystem.SpecimenSubsystem;

public class SpecimenReadyToDrop {
    public SpecimenReadyToDrop(SpecimenSubsystem specimen) {
        Actions.runBlocking(
                new SequentialAction(
                        new InstantAction(() -> new SpecimenGripCommand(specimen, SpecimenSubsystem.SpecimenGripState.GRIP_CLOSE)),
                        new SleepAction(0.15),//remove this confirm
                        new InstantAction(() -> new SpecimenArmCommand(specimen, SpecimenSubsystem.SpecimenArmState.AUTO_SPECIMEN_PRE_DROP)),
                        new SleepAction(0.2),//0.25 bEST
                        new InstantAction(() -> new SpecimenWristCommand(specimen, SpecimenSubsystem.SpecimenWristState.SPECIMEN_DROP))
                ));
    }

    public SpecimenReadyToDrop(SpecimenSubsystem specimen, int mode) {
        if (mode == 1) {
            Actions.runBlocking(
                    new SequentialAction(
                            new InstantAction(() -> new SpecimenArmCommand(specimen, SpecimenSubsystem.SpecimenArmState.AUTO_SPECIMEN_PRE_DROP)),//AUTO_SPECIMEN_PRE_DROP
                            new SleepAction(0.2),//0.2 bEST
                            new InstantAction(() -> new SpecimenWristCommand(specimen, SpecimenSubsystem.SpecimenWristState.SPECIMEN_DROP))
                    ));
        } else if (mode == 2) {
            Actions.runBlocking(
                    new SequentialAction(
                            new InstantAction(() -> new SpecimenArmCommand(specimen, SpecimenSubsystem.SpecimenArmState.SPECIMEN_PRE_DROP))

                    ));
        } else if (mode == 3) {
            Actions.runBlocking(
                    new SequentialAction(
                            new InstantAction(() -> new SpecimenArmCommand(specimen, SpecimenSubsystem.SpecimenArmState.SPECIMEN_PRE_DROP)),
                            new SleepAction(0.1),//0.2 bEST
                            new InstantAction(() -> new SpecimenWristCommand(specimen, SpecimenSubsystem.SpecimenWristState.SPECIMEN_DROP))
                    ));
        }

    }

    //might two point for servo damping and add wrist safe while picking (rotate a bit to avoid hitting val)
    //TODO ADD X-EXTENSIONREQ FOR SPECIMEN ALIGNMENT
    public static Action SpecimenReadyToDrop(SpecimenSubsystem specimen) {
        return new SequentialAction(
                new InstantAction(() -> new SpecimenGripCommand(specimen, SpecimenSubsystem.SpecimenGripState.GRIP_CLOSE)),
                new SleepAction(0.15),//remove this confirm
                new InstantAction(() -> new SpecimenArmCommand(specimen, SpecimenSubsystem.SpecimenArmState.SPECIMEN_PRE_DROP)),
                new SleepAction(0.35),//0.45 bEST
                new InstantAction(() -> new SpecimenWristCommand(specimen, SpecimenSubsystem.SpecimenWristState.SPECIMEN_DROP))
        );
    }

    public static Action SpecimenReadyToDropSensor(SpecimenSubsystem specimen) {
        return new SequentialAction(
                new InstantAction(() -> new SpecimenGripCommand(specimen, SpecimenSubsystem.SpecimenGripState.GRIP_CLOSE)),
//                new SleepAction(0.15),//remove this confirm
                new InstantAction(() -> new SpecimenArmCommand(specimen, SpecimenSubsystem.SpecimenArmState.SPECIMEN_PRE_DROP)),
                new SleepAction(0.35),//0.45 bEST
                new InstantAction(() -> new SpecimenWristCommand(specimen, SpecimenSubsystem.SpecimenWristState.SPECIMEN_DROP))
        );
    }

    public static Action SpecimenReadyToDrop(IntakeSubsystem intake, SpecimenSubsystem specimen, RobotHardware robot) {
        return new SequentialAction(
                //SIDE DROP
                new InstantAction(() -> new XExtensionCommand(intake, IntakeSubsystem.XExtensionState.INIT)),
                new InstantAction(() -> {
                    robot.intakeShoulder.setPosition(0.3606);
                    robot.elbow.setPosition(0.601);
                }),
                new SleepAction(0.1),
                new InstantAction(() -> {
                    robot.viper.setPosition(0.238);
                }),
                new SleepAction(0.15),//0.2CB
                new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN)),
                new SleepAction(0.15), //TODO TUNE THIS 0.25 CB
                //SIDE DROP COMPLETED


                //Specimen Pick
                new InstantAction(() -> new SpecimenGripCommand(specimen, SpecimenSubsystem.SpecimenGripState.GRIP_CLOSE)),
                new SleepAction(0.15),//remove this confirm
                new InstantAction(() -> new SpecimenArmCommand(specimen, SpecimenSubsystem.SpecimenArmState.SPECIMEN_PRE_DROP)),
                new SleepAction(0.35),//0.45 bEST
                new InstantAction(() -> new SpecimenWristCommand(specimen, SpecimenSubsystem.SpecimenWristState.SPECIMEN_DROP)),

                //SIDE DROP TO INIT
                new InstantAction(() -> new ViperCommand(intake, IntakeSubsystem.ViperState.INIT)),
                new SleepAction(0.15),
                new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_DROP)),
                new InstantAction(() -> new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_DROP)),
                new InstantAction(() -> new WristCommand(intake, IntakeSubsystem.WristState.INIT))
        );
    }


}
