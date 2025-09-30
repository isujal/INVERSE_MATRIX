package org.firstinspires.ftc.teamcode.Sequences2.AutoSeq;

import com.acmerobotics.roadrunner.InstantAction;
import com.acmerobotics.roadrunner.ParallelAction;
import com.acmerobotics.roadrunner.SequentialAction;
import com.acmerobotics.roadrunner.SleepAction;
import com.acmerobotics.roadrunner.ftc.Actions;

import org.firstinspires.ftc.teamcode.hardware.RobotHardware;
import org.firstinspires.ftc.teamcode.instantcommands.BucketCommand;
import org.firstinspires.ftc.teamcode.instantcommands.BucketFlapCommand;
import org.firstinspires.ftc.teamcode.instantcommands.ElevatorCommand;
import org.firstinspires.ftc.teamcode.subsystem.ElevatorSubsystem;
import org.firstinspires.ftc.teamcode.subsystem.IntakeSubsystem;
import org.firstinspires.ftc.teamcode.subsystem.SpecimenSubsystem;

public class ASample_Score_PickP {

    public ASample_Score_PickP(IntakeSubsystem in, ElevatorSubsystem el, SpecimenSubsystem sp, double dt1, double dt15, String st) {
        if (st == "PRELOAD_FIRST") {
            Actions.runBlocking(
                    new ParallelAction(
                            in.Gripper(IntakeSubsystem.IntakeGripperState.OPEN),
                            new InstantAction(() -> new BucketCommand(sp, SpecimenSubsystem.BucketState.AUTO_DROP_XTRA_SAFE)),
                            new InstantAction(() -> new BucketFlapCommand(sp, SpecimenSubsystem.BuckFlapState.SAFE)),
                            new InstantAction(() -> new BucketCommand(sp, SpecimenSubsystem.BucketState.AUTO_DROP_QUICK)),//0.82
                            in.Shoulder(IntakeSubsystem.ShoulderState.A_B1_SAMPLE_PICK),//
                            in.Elbow(IntakeSubsystem.ElbowState.A_B1_SAMPLE_PICK),
                            /** DROPPING **/
                            new SequentialAction(
                                    new SleepAction(0.1),//0.1Best and safe//0.05 Fast
                                    new InstantAction(() -> new BucketFlapCommand(sp, SpecimenSubsystem.BuckFlapState.OPEN)),
                                    new InstantAction(() -> new BucketCommand(sp, SpecimenSubsystem.BucketState.INIT)),//AUTO_SAMPLE_TRANSFER
                                    new InstantAction(() -> new ElevatorCommand(el, ElevatorSubsystem.ElevatorState.HOME))
                            ),
                            /** PICKING **/
                            new SequentialAction(
//                                    in.Shoulder(IntakeSubsystem.ShoulderState.SAMPLE_PICK),
                                    new SleepAction(dt1),//0.1
                                    in.Gripper(IntakeSubsystem.IntakeGripperState.CLOSE),
                                    new SleepAction(dt15),//0.3
                                    in.Shoulder(IntakeSubsystem.ShoulderState.SAMPLE_DROP),
                                    in.Elbow(IntakeSubsystem.ElbowState.SAMPLE_DROP),
                                    in.XExtension(IntakeSubsystem.XExtensionState.HOME),
                                    in.Wrist(IntakeSubsystem.WristState.SAMPLE_DROP),
                                    in.Viper(IntakeSubsystem.ViperState.INIT)

                            )
                    )
            );
        } if (st == "SECOND") {
            Actions.runBlocking(
                    new ParallelAction(
                            in.Gripper(IntakeSubsystem.IntakeGripperState.OPEN),
                            new InstantAction(() -> new BucketCommand(sp, SpecimenSubsystem.BucketState.AUTO_DROP_XTRA_SAFE)),
                            new InstantAction(() -> new BucketFlapCommand(sp, SpecimenSubsystem.BuckFlapState.SAFE)),
                            new InstantAction(() -> new BucketCommand(sp, SpecimenSubsystem.BucketState.AUTO_DROP_QUICK)),//0.82
                            in.Shoulder(IntakeSubsystem.ShoulderState.SAMPLE_PICK),
                            in.Elbow(IntakeSubsystem.ElbowState.SAMPLE_PICK),
                            /** DROPPING **/
                            new SequentialAction(
                                    new SleepAction(0.1),//0.1Best and safe//0.05 Fast
                                    new InstantAction(() -> new BucketFlapCommand(sp, SpecimenSubsystem.BuckFlapState.OPEN)),
                                    new InstantAction(() -> new BucketCommand(sp, SpecimenSubsystem.BucketState.INIT)),//AUTO_SAMPLE_TRANSFER
                                    new InstantAction(() -> new ElevatorCommand(el, ElevatorSubsystem.ElevatorState.HOME))
                            ),
                            /** PICKING **/
                            new SequentialAction(
//                                    in.Shoulder(IntakeSubsystem.ShoulderState.SAMPLE_PICK),
                                    new SleepAction(dt1),//0.1
                                    in.Gripper(IntakeSubsystem.IntakeGripperState.CLOSE),
                                    new SleepAction(dt15),//0.3
                                    in.Shoulder(IntakeSubsystem.ShoulderState.SAMPLE_DROP),
                                    in.Elbow(IntakeSubsystem.ElbowState.SAMPLE_DROP),
                                    in.XExtension(IntakeSubsystem.XExtensionState.HOME),
                                    in.Wrist(IntakeSubsystem.WristState.SAMPLE_DROP),
                                    in.Viper(IntakeSubsystem.ViperState.INIT)

                            )
                    )
            );
        }
        if (st == "THIRD_SEQ") {
            Actions.runBlocking(
                    new ParallelAction(
                            in.Gripper(IntakeSubsystem.IntakeGripperState.OPEN),
                            new InstantAction(() -> new BucketCommand(sp, SpecimenSubsystem.BucketState.AUTO_DROP_XTRA_SAFE)),
                            new InstantAction(() -> new BucketFlapCommand(sp, SpecimenSubsystem.BuckFlapState.SAFE)),
                            new InstantAction(() -> new BucketCommand(sp, SpecimenSubsystem.BucketState.AUTO_DROP_QUICK)),//0.82
                            in.Shoulder(IntakeSubsystem.ShoulderState.A_B3_SAMPLE_PICK),
                            in.Elbow(IntakeSubsystem.ElbowState.A_B3_SAMPLE_PICK),
                            /** DROPPING **/
                            new SequentialAction(
                                    new SleepAction(0.1),//0.1Best and safe//0.05 Fast
                                    new InstantAction(() -> new BucketFlapCommand(sp, SpecimenSubsystem.BuckFlapState.OPEN)),
                                    new InstantAction(() -> new BucketCommand(sp, SpecimenSubsystem.BucketState.INIT)),//AUTO_SAMPLE_TRANSFER
                                    new InstantAction(() -> new ElevatorCommand(el, ElevatorSubsystem.ElevatorState.HOME))
                            ),
                            /** PICKING **/
                            new SequentialAction(
//                                    in.Shoulder(IntakeSubsystem.ShoulderState.SAMPLE_PICK),
                                    new SleepAction(dt1),//0.1
                                    in.Gripper(IntakeSubsystem.IntakeGripperState.CLOSE),
                                    new SleepAction(dt15),//0.3
                                    in.Shoulder(IntakeSubsystem.ShoulderState.SAMPLE_DROP),
                                    in.Elbow(IntakeSubsystem.ElbowState.SAMPLE_DROP),
                                    in.XExtension(IntakeSubsystem.XExtensionState.HOME),
                                    in.Wrist(IntakeSubsystem.WristState.SAMPLE_DROP),
                                    in.Viper(IntakeSubsystem.ViperState.INIT)

                            )
                    )
            );
        }
        if(st=="THIRD"){
            Actions.runBlocking(new SequentialAction(
//                    new InstantAction(() -> new BucketCommand(sp, SpecimenSubsystem.BucketState.AUTO_DROP_XTRA_SAFE)),
                    new InstantAction(() -> new BucketFlapCommand(sp, SpecimenSubsystem.BuckFlapState.SAFE)),
                    new InstantAction(() -> new BucketCommand(sp, SpecimenSubsystem.BucketState.AUTO_DROP_QUICK)),
                    /** DROPPING **/
                            new SleepAction(0.1),//0.1BEST//0.05 Fast
                            new InstantAction(() -> new BucketFlapCommand(sp, SpecimenSubsystem.BuckFlapState.OPEN)),
                            new InstantAction(() -> new BucketCommand(sp, SpecimenSubsystem.BucketState.AUTO_SAMPLE_TRANSFER))

            ));
        }

    }
 public ASample_Score_PickP(IntakeSubsystem in, ElevatorSubsystem el, SpecimenSubsystem sp, IntakeSubsystem.ShoulderState shState, IntakeSubsystem.ElbowState elbState, double dt1, double dt15, String st) {
        if (st == "ALL") {
            Actions.runBlocking(
                    new ParallelAction(
                            in.Gripper(IntakeSubsystem.IntakeGripperState.OPEN),
                            new InstantAction(() -> new BucketCommand(sp, SpecimenSubsystem.BucketState.AUTO_DROP_XTRA_SAFE)),
                            new InstantAction(() -> new BucketFlapCommand(sp, SpecimenSubsystem.BuckFlapState.SAFE)),
                            new InstantAction(() -> new BucketCommand(sp, SpecimenSubsystem.BucketState.AUTO_DROP_QUICK)),//0.82
                            in.Shoulder(shState),
                            in.Elbow(elbState),
                            /** DROPPING **/
                            new SequentialAction(
                                    new SleepAction(0.1),//0.1Best and safe//0.05 Fast
                                    new InstantAction(() -> new BucketFlapCommand(sp, SpecimenSubsystem.BuckFlapState.OPEN)),
                                    new InstantAction(() -> new BucketCommand(sp, SpecimenSubsystem.BucketState.INIT)),//AUTO_SAMPLE_TRANSFER
                                    new InstantAction(() -> new ElevatorCommand(el, ElevatorSubsystem.ElevatorState.HOME))
                            ),
                            /** PICKING **/
                            new SequentialAction(
//                                    in.Shoulder(IntakeSubsystem.ShoulderState.SAMPLE_PICK),
                                    new SleepAction(dt1),//0.1
                                    in.Gripper(IntakeSubsystem.IntakeGripperState.CLOSE),
                                    new SleepAction(dt15),//0.3
                                    in.Shoulder(IntakeSubsystem.ShoulderState.SAMPLE_DROP),
                                    in.Elbow(IntakeSubsystem.ElbowState.SAMPLE_DROP),
                                    in.XExtension(IntakeSubsystem.XExtensionState.HOME),
                                    in.Wrist(IntakeSubsystem.WristState.SAMPLE_DROP),
                                    in.Viper(IntakeSubsystem.ViperState.INIT)

                            )
                    )
            );
        }
        if(st=="THIRD"){
            Actions.runBlocking(new SequentialAction(
//                    new InstantAction(() -> new BucketCommand(sp, SpecimenSubsystem.BucketState.AUTO_DROP_XTRA_SAFE)),
                    new InstantAction(() -> new BucketFlapCommand(sp, SpecimenSubsystem.BuckFlapState.SAFE)),
                    new InstantAction(() -> new BucketCommand(sp, SpecimenSubsystem.BucketState.AUTO_DROP_QUICK)),
                    /** DROPPING **/
                            new SleepAction(0.1),//0.1BEST//0.05 Fast
                            new InstantAction(() -> new BucketFlapCommand(sp, SpecimenSubsystem.BuckFlapState.OPEN)),
                            new InstantAction(() -> new BucketCommand(sp, SpecimenSubsystem.BucketState.AUTO_SAMPLE_TRANSFER))

            ));
        }

    }


}

