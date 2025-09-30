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

public class ASamplePickSeq {
    public ASamplePickSeq(IntakeSubsystem intake,double t) {
        Actions.runBlocking(new SequentialAction(
                intake.Elbow(IntakeSubsystem.ElbowState.SAMPLE_PICK),
                intake.Shoulder(IntakeSubsystem.ShoulderState.AUTO_SAMPLE_PICK),// PICK
                new SleepAction(t),
                intake.Gripper(IntakeSubsystem.IntakeGripperState.CLOSE)
        ));
    }

}
