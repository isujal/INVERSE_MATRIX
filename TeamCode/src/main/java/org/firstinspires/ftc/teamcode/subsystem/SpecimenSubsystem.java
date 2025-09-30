package org.firstinspires.ftc.teamcode.subsystem;

import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.InstantAction;

import org.firstinspires.ftc.teamcode.hardware.Globals;
import org.firstinspires.ftc.teamcode.hardware.RobotHardware;

public class SpecimenSubsystem {

    private RobotHardware robot;  // RobotHardware Object

    public SpecimenArmState armState = SpecimenArmState.INIT;
    public SpecimenWristState wristState = SpecimenWristState.INIT;
    public SpecimenGripState gripState = SpecimenGripState.GRIP_OPEN;

    public BucketState bucketState = BucketState.INIT;
    public BuckFlapState buckFlapState = BuckFlapState.OPEN;

    public enum SpecimenArmState {
        INIT,
        SPECIMEN_PICK,
        SPECIMEN_DROP,

        AUTO_SPECIMEN_PRE_DROP,
        AUTO_SPECIMEN_ARM_INIT,

        SPECIMEN_PRE_PICK,
        SPECIMEN_PRE_DROP,
        A_MINOR_SPECIMEN_PRE_DROP,

        SPECIMEN_AFTER_DROP,
    }

    public enum SpecimenWristState {
        INIT,
        SPECIMEN_PICK,
        SPECIMEN_DROP,

        SPECIMEN_PRE_PICK,
        SPECIMEN_AFTER_DROP,
    }

    public enum SpecimenGripState {
        GRIP_OPEN,
        A_GRIP_OPEN,
        GRIP_CLOSE,
        GRIP_OPEN_TELE,
    }

    public enum BucketState {
        INIT,
        TRANSFER,

        DROP,

        AUTO_DROP_SAFE,
        AUTO_DROP_XTRA_SAFE,
        AUTO_DROP_QUICK,

        AUTO_SAMPLE_TRANSFER,
    }

    public enum BuckFlapState {
        OPEN,
        CLOSE,
        SAFE,
    }

    public SpecimenSubsystem(RobotHardware robot) {
        this.robot = robot;
    }

    public void updateState(SpecimenArmState state) {
        this.armState = state;
        double currentArmPosition = Globals.specimenArmInit;
        switch (state) {
            case INIT:
                currentArmPosition = Globals.specimenArmInit;
                break;
            case SPECIMEN_PICK:
                currentArmPosition = Globals.specimenArmPick;
                break;
            case SPECIMEN_DROP:
                currentArmPosition = Globals.specimenArmDrop;
                break;
            case SPECIMEN_PRE_PICK:
                currentArmPosition = Globals.specimenArmPrePick;
                break;
            case SPECIMEN_PRE_DROP:
                currentArmPosition = Globals.specimenArmPreDrop;
                break;
            case A_MINOR_SPECIMEN_PRE_DROP:
                currentArmPosition= Globals.A_Minor_SpecimenArmPreDrop;
                break;
            case SPECIMEN_AFTER_DROP:
                currentArmPosition = Globals.specimenArmAfterDrop;
                break;
            case AUTO_SPECIMEN_PRE_DROP:
                currentArmPosition = Globals.autoSpecimenArmPreDrop;
                break;
            case AUTO_SPECIMEN_ARM_INIT:
                currentArmPosition = Globals.autoSpecimenArmInit;
                break;

        }
        setSpecimenArm(currentArmPosition);
    }

    public void updateState(SpecimenWristState state) {
        this.wristState = state;
        double currentWristPosition = Globals.specimenWristInit;
        switch (state) {
            case INIT:
                currentWristPosition = Globals.specimenWristInit;
                break;
            case SPECIMEN_PICK:
                currentWristPosition = Globals.specimenWristPick;
                break;
            case SPECIMEN_DROP:
                currentWristPosition = Globals.specimenWristDrop;
                break;
            case SPECIMEN_PRE_PICK:
                currentWristPosition = Globals.specimenWristPrePick;
                break;
            case SPECIMEN_AFTER_DROP:
                currentWristPosition = Globals.specimenWristAfterDrop;
                break;
        }
        setSpecimenWrist(currentWristPosition);
    }

    public void updateState(SpecimenGripState state) {
        this.gripState = state;
        double currentGripPosition = Globals.specimenGripperOpen;
        switch (state) {
            case GRIP_OPEN:
                currentGripPosition = Globals.specimenGripperOpen;
                break;
            case A_GRIP_OPEN:
                currentGripPosition= Globals.AspecimenGripperOpen;
                break;
            case GRIP_CLOSE:
                currentGripPosition = Globals.specimenGripperClose;
                break;
            case GRIP_OPEN_TELE:
                currentGripPosition = Globals.specimenGripperOpenTel;
                break;
        }
        setSpecimenGrip(currentGripPosition);
    }

    public void updateState(BucketState state) {
        this.bucketState = state;
        double currentBucketPos = Globals.bucketInit;
        switch (state) {
            case INIT:
                currentBucketPos = Globals.bucketInit;
                break;
            case TRANSFER:
                currentBucketPos = Globals.bucketTransfer;
                break;
            case DROP:
                currentBucketPos = Globals.bucketDrop;
                break;
            case AUTO_DROP_SAFE:
                currentBucketPos = Globals.autoBucketDropSafe;  //TODO USED IN SAMPLE AUTO 1+6 AND 1+7
                break;
            case AUTO_DROP_XTRA_SAFE:
                currentBucketPos = Globals.autoBucketDropXtraSafe;  //TODO USED IN SAMPLE AUTO 1+6 AND 1+7
                break;
            case AUTO_SAMPLE_TRANSFER:
                currentBucketPos = Globals.autoBucketSampleTransfer;
                break;
            case AUTO_DROP_QUICK:
                currentBucketPos = Globals.autoBucketQuick;  //TODO USED IN SAMPLE AUTO 1+6 AND 1+7
                break;
        }
        setBucketPos(currentBucketPos);
    }

    public void updateState(BuckFlapState state) {
        this.buckFlapState = state;
        double currentBuckFlap = Globals.bucketInit;
        switch (state) {
            case OPEN:
                currentBuckFlap = Globals.bucketFlapOpen;
                break;
            case CLOSE:
                currentBuckFlap = Globals.bucketFlapClose;
                break;
            case SAFE:
                currentBuckFlap = Globals.bucketFlapSafe;
                break;
        }
        setBuckFlapPos(currentBuckFlap);
    }


    public void setSpecimenArm(double pos) {
        robot.specimenLeftArm.setPosition(pos);
        robot.specimenRightArm.setPosition(pos);
    }

    public void setSpecimenWrist(double pos) {
        robot.specimenWrist.setPosition(pos);
    }

    public void setSpecimenGrip(double pos) {
        robot.specimenGripper.setPosition(pos);
    }

    public void setBucketPos(double pos) {
        robot.bucket.setPosition(pos);
    }

    public void setBuckFlapPos(double pos) {
        robot.bucketFlap.setPosition(pos);
    }

    public Action spArm(SpecimenSubsystem.SpecimenArmState state) {
        return new InstantAction(() -> updateState(state));
    }

    public Action spWrist(SpecimenSubsystem.SpecimenWristState state) {
        return new InstantAction(() -> updateState(state));
    }

    public Action spGrip(SpecimenSubsystem.SpecimenGripState state) {
        return new InstantAction(() -> updateState(state));
    }
}