//  Actions.runBlocking(
//                    new ParallelAction(
//        in.XExtension(IntakeSubsystem.XExtensionState.HIGH),
//                            in.Gripper(IntakeSubsystem.IntakeGripperState.OPEN),
//                            new InstantAction(() -> new BucketCommand(sp, SpecimenSubsystem.BucketState.AUTO_DROP_XTRA_SAFE)),
//        new InstantAction(() -> new BucketFlapCommand(sp, SpecimenSubsystem.BuckFlapState.SAFE)),
//        new InstantAction(() -> rb.bucket.setPosition(0.82)),
//        in.Shoulder(IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK),
//                            in.Elbow(IntakeSubsystem.ElbowState.SAMPLE_PICK),
///** DROPPING **/
//                            new SequentialAction(
//                                    new SleepAction(0.05),//0.1Best and safe//0.05 Fast
//                                    new InstantAction(() -> new BucketFlapCommand(sp, SpecimenSubsystem.BuckFlapState.OPEN)),
//        new InstantAction(() -> new BucketCommand(sp, SpecimenSubsystem.BucketState.INIT)),//AUTO_SAMPLE_TRANSFER
//        new InstantAction(() -> new ElevatorCommand(el, ElevatorSubsystem.ElevatorState.HOME))
//        ),
//        /** PICKING **/
//        new SequentialAction(
//        in.Shoulder(IntakeSubsystem.ShoulderState.SAMPLE_PICK),
//                                    new SleepAction(dt1),//0.1
//                                    in.Gripper(IntakeSubsystem.IntakeGripperState.CLOSE),
//                                    new SleepAction(dt15),//0.15
//                                    in.Shoulder(IntakeSubsystem.ShoulderState.SAMPLE_DROP),
//                                    in.Elbow(IntakeSubsystem.ElbowState.SAMPLE_DROP),
//                                    in.XExtension(IntakeSubsystem.XExtensionState.HOME),
//                                    new SleepAction(dt2),//0.15
//                                    in.Wrist(IntakeSubsystem.WristState.SAMPLE_DROP),
//                                    in.Viper(IntakeSubsystem.ViperState.INIT)
//                            )
//                                    )
//                                    );
