package org.firstinspires.ftc.teamcode.Sequences.Sample;

import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.InstantAction;
import com.acmerobotics.roadrunner.ParallelAction;
import com.acmerobotics.roadrunner.SequentialAction;
import com.acmerobotics.roadrunner.SleepAction;
import com.acmerobotics.roadrunner.ftc.Actions;
import com.qualcomm.robotcore.robot.Robot;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.teamcode.hardware.Globals;
import org.firstinspires.ftc.teamcode.hardware.RobotHardware;
import org.firstinspires.ftc.teamcode.instantcommands.ElbowCommand;
import org.firstinspires.ftc.teamcode.instantcommands.IntakeGripperCommand;
import org.firstinspires.ftc.teamcode.instantcommands.ShoulderCommand;
import org.firstinspires.ftc.teamcode.subsystem.IntakeSubsystem;

public class TeleSamplePickSeq {

    public TeleSamplePickSeq(IntakeSubsystem intake) {
        Actions.runBlocking(
                new SequentialAction(
                        new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN)),
                        new InstantAction(() -> new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_PICK)),
                        new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PICK)),
                        new SleepAction(0.2),
                        new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.CLOSE)),
                        new SleepAction(0.3),//0.25 CB
                        new InstantAction(() -> new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_PREPICK)), //SAMPLE_PICK
                        new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK))


                ));
    }

    public static Action PickSequence(IntakeSubsystem intake, String currentPose) {
        //add vertical and horizontal
       return new SequentialAction(
               new ParallelAction(
                new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN)),
                new InstantAction(() -> new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_PICK_TELE)),
                new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PICK_TELE))//SAMPLEPICK
               ),
                new SleepAction(0.15),
                new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.CLOSE)),
                new SleepAction(0.2),//0.25 CB
               new ParallelAction(
                new InstantAction(() -> new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_PREPICK)), //SAMPLE_PICK
                new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK))
               )
        );
    }


//    public static Action PickSequence(IntakeSubsystem intake, RobotHardware robot) {
//        //add vertical and horizontal
//       return new SequentialAction(
//               new ParallelAction(
//                new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN)),
//                new InstantAction(() -> new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_PICK_TELE)),
//                new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PICK))
//               ),
//                new SleepAction(0.15),
//                new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.CLOSE)),
//                new SleepAction(0.2),//0.25 CB
//               new ParallelAction(
//                new InstantAction(() -> new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_PREPICK)), //SAMPLE_PICK
//                new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK))
//               ),
//               new InstantAction(() -> {
//                   if(robot.colorSensor.getDistance(DistanceUnit.MM)<15){
//                       Globals.colorTransferFlag = true;
//                   }
//                   else{
//                       new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN);
//                       Globals.colorTransferFlag = false;
//                   }
//               })
//        );
//    }


}
