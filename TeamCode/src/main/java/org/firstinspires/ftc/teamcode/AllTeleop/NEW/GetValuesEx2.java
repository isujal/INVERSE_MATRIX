package org.firstinspires.ftc.teamcode.AllTeleop.NEW;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.Range;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.Utils.utilities.Toggle;
import org.firstinspires.ftc.teamcode.hardware.RobotHardware;
import org.firstinspires.ftc.teamcode.subsystem.ElevatorSubsystem;

/*

 */
@Config
@TeleOp
public class GetValuesEx2 extends LinearOpMode {
    private RobotHardware robot=RobotHardware.getInstance();

    // Initial servo positions
    public static double armPos=0.5;
    public static double wristPos = 0.5;
    public static double gripperPos = 0.5;
    public static double intakeGripPos = 0.5;

    // Initial Intake Servo Pos
    public static double intakeWristPos=0.5;
    public static double intakeElbowPos=0.5;
    public static double LShoulderPos = 0.5;
    public static double RShoulderPos = 0.5;

    public static double intakeArm=0.34;
    public static double viperArm=0.5;

    public static int XExtend=0;
    public static int ZExtend=0;
    public static int ZExtendLeft=0;

    //Initial Bucket and clutch Servo Pos
    public static double bucketPos=0.5;
    public static double bucketFlapPos=0.5;
    public static double clutchPos=0.5;

    // Servo movement increments


    public static double SMALL_INCREMENT = 0.001;
    public static double LARGE_INCREMENT = 0.01;
    private static final double MAX_POS = 1.0;
    private static final double MIN_POS = 0.0;

    public GetValuState state= GetValuState.ARM;

    public  enum GetValuState {
        ARM,
        WRIST,
        GRIPPER,

        IN_WRIST,
        IN_ELBOW,
        IN_EXTEND,

        BUCKET,
        BUCKFLAP,
        CLUTCH,
        INTAKE_GRIP,
        IDLE,
        LOW_HANGER
    }

    Toggle roller=null;

