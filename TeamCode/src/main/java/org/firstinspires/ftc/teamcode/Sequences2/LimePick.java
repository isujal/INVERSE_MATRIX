package org.firstinspires.ftc.teamcode.Sequences2;

import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.InstantAction;
import com.acmerobotics.roadrunner.ParallelAction;
import com.acmerobotics.roadrunner.SequentialAction;
import com.acmerobotics.roadrunner.SleepAction;
import com.acmerobotics.roadrunner.ftc.Actions;

import org.firstinspires.ftc.teamcode.VisionUtils.LimeLightUtils;
import org.firstinspires.ftc.teamcode.hardware.Globals;
import org.firstinspires.ftc.teamcode.hardware.RobotHardware;
import org.firstinspires.ftc.teamcode.instantcommands.ElbowCommand;
import org.firstinspires.ftc.teamcode.instantcommands.IntakeGripperCommand;
import org.firstinspires.ftc.teamcode.instantcommands.ShoulderCommand;
import org.firstinspires.ftc.teamcode.instantcommands.ViperCommand;
import org.firstinspires.ftc.teamcode.instantcommands.WristCommand;
import org.firstinspires.ftc.teamcode.instantcommands.XExtensionCommand;
import org.firstinspires.ftc.teamcode.subsystem.IntakeSubsystem;
import org.firstinspires.ftc.teamcode.subsystem.SpecimenSubsystem;

public class LimePick {
    //d1 best 30
    //fastest  31
    //
    public LimePick(RobotHardware robot, IntakeSubsystem intake, LimeLightUtils limeUtil, double d1) {
        Actions.runBlocking(
                new SequentialAction(
                        new ParallelAction(
                                new InstantAction(() -> intake.setShoulder(Globals.shoulderSamplePrePick)),
                                new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN)),
                                new InstantAction(() -> intake.extendXExtensionInch(limeUtil.ext_target, 1)),
                                new InstantAction(() -> intake.setWrist(limeUtil.wrist_target)),
                                new InstantAction(() -> robot.elbow.setPosition(0.12)),
                                new InstantAction(() -> intake.setViper(limeUtil.viper_target))
                        ),
                        new SleepAction(d1),
                        new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_LIME_PICK)),
                        new SleepAction(0.15),
                        new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.CLOSE)),
                        new SleepAction(0.2)
                        // new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK))
                ));
    }

    public static Action limePickSeq(double ExtDelay, double dt1, IntakeSubsystem intake, SpecimenSubsystem sp) {

        return new ParallelAction(
                intake.Gripper(IntakeSubsystem.IntakeGripperState.OPEN),
                intake.XExtension(IntakeSubsystem.XExtensionState.LL_EXT),
                intake.Shoulder(IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK),
                intake.Elbow(IntakeSubsystem.ElbowState.SAMPLE_PREPICK),
                intake.Wrist(IntakeSubsystem.WristState.LL_WRIST), //TODO LL WRIST UPDATE
                intake.Viper(IntakeSubsystem.ViperState.LL_VIPER),  //TODO LL VIPER UPDATE
                /** Intake Pick **/
                new SequentialAction(
                        new SleepAction(ExtDelay),
                        intake.Shoulder(IntakeSubsystem.ShoulderState.AUTO_SAMPLE_PICK),
                        intake.Elbow(IntakeSubsystem.ElbowState.SAMPLE_PICK),
                        new SleepAction(dt1),//0.1
                        intake.Gripper(IntakeSubsystem.IntakeGripperState.CLOSE),
                        new SleepAction(dt1 * 2) //0.2  //try 0.12
                ),
                /** Specimen Arm **/
                new SequentialAction(
                        sp.spArm(SpecimenSubsystem.SpecimenArmState.SPECIMEN_DROP),
                        new SleepAction(0.2),
                        sp.spGrip(SpecimenSubsystem.SpecimenGripState.GRIP_OPEN)
                )
        );
    }

    public static Action limePickSeqUpdated(double ExtDelay, double dt1, IntakeSubsystem intake, SpecimenSubsystem sp) {

        return new ParallelAction(
                intake.Gripper(IntakeSubsystem.IntakeGripperState.OPEN),
                intake.XExtension(IntakeSubsystem.XExtensionState.LL_EXT),
                intake.Shoulder(IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK),
                intake.Elbow(IntakeSubsystem.ElbowState.SAMPLE_PICK),
                intake.Wrist(IntakeSubsystem.WristState.LL_WRIST), //TODO LL WRIST UPDATE
                intake.Viper(IntakeSubsystem.ViperState.LL_VIPER),  //TODO LL VIPER UPDATE
                /** Intake Pick **/
                new SequentialAction(
                        new SleepAction(ExtDelay),
                        sp.spGrip(SpecimenSubsystem.SpecimenGripState.GRIP_OPEN),
                        intake.Shoulder(IntakeSubsystem.ShoulderState.AUTO_SAMPLE_PICK),
//                        intake.Elbow(IntakeSubsystem.ElbowState.SAMPLE_PICK),
                        new SleepAction(dt1),//0.1
                        intake.Gripper(IntakeSubsystem.IntakeGripperState.CLOSE),
                        new SleepAction(0.12) //0.2
                )
                /** Specimen Arm **/

        );
    }

    public static Action limePickSeqTele(double ExtDelay, double dt1, IntakeSubsystem intake, SpecimenSubsystem sp) {

        return new ParallelAction(
                intake.Gripper(IntakeSubsystem.IntakeGripperState.OPEN),
                intake.XExtension(IntakeSubsystem.XExtensionState.LL_EXT),
                intake.Shoulder(IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK),
                intake.Elbow(IntakeSubsystem.ElbowState.SAMPLE_PICK),
                intake.Wrist(IntakeSubsystem.WristState.LL_WRIST), //TODO LL WRIST UPDATE
                intake.Viper(IntakeSubsystem.ViperState.LL_VIPER),  //TODO LL VIPER UPDATE
                /** Intake Pick **/
                new SequentialAction(
                        new SleepAction(ExtDelay),
                        sp.spGrip(SpecimenSubsystem.SpecimenGripState.GRIP_OPEN),
                        intake.Shoulder(IntakeSubsystem.ShoulderState.AUTO_SAMPLE_PICK),
//                        intake.Elbow(IntakeSubsystem.ElbowState.SAMPLE_PICK),
                        new SleepAction(dt1),//0.1
                        intake.Gripper(IntakeSubsystem.IntakeGripperState.CLOSE),
                        new SleepAction(0.2), //0.2,
                        new InstantAction(() -> new ViperCommand(intake, IntakeSubsystem.ViperState.INIT)),
                        new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_DROP)),
                        new ParallelAction(
                                new InstantAction(() -> new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_DROP)),
                                new InstantAction(() -> new XExtensionCommand(intake, IntakeSubsystem.XExtensionState.HOME))
                        ),
