package org.firstinspires.ftc.teamcode.subsystem;

import androidx.annotation.NonNull;

import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.InstantAction;
import com.qualcomm.robotcore.hardware.DcMotor;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.VisionUtils.LimeLightUtils;
import org.firstinspires.ftc.teamcode.hardware.Globals;
import org.firstinspires.ftc.teamcode.hardware.RobotHardware;

public class IntakeSubsystem {

    private static RobotHardware robot;  // RobotHardware Object

    // Definition: Initial 6
    public ShoulderState shoulderState = ShoulderState.INIT;
    public ViperState viperState = ViperState.INIT;
    public ElbowState elbowState = ElbowState.INIT;
    public WristState wristState = WristState.INIT;
    public IntakeGripperState gripperState = IntakeGripperState.OPEN;

    public XExtensionState xextensionState = XExtensionState.INIT;
    public static double pos;


    public enum ShoulderState {
        INIT,
        LL_SHOULDER_PICK,
        LL_SHOULDER_PRE_PICK,
        SAMPLE_PICK,
        SAMPLE_PICK_TELE,
        SAMPLE_LIME_PICK,
        GRIP_MODE,
        GRIP_MODE_PICK,

        SAMPLE_DROP,
        SAMPLE_PRE_PICK,
        SAMPLE_PRE_DROP,

        AUTO_SAMPLE_PICK,
        AUTO_3RD_SAMPLE,
        AUTO_1ST_SAMPLE,

        A_B1_SAMPLE_PREPICK,
        A_B1_SAMPLE_PICK,
        A_B3_SAMPLE_PREPICK,
        A_B3_SAMPLE_PICK,

        SAMPLE_MOD_INIT,

        //AUTO TRANSFER SAMPLE NEW
        AUTO_SAMPLE_TRANSFER,


    }

    public enum ViperState {
        LL_VIPER,
        INIT,                  //CENTER
        OBSERVATION_ZONE,      //RIGHT
        NET_ZONE,              //LEFT
        AUTOB1VIPER,
        AUTOB2VIPER,
        AUTOB3VIPER

    }

    public enum ElbowState {
        INIT,
        LL_ELBOW_PICK,
        LL_ELBOW_PREPICK,
        SAMPLE_PREPICK,
        SAMPLE_PICK,
        SAMPLE_PICK_TELE,
        SAMPLE_AFTER_PICK,
        SAMPLE_DROP,
        GRIP_MODE,
        AUTO_SAMPLE_PICK,
        AUTO_3RD_SAMPLE,
        AUTO_1ST_SAMPLE,
        //BUCKET
        AUTO_B3RD_SAMPLE,

        A_B1_SAMPLE_PREPICK,
        A_B1_SAMPLE_PICK,

        A_B3_SAMPLE_PREPICK,
        A_B3_SAMPLE_PICK,

        SAMPLE_MOD_INIT,

        //AUTO SAMPLE
        AUTO_SAMPLE_TRANSFER,

    }

    public enum WristState {
        LL_WRIST,
        INIT,
        SAMPLE_PICK,
        SAMPLE_DROP,

        GRIP_MODE,

        LEFT_DIAGONAL,
        VERTICAL,
        AUTO_1ST_SAMPLE,

        //BUCKET
        A_B1_SAMPLE_PREPICK,
        A_B3_SAMPLE_PICK,

    }


    public enum IntakeGripperState {
        CLOSE,
        OPEN,
        OPEN_SAFE
    }

    public enum XExtensionState {
        LL_EXT,
        INIT,
        HOME,
        LOW,
        MID,
        SAFE_HIGH,
        HIGH,
        EXTREME,

        //AUTO
//        A_1SAMPLE_BUCK,
        AUTO_SAMPLE_TRANSFER,
    }

    // Constructor
    public IntakeSubsystem(RobotHardware robot) {
        this.robot = robot;
    }

    // Update Enums
    public void updateState(@NonNull ShoulderState state) {
        this.shoulderState = state;
        switch (state) {
            case INIT:
                setShoulder(Globals.shoulderInit);
                break;
            case LL_SHOULDER_PICK:
                setShoulder(Globals.LLshoulderPick);
                break;
            case LL_SHOULDER_PRE_PICK:
                setShoulder(Globals.LLshoulderPrePick);
                break;
            case SAMPLE_PICK:
                setShoulder(Globals.shoulderSamplePick);
                break;
            case SAMPLE_PICK_TELE:
                setShoulder(Globals.shoulderSamplePickTele);
                break;
            case SAMPLE_LIME_PICK:
                setShoulder(Globals.shoulderSamplePick);
                break;
            case SAMPLE_DROP:
                setShoulder(Globals.shoulderSampleDrop);
                break;
            case SAMPLE_PRE_PICK:
                setShoulder(Globals.shoulderSamplePrePick);
                break;
            case SAMPLE_PRE_DROP:
                setShoulder(Globals.shoulderSamplePreDrop);
                break;
            case GRIP_MODE:
                setShoulder(Globals.shoulderGripMode);
                break;
            case GRIP_MODE_PICK:
                setShoulder(Globals.shoulderGripModePick);
                break;
            case AUTO_SAMPLE_PICK:
                setShoulder(Globals.autoShoulderPick);
                break;
            case AUTO_3RD_SAMPLE:
                setShoulder(Globals.autoShoulder3sample);
                break;
            case AUTO_1ST_SAMPLE:
                setShoulder(Globals.autoShoulder1Sample);
                break;
            case SAMPLE_MOD_INIT:
                setShoulder(Globals.shoudlerSampleModInit);
                break;
            case AUTO_SAMPLE_TRANSFER:
                setShoulder(Globals.autoShoudlerSampleTransfer);
                break;


            case A_B1_SAMPLE_PREPICK:
                setShoulder(Globals.autoB1ShoulderPrePick);
                break;
            case A_B1_SAMPLE_PICK:
                setShoulder(Globals.autoB1ShoulderPick);
                break;
            case A_B3_SAMPLE_PREPICK:
                setShoulder(Globals.autoB3ShoulderPrePick);
                break;
            case A_B3_SAMPLE_PICK:
                setShoulder(Globals.autoB3ShoulderPick);
                break;

        }

    }


    public void updateState(@NonNull ViperState state) {
        this.viperState = state;
        double currentViperState = Globals.viperInit;
        switch (state) {
            case LL_VIPER:
                currentViperState = LimeLightUtils.viper_target;
                break;
            case INIT:
                currentViperState = Globals.viperInit;
                break;
            case OBSERVATION_ZONE:
                currentViperState = Globals.viperRight;
                break;
            case NET_ZONE:
                currentViperState = Globals.viperLeft;
                break;
            case AUTOB1VIPER:
                currentViperState = Globals.autoB1Viper;
                break;
            case AUTOB3VIPER:
                currentViperState = Globals.autoB3Viper;
        }
//        if(currentViperState < LEFTvALUE   ||currentViperState > RIGHTvALU){
//            setViper(currentViperState);
//        }
//        else {
//            setViper(Globals.viperInit);
//        }
        setViper(currentViperState);

    }

    public void updateState(@NonNull ElbowState state) {
        this.elbowState = state;
        switch (state) {
            case INIT:
                setElbow(Globals.elbowInit);
                break;
            case LL_ELBOW_PICK:
                setElbow(Globals.LLelbowPick);
                break;
            case LL_ELBOW_PREPICK:
                setElbow(Globals.LLelbowPrePick);
                break;
            case SAMPLE_PREPICK:
                setElbow(Globals.elbowSamplePrePick);
                break;
            case SAMPLE_PICK:
                setElbow(Globals.elbowSamplePick);
                break;
            case SAMPLE_PICK_TELE:
                setElbow(Globals.elbowSamplePickTele);
                break;
            case SAMPLE_DROP:
                setElbow(Globals.elbowSampleDrop);
                break;
            case GRIP_MODE: //TODO AFTER DROP 
                setElbow(Globals.elbowGripMode);
                break;
            case SAMPLE_AFTER_PICK:
                setElbow(Globals.elbowSampleAfterPick);
                break;
            case AUTO_SAMPLE_PICK:
                setElbow(Globals.autoElbowSamplePick);
                break;
            case AUTO_3RD_SAMPLE:
                setElbow(Globals.autoElbow3sample);
                break;
            case AUTO_1ST_SAMPLE:
                setElbow(Globals.autoElbow1Sample);
                break;
            case SAMPLE_MOD_INIT:
                setElbow(Globals.elbowModInit);
                break;
            case AUTO_SAMPLE_TRANSFER:
                setElbow(Globals.autoElbowSampleTransfer);
                break;
            //BUCKET
            case A_B1_SAMPLE_PREPICK:
                setElbow(Globals.autoB1ElbowPrePick);
                break;
            case A_B1_SAMPLE_PICK:
                setElbow(Globals.autoB1ElbowPick);
                break;
            case A_B3_SAMPLE_PREPICK:
                setElbow(Globals.autoB3ElbowPrePick);
                break;
            case A_B3_SAMPLE_PICK:
                setElbow(Globals.autoB3ElbowPick);
                break;
        }

    }

    public void updateState(@NonNull WristState state) {
        this.wristState = state;
        double currentWristState = Globals.sampleWristInit;
        switch (state) {
            case LL_WRIST:
                currentWristState = LimeLightUtils.wrist_target;
                break;
            case INIT:
                currentWristState = Globals.sampleWristInit;
                break;
            case SAMPLE_PICK:
                currentWristState = Globals.WristSamplePick;
                break;
            case SAMPLE_DROP:
                currentWristState = Globals.WristSampleDrop;
                break;
            case LEFT_DIAGONAL:
                currentWristState = Globals.WristSampleLeftDiagonal;
                break;
            case VERTICAL:
                currentWristState = Globals.sampleWristVertical;
                break;
            case GRIP_MODE:
                currentWristState = Globals.sampleWristHorizontal;
                break;
            case AUTO_1ST_SAMPLE:
                currentWristState = Globals.autoWrist1Sample;
                break;
            //TODO BUCKET
            case A_B1_SAMPLE_PREPICK:
                currentWristState = Globals.autoB1Wrist;
                break;
            case A_B3_SAMPLE_PICK:
                currentWristState = Globals.autoB3Wrist;
                break;

        }
        setWrist(currentWristState);
    }

    public void updateState(@NonNull IntakeGripperState state) {
        this.gripperState = state;
        double currentGripperState = Globals.INTAKE_OPEN;  // default to off state
        switch (state) {
            case CLOSE:
                currentGripperState = Globals.INTAKE_CLOSE;  // set to on state
                break;
            case OPEN:
                currentGripperState = Globals.INTAKE_OPEN; // set to off state
                break;
            case OPEN_SAFE:
                currentGripperState = Globals.INTAKE_OPEN_SAFE; // set to release state
                break;

        }
        setIntakeRoller(currentGripperState);
    }

    public void updateState(@NonNull XExtensionState state) {
        this.xextensionState = state;
        int currentTraget = Globals.xExtensionHome;
        switch (state) {
            case LL_EXT:
                currentTraget = LimeLightUtils.ext_target;
                break;
            case INIT:
                currentTraget = Globals.xExtensionHome;
                break;
            case HOME:
                currentTraget = Globals.xExtensionHome;
                break;
            case MID:
                currentTraget = Globals.xExtensionMid;
                break;
            case LOW:
                currentTraget = Globals.xExtensionLow;
                break;
            case HIGH:
                currentTraget = Globals.xExtensionHigh;
                break;
            case EXTREME:
                currentTraget = Globals.xExtensionExtreme;
                break;
            case AUTO_SAMPLE_TRANSFER:
                currentTraget = Globals.autoXTensionTransfer;
                break;

        }
        if (state == XExtensionState.LL_EXT) {
            extendXExtensionVelocity(currentTraget, Globals.xVelocity);
        } else {
            extendXExtension(currentTraget, 1);
        }
    }

    public void updateState(@NonNull XExtensionState state, double power) {
        this.xextensionState = state;
        int currentTraget = Globals.xExtensionHome;
        switch (state) {
            case INIT:
                currentTraget = Globals.xExtensionHome;
                break;
            case HOME:
                currentTraget = Globals.xExtensionHome;
                break;
            case MID:
                currentTraget = Globals.xExtensionMid;
                break;
            case LOW:
                currentTraget = Globals.xExtensionLow;
                break;
            case SAFE_HIGH:
                currentTraget = Globals.xExtensionSafeHigh;
                break;
            case HIGH:
                currentTraget = Globals.xExtensionHigh;
                break;
        }
        extendXExtension(currentTraget, power);
    }


    public void setViper(double pos) {
        robot.viper.setPosition(pos);
    }

    public void setViperDeg(double angle) {
        pos = Globals.viperInit + (angle / 90) * (Globals.viperInit - 0.2839);
//        pos = Range.clip(pos, 0.4106, 0.7139); //0.4106
//        pos = Range.clip(pos, 0.47, 0.68); //0.4106
        robot.viper.setPosition(pos);
    }

    public void setWristWithViper(double wrist, double angle) {
        double pos = wrist + (angle / 90 * (Globals.horizontal - Globals.vertical));
        robot.wrist.setPosition(pos);
    }

    //TODO ONLY FOR LL WITH OC
    public void setWristDegreesNew(double wrist_angle, double yaw_angle) {

        double wrist0 = 0.799;
        double wrist180 = 0.23;
        double target = -yaw_angle + wrist_angle;
        target = target > 180 ? target - 180 : target;
        double pos = wrist0 + target / 180 * (wrist180 - wrist0);

        if (pos < 0) pos = pos + 1;
        if (pos > 1) pos = pos - 1;

        robot.wrist.setPosition(pos);
    }

    public void setShoulder(double leftPos) {
        robot.intakeShoulder.setPosition(leftPos);
    }

    public void setElbow(double pos) {
        robot.elbow.setPosition(pos);
    }

    public void setWrist(double pos) {
        robot.wrist.setPosition(pos);
    }

    public void setIntakeRoller(double power) {
        robot.intakeRoller.setPosition(power);
    }

    public static void extendXExtension(int pos, double pow) {
        robot.xExtension.setTargetPosition(pos);
        robot.xExtension.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        robot.xExtension.setPower(pow);

//        robot.xExtension.setTargetPositionTolerance(10);
    }

    public static void extendXExtensionVelocity(int pos, double vel) {
        robot.xExtension.setTargetPosition(pos);
        robot.xExtension.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        robot.xExtension.setVelocity(vel);

//        robot.xExtension.setTargetPositionTolerance(10);
    }

    public void extendXtend(int pos, double pow) {
        robot.xExtension.setTargetPosition(pos);
        robot.xExtension.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        robot.xExtension.setPower(pow);
    }


    public void extendXExtensionInch(double inch, double pow) {
        int pos = (int) (inch * 1035 / 15);
        robot.xExtension.setTargetPosition(pos);
        robot.xExtension.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        robot.xExtension.setPower(pow);

//        robot.xExtension.setTargetPositionTolerance(10); //TODO WORLDS TRY REMOVE THIS LL
    }

    public void extendXExtensionInchVelocity(double inch, double velo) {
        int pos = (int) (inch * 1035 / 15);
//        int pos = (int) (inch * 1035 / 18) + robot.xExtension.getCurrentPosition(); //18 is distance need to be travlled
//        pos = Range.clip(pos, 0, 1050);// cap  actual xtension limit 850
        robot.xExtension.setTargetPosition(pos);
        robot.xExtension.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        robot.xExtension.setVelocity(velo);

//        robot.xExtension.setTargetPositionTolerance(10);
    }


    public void getPositionTelemetry(Telemetry telemetry) {
        telemetry.addLine("X-Tension Position");
        telemetry.addData("X-Tension Pos", robot.xExtension.getCurrentPosition());
    }

    //IntakeSubsytem
    public Action Elbow(ElbowState state) {
        return new InstantAction(() -> updateState(state));
    }

    public Action Shoulder(ShoulderState state) {
        return new InstantAction(() -> updateState(state));
    }

    public Action XExtension(XExtensionState state) {
        return new InstantAction(() -> updateState(state));
    }

    public Action Wrist(WristState state) {
        return new InstantAction(() -> updateState(state));
    }

    public Action Gripper(IntakeGripperState state) {
        return new InstantAction(() -> updateState(state));
    }

    public Action Viper(ViperState state) {
        return new InstantAction(() -> updateState(state));
    }

}