    @Override
    public void runOpMode() {

        robot.init(hardwareMap,telemetry);
        roller=new Toggle();

        setLShoulder(intakeArm);
        setLViper(viperArm);

        robot.leftLifter.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        robot.rightLifter.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        robot.lowHanger.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        // Wait for the start button to be pressed
        waitForStart();

        while (opModeIsActive()) {
            //TODO================================ GAMEPAD 1 CONTROLS =================================
            gamepadBindings(gamepad1.a,gamepad1.b,SMALL_INCREMENT, GetValuState.IN_WRIST);
            gamepadBindings(gamepad1.x,gamepad1.y,SMALL_INCREMENT, GetValuState.IN_ELBOW);
            gamepadBindings(gamepad1.left_trigger>0.3,gamepad1.right_trigger>0.3,SMALL_INCREMENT, GetValuState.INTAKE_GRIP);
            //DIFFERENTIAL
//            gamepadBindingsShoulder(gamepad1.left_bumper,gamepad1.right_bumper);
//            gamepadBindingsViper(gamepad1.dpad_left, gamepad1.dpad_right);

            if(gamepad1.left_bumper){
                intakeArm+=0.001;
                setLShoulder(intakeArm);
            } else if (gamepad1.right_bumper) {
                intakeArm-=0.001;
                setLShoulder(intakeArm);
            }

            if(gamepad1.dpad_left){
                viperArm+=0.001;
                setLViper(viperArm);
            } else if (gamepad1.dpad_right) {
                viperArm-=0.001;
                setLViper(viperArm);
            }

//
            if(gamepad1.dpad_up){
                XExtend+=10;
                extendXExtension(XExtend,0.9);
            } else if (gamepad1.dpad_down) {
                XExtend-=10;
                extendXExtension(XExtend,0.9);
            }


//            if(gamepad1.left_trigger>0.3){
//                robot.intakeRoller.setPosition();
//            } else if (gamepad1.right_trigger>0.3) {
//                robot.intakeRoller.setPosition();
//            } else if (gamepad1.start) {
//                robot.intakeRoller.setPosition();
//            }
//            if(gamepad1.dpad_left){
//                ElevatorSubsystem.extendTo(robot.leftLifter.getCurrentPosition() + 50, 1);
//            }
//            if(gamepad1.dpad_right){
//                ElevatorSubsystem.extendTo(robot.leftLifter.getCurrentPosition() - 50, 1);
//            }

//            if(gamepad1.dpad_up){
//                ElevatorSubsystem.extendLowerHanger(robot.lowHanger.getCurrentPosition()+50, 1);
//            }
//            if(gamepad1.dpad_down){
//                ElevatorSubsystem.extendLowerHanger(robot.lowHanger.getCurrentPosition()-50, 1);
//            }
            //TODO================================ GAMEPAD 2 CONTROLS =================================================

            // Control servo movements
            gamepadBindings(gamepad2.y, gamepad2.a, SMALL_INCREMENT, GetValuState.WRIST);
            gamepadBindings(gamepad2.b, gamepad2.x, SMALL_INCREMENT, GetValuState.GRIPPER);
            gamepadBindings(gamepad2.dpad_up, gamepad2.dpad_down, SMALL_INCREMENT, GetValuState.BUCKET);
            gamepadBindings(gamepad2.back, gamepad2.start, SMALL_INCREMENT, GetValuState.BUCKFLAP);
            gamepadBindings(gamepad2.dpad_left,gamepad2.dpad_right,SMALL_INCREMENT, GetValuState.CLUTCH);
            // Large adjustments (use bumpers for quick changes)
            gamepadBindings(gamepad2.left_bumper, gamepad2.right_bumper, SMALL_INCREMENT, GetValuState.ARM);


//            if(gamepad2.dpad_up){
//                ZExtend+=10;
//                extendLeft(ZExtend,0.9);
//            } else if (gamepad2.dpad_down) {
//                ZExtend-=10;
//                extendLeft(ZExtend,0.9);
//            }
//            if(gamepad2.left_trigger>0.3){
//                ZExtendLeft+=10;
//                extendRight(ZExtendLeft,0.9);
//            } else if (gamepad2.right_trigger>0.3) {
//                ZExtendLeft-=10;
//                extendRight(ZExtendLeft,0.9);
//
//            }

            // Optionally reset all positions with the start button
            if (gamepad1.back) {
                resetServoPositions();
            }

            // Clamp values to stay within [0.0, 1.0]
            armPos=clamp(armPos);
            wristPos = clamp(wristPos);
            gripperPos = clamp(gripperPos);

            intakeWristPos=clamp(intakeWristPos);
            intakeElbowPos=clamp(intakeElbowPos);

            intakeArm=clamp(intakeArm);
            viperArm=clamp(viperArm);
            XExtend=Range.clip(XExtend,0,1500);

            bucketPos=clamp(bucketPos);
            bucketFlapPos=clamp(bucketFlapPos);
            clutchPos=clamp(clutchPos);
            intakeGripPos=clamp(intakeGripPos);

            // Update the servo positions
            updateServoPositions();

            // Display telemetry data
            printStuff(telemetry);
            telemetry.update();

            // Allow brief pause for button inputs
            sleep(10);
        }
    }





    // Helper method to handle button presses and adjust positions
    private void gamepadBindings(boolean incrementButton, boolean decrementButton, double increment, GetValuState state) {
        if (incrementButton) {
            adjustServoPosition(state, increment);
        } else if (decrementButton) {
            adjustServoPosition(state, -increment);
        }
//        if (incrementButton || decrementButton) {adjustServoPosition(state, incrementButton ? increment : -increment);}
    }





    // Adjusts the servo position based on the provided enum
    private void adjustServoPosition(GetValuState state, double delta) {
        this.state=state;
        switch (state) {
            case ARM:
                armPos += delta;
                break;
            case WRIST:
                wristPos += delta;
                break;
            case GRIPPER:
                gripperPos += delta;
                break;
            case IN_WRIST:
                intakeWristPos += delta;
                break;
            case IN_ELBOW:
                intakeElbowPos += delta;
                break;
            case BUCKET:
                bucketPos += delta;
                break;
            case CLUTCH:
                clutchPos +=delta;
                break;
            case BUCKFLAP:
                bucketFlapPos+=delta;
                break;
            case INTAKE_GRIP:
                intakeGripPos+=delta;
                break;
            case IDLE:
                break;
        }
    }