//                        new SleepAction(0.25),
                        new InstantAction(() -> new WristCommand(intake, IntakeSubsystem.WristState.SAMPLE_DROP))

                        )
                /** Specimen Arm **/

        );
    }

    public static Action limeSamplePickSeq(double ExtDelay, double dt1, IntakeSubsystem intake, SpecimenSubsystem sp) {

        return new ParallelAction(
                intake.Gripper(IntakeSubsystem.IntakeGripperState.OPEN),
                intake.XExtension(IntakeSubsystem.XExtensionState.LL_EXT),
                intake.Shoulder(IntakeSubsystem.ShoulderState.LL_SHOULDER_PICK),
                intake.Elbow(IntakeSubsystem.ElbowState.LL_ELBOW_PREPICK),
                intake.Wrist(IntakeSubsystem.WristState.LL_WRIST), //TODO LL WRIST UPDATE
                intake.Viper(IntakeSubsystem.ViperState.LL_VIPER),  //TODO LL VIPER UPDATE
                /** Intake Pick **/
                new SequentialAction(
                        new SleepAction(ExtDelay),
                        new ParallelAction(
                        intake.Shoulder(IntakeSubsystem.ShoulderState.SAMPLE_PICK_TELE),
                        intake.Elbow(IntakeSubsystem.ElbowState.SAMPLE_PICK_TELE)
                        ),
                        new SleepAction(dt1),//0.1
                        intake.Gripper(IntakeSubsystem.IntakeGripperState.CLOSE),
                        new SleepAction(0.2) //0.2
                )
        );
    }

    //TODO FOR 2 + 5
    public static Action limeSamplePickFastSeq(double ExtDelay, double dt1, IntakeSubsystem intake, SpecimenSubsystem sp) {
        return new ParallelAction(
                intake.Gripper(IntakeSubsystem.IntakeGripperState.OPEN),
                intake.XExtension(IntakeSubsystem.XExtensionState.LL_EXT),
                intake.Shoulder(IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK),
                intake.Elbow(IntakeSubsystem.ElbowState.SAMPLE_PREPICK),
                intake.Wrist(IntakeSubsystem.WristState.LL_WRIST), //TODO LL WRIST UPDATE
                intake.Viper(IntakeSubsystem.ViperState.LL_VIPER),  //TODO LL VIPER UPDATE
                /** Intake Pick **/
                new SequentialAction(
                        new SleepAction(ExtDelay),
                        intake.Shoulder(IntakeSubsystem.ShoulderState.AUTO_SAMPLE_PICK),
                        intake.Elbow(IntakeSubsystem.ElbowState.SAMPLE_PICK),
                        new SleepAction(dt1),//0.1
                        intake.Gripper(IntakeSubsystem.IntakeGripperState.CLOSE),
                        new SleepAction(dt1 * 2) //0.2
                ),
                /** Specimen Arm **/
                new SequentialAction(
                        sp.spArm(SpecimenSubsystem.SpecimenArmState.SPECIMEN_DROP),
                        new SleepAction(0.2),
                        sp.spGrip(SpecimenSubsystem.SpecimenGripState.GRIP_OPEN)
                )
        );
    }


}

//     return new ParallelAction(
//        intake.Gripper(IntakeSubsystem.IntakeGripperState.OPEN),
//                intake.XExtension(IntakeSubsystem.XExtensionState.LL_EXT),
//                intake.Shoulder(IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK),
//                intake.Elbow(IntakeSubsystem.ElbowState.SAMPLE_PREPICK),
//                intake.Wrist(IntakeSubsystem.WristState.LL_WRIST), //TODO LL WRIST UPDATE
//                intake.Viper(IntakeSubsystem.ViperState.LL_VIPER),  //TODO LL VIPER UPDATE
/// ** Intake Pick **/
//                new SequentialAction(
//                        new SleepAction(ExtDelay),
//                        intake.Shoulder(IntakeSubsystem.ShoulderState.AUTO_SAMPLE_PICK),
//                        intake.Elbow(IntakeSubsystem.ElbowState.SAMPLE_PICK),
//                        new SleepAction(dt1),//0.1
//                        intake.Gripper(IntakeSubsystem.IntakeGripperState.CLOSE),
//                        new SleepAction(dt1*2) //0.2
//                        ),
//                                /** Specimen Arm **/
//                                new SequentialAction(
//        sp.spArm(SpecimenSubsystem.SpecimenArmState.SPECIMEN_DROP),
//                        new SleepAction(0.2),
//                        sp.spGrip(SpecimenSubsystem.SpecimenGripState.GRIP_OPEN)
//                )
//                        );