    private double clamp(double position) {
        return Range.clip(position,0,1);
    }



    // Update the servo positions
    private void updateServoPositions() {
        //SPECIMEN
        setSpecimenArm(armPos);
        robot.specimenWrist.setPosition(wristPos);
        robot.specimenGripper.setPosition(gripperPos);

        //INTAKE
        robot.wrist.setPosition(intakeWristPos);
        robot.elbow.setPosition(intakeElbowPos);


        robot.bucket.setPosition(bucketPos);
        robot.bucketFlap.setPosition(bucketFlapPos);
        robot.clutch.setPosition(clutchPos);

        robot.intakeRoller.setPosition(intakeGripPos);
    }



    // Reset servo positions to default (centered)
    private void resetServoPositions() {
        armPos=0.5;
        wristPos = 0.5;
        gripperPos = 0.5;

        intakeWristPos=0.5;
        intakeElbowPos=0.5;


        bucketPos=0.5;
        bucketFlapPos=0.5;
        clutchPos=0.5;

        viperArm=0.5;
        intakeArm=0.5;

        intakeGripPos=0.5;


    }

    public void setLShoulder(double pos){
        robot.intakeShoulder.setPosition(pos);
    }
    public void setLViper(double pos){
        robot.viper.setPosition(pos);
    }


    private void setSpecimenArm(double pos){
        robot.specimenLeftArm.setPosition(pos);
        robot.specimenRightArm.setPosition(pos);
    }

    public void extendXExtension(int pos,double pow){
        robot.xExtension.setTargetPosition(pos);
        robot.xExtension.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        robot.xExtension.setPower(pow);
    }

    public void extendLeft(int targetPosition, double power){
        robot.leftLifter.setTargetPosition(targetPosition);
        robot.leftLifter.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        robot.leftLifter.setPower(power);


    }
    public void extendRight(int targetPosition, double power){
        robot.rightLifter.setTargetPosition(targetPosition);
        robot.rightLifter.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        robot.rightLifter.setPower(power);
    }


//clutch engaged 0.272
//clutch disengaged 0.45

    private void printStuff(Telemetry telemetry) {
        telemetry.addData("HANGER LOW: ", robot.lowHanger.getCurrentPosition());

        telemetry.addData("Bucket Flap",robot.bucketFlap.getPosition());
        telemetry.addData("Bucket Position", robot.bucket.getPosition());
        telemetry.addData("Clutch pos", robot.clutch.getPosition());

        telemetry.addLine("SPECIMEN SUBSYSTEM");
        telemetry.addData("Left spArm Position", robot.specimenLeftArm.getPosition());
        telemetry.addData("Right spArm Position",robot.specimenRightArm.getPosition());
        telemetry.addData("Specimen Arm Position V",armPos);
        telemetry.addData("Wrist Position", wristPos);
        telemetry.addData("Gripper Position", gripperPos);



        telemetry.addLine("Intake ");
        telemetry.addData("Intake gripper",robot.intakeRoller.getPosition());
        telemetry.addData("Intake Wrist",intakeWristPos);
        telemetry.addData("Intake Elbow",intakeElbowPos);
        telemetry.addData("Intake Shoulder",robot.intakeShoulder.getPosition());
        telemetry.addData("Intake Viper",robot.viper.getPosition());

        telemetry.addLine();

        telemetry.addData("X-Extension",robot.xExtension.getCurrentPosition());
        telemetry.addData("Left Elevator",robot.leftLifter.getCurrentPosition());
        telemetry.addData("Right Elevator",robot.leftLifter.getCurrentPosition());




    }
}


/*
//pre pick gripper position
left shoulder-0.789
elbow-0.193 // may be0.219
wrist-0.419

//pick gripper position
left shoulder-0.83
elbow-0.219
wrist-0.419

 */