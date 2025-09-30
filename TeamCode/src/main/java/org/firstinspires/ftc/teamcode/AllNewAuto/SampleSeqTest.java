//package org.firstinspires.ftc.teamcode.AllNewAuto;
//
//import static org.firstinspires.ftc.teamcode.Sequences.InitSeq.InitSeqFastAction;
//import static org.firstinspires.ftc.teamcode.Sequences.Sample.SamplePrePickSeq.UpdtaedSamplePrePickSeqAction;
//import static org.firstinspires.ftc.teamcode.Sequences.Specimen.SpecimenDropSeq.SpecimenDropSeqAction;
//import static org.firstinspires.ftc.teamcode.Sequences.Specimen.SpecimenReadyToDrop.SpecimenReadyToDrop;
//import static org.firstinspires.ftc.teamcode.Sequences.Specimen.SpecimenReadyToDrop.SpecimenReadyToDropSensor;
//
//import com.acmerobotics.dashboard.config.Config;
//import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
//import com.acmerobotics.roadrunner.Action;
//import com.acmerobotics.roadrunner.InstantAction;
//import com.acmerobotics.roadrunner.ParallelAction;
//import com.acmerobotics.roadrunner.Pose2d;
//import com.acmerobotics.roadrunner.SequentialAction;
//import com.acmerobotics.roadrunner.SleepAction;
//import com.acmerobotics.roadrunner.Vector2d;
//import com.acmerobotics.roadrunner.ftc.Actions;
//import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
//import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
//import com.qualcomm.robotcore.hardware.DcMotor;
//import com.qualcomm.robotcore.hardware.Gamepad;
//import com.qualcomm.robotcore.util.ElapsedTime;
//import com.qualcomm.robotcore.util.ShortHash;
//
//import org.firstinspires.ftc.robotcore.external.navigation.CurrentUnit;
//import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
//import org.firstinspires.ftc.teamcode.MecanumDrive;
//import org.firstinspires.ftc.teamcode.Sequences.KSleep;
//import org.firstinspires.ftc.teamcode.Sequences.Sample.TeleSamplePickSeq;
//import org.firstinspires.ftc.teamcode.Sequences.Sample.TeleSampleScoreSeq;
//import org.firstinspires.ftc.teamcode.Sequences.TeleInit;
//import org.firstinspires.ftc.teamcode.Sequences2.AutoSeq.ASamplePrePick;
//import org.firstinspires.ftc.teamcode.Sequences2.AutoSeq.ASample_Score_PickP;
//import org.firstinspires.ftc.teamcode.Sequences2.E;
//import org.firstinspires.ftc.teamcode.TwoDeadWheelLocalizer;
//import org.firstinspires.ftc.teamcode.hardware.Globals;
//import org.firstinspires.ftc.teamcode.hardware.RobotHardware;
//import org.firstinspires.ftc.teamcode.instantcommands.BucketCommand;
//import org.firstinspires.ftc.teamcode.instantcommands.BucketFlapCommand;
//import org.firstinspires.ftc.teamcode.instantcommands.ClutchCommand;
//import org.firstinspires.ftc.teamcode.instantcommands.ElbowCommand;
//import org.firstinspires.ftc.teamcode.instantcommands.ElevatorCommand;
//import org.firstinspires.ftc.teamcode.instantcommands.IntakeGripperCommand;
//import org.firstinspires.ftc.teamcode.instantcommands.ShoulderCommand;
//import org.firstinspires.ftc.teamcode.instantcommands.SpecimenArmCommand;
//import org.firstinspires.ftc.teamcode.instantcommands.SpecimenGripCommand;
//import org.firstinspires.ftc.teamcode.instantcommands.SpecimenWristCommand;
//import org.firstinspires.ftc.teamcode.instantcommands.ViperCommand;
//import org.firstinspires.ftc.teamcode.instantcommands.WristCommand;
//import org.firstinspires.ftc.teamcode.instantcommands.XExtensionCommand;
//import org.firstinspires.ftc.teamcode.subsystem.ElevatorSubsystem;
//import org.firstinspires.ftc.teamcode.subsystem.IntakeSubsystem;
//import org.firstinspires.ftc.teamcode.subsystem.SpecimenSubsystem;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//
//import java.util.ArrayList;
//import java.util.EventListener;
//import java.util.List;
//
//@Config
//@TeleOp(group = "ATELEOP", name = " \uD83C\uDFAE K")
//public class SampleSeqTest extends LinearOpMode {
//
//    //    private static final Logger log = LoggerFactory.getLogger(Solo2.class);
//    //TODO ADD CONDITION IN HIGH HANG IF LIFTER IS ALREADY UP THEN ONLY CLUTCH AND HANG
//    private RobotHardware robot = RobotHardware.getInstance();
//    static List<Action> scheduler = new ArrayList<>();
//
//    //Subsystems
//    private IntakeSubsystem intake = null;
//    private SpecimenSubsystem specimen = null;
//    private ElevatorSubsystem elevator = null;
//
//    //Drive
//    private MecanumDrive drive = null;
//    private double strafe = 1;
//    private double speed = 1;
//    private double turn = 0.75;
//
//    //AUTO TO TELEOP
//    private int elevatorPos;
//    private int xExtensionPos;
//    private int lowHangPos;
//
//    //FLAGS
//    public static boolean specimenDone = false;                                 //SPECIMEN_AFTER_DROP  USE THIS INSTEAD OF FLAG
//
//    //SPECIMEN- TIMERS AND SENSORS
//    public static int ThresholdDistance = 30;                                   //threshold distance specimen
//    public static int ThresholdDistanceSample = 20;                             //threshold distance sample
//    public static boolean autoSlowMode = false;
//    //Joystick1-Y
//
//    //X-EXTESNSION
//    private static IntakeSubsystem.XExtensionState[] X_EXTENSION_PRESETS = {
//            IntakeSubsystem.XExtensionState.LOW,  // Preset 1
//            IntakeSubsystem.XExtensionState.MID,  // Preset 2
//            IntakeSubsystem.XExtensionState.HIGH, // Preset 3
//            IntakeSubsystem.XExtensionState.EXTREME  // Preset 34
//    };
//    private static int xExtenCounter = 3;
//    private ElapsedTime xtendDebounce = new ElapsedTime();
//    public static double xtendDebounceDelay = 1;
//
//    //TODO HANGER
//    public static int lowHangUP = 3000;
//    public static int lowHangSafe = 1500;
//    public static int lowHangDown = 0;
//    private ElapsedTime buttonDebounce;
//
//    private boolean YFlag = false;
//    private boolean colorTransferFlag = false;
//    private boolean colorTransferFlag2 = false;
//    private boolean HighBasketFlag = false;
//
//    //AUTO SPECIMEN ARM RESET
//    public double currPosX;
//    public double previousPosX;
//
//
//    public static double ATIMER = 0.2;
//    public static double TEst = 0.35;//Fastest 0.25 0.3 0.35
//
//    public static double dt1 = 0.05;//0.1
//    public static double dt2 = 0.15;
//    public static double dt3 = 0.15;
//    public static double dt4 = 0.1;
//
//    //CB VALUES
//    public static double dtX1 = 0.1;
//    public static double dtX2 = 0.3;
//
//    public static double elevatorTimer = 0.5;//working   //0.45 nsafe but working
//
//    @Override
//    public void runOpMode() throws InterruptedException {
//        robot.init(hardwareMap, telemetry);
//        drive = new MecanumDrive(hardwareMap, new Pose2d(0, 0, Globals.autoToTeleHeading));
//
//        intake = new IntakeSubsystem(robot);
//        specimen = new SpecimenSubsystem(robot);
//        elevator = new ElevatorSubsystem(robot);
//
//
//        buttonDebounce = new ElapsedTime();
//
//
//        Gamepad CG1 = new Gamepad();
//        Gamepad PG1 = new Gamepad();
//
//        Gamepad CG2 = new Gamepad();
//        Gamepad PG2 = new Gamepad();
//
//        if (opModeInInit()) {
//            new TeleInit(intake, specimen, elevator);
//        }
//
//        while (opModeInInit()) {
//            AutoToInit(gamepad1, gamepad2);
//        }
//        ThresholdDistanceSample = 20;
//        ThresholdDistance = 30;
//        robot.resetEncoder();
//        //TODO ROBOT-INIT
//
//        Action myTraj2 = drive.actionBuilder(drive.pose)
//                .strafeToLinearHeading( new Vector2d(0.001, 0.00) , Math.toRadians(0))//(new Vector2d(-58.5, -52), Math.toRadians(68))
//
//                .stopAndAdd(() -> {
//                    new ASample_Score_PickP(intake,elevator,specimen,dtX1,dtX2,"PRELOAD_FIRST");
//                })
//                .waitSeconds(elevatorTimer)//0.4
//                .stopAndAdd(()->{
//                    new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN);
//                    new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK);
//                    new KSleep(0.05);
//                    new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.CLOSE);
//                    new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.AUTO_HIGH_BASKET);
//                })
//
//
//                .build();
//        waitForStart();
//        while (opModeIsActive()) {
//
//            PG1.copy(CG1);
//            CG1.copy(gamepad1);
//            PG2.copy(CG2);
//            CG2.copy(gamepad2);
//            currPosX = drive.pose.position.x;
//            scheduler = updateAction();
//
//            //DRIVE
////            if (gamepad1.left_trigger > 0.25 || autoSlowMode) {
////                speed = 0.4;//0.35
////                strafe = 0.4;//0.35
////                turn = 0.3;
////            } else {
////                speed = 1;
////                strafe = 1;
////                turn = 0.75;
////            }
//            if (gamepad1.left_trigger > 0.25 || autoSlowMode) {
//                speed = 0.4;//0.35
//                strafe = 0.4;//0.35
//                turn = 0.3;
//            } else {
//                speed = 1;
//                strafe = 1;
//                turn = 0.75;
//            }
//            if (gamepad1.left_stick_button) {
//                autoSlowMode = false;
//            }
//            drive.driveFieldCentric(-gamepad1.left_stick_x * strafe, -gamepad1.left_stick_y * speed, gamepad1.right_stick_x * turn, drive.pose.heading.toDouble());
//            drive.updatePoseEstimate();
//
//            //TODO====================================================== SEQUENCE ======================================================
//if(gamepad1.back){
//    scheduler.add(new SequentialAction(
//            new InstantAction(()->new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK)),
//            new InstantAction(()->new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_PICK))
//    ));
//
//}
//
//            if (gamepad1.dpad_up) {
//                scheduler.add(new ParallelAction(
//                        new InstantAction(() -> new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HIGH_BASKET)),
//                        new InstantAction(() -> new BucketCommand(specimen, SpecimenSubsystem.BucketState.AUTO_DROP_XTRA_SAFE)),
//                        new InstantAction(() -> new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.CLOSE))
//
//                ));
//            }
//            if (gamepad1.a) {
//                //3RD BUCKET DROP 1380
//                //1ST BUCKET DROP 1380 /1400
//                scheduler.add(new SequentialAction(
//                        new InstantAction(() -> new BucketCommand(specimen, SpecimenSubsystem.BucketState.AUTO_DROP_XTRA_SAFE)),
//                        new InstantAction(() -> new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.SAFE)),
//                        new InstantAction(() -> robot.bucket.setPosition(0.82)),
//                        new SleepAction(0.1),
//                        new InstantAction(() -> new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.OPEN)),
//                        new InstantAction(() -> new BucketCommand(specimen, SpecimenSubsystem.BucketState.AUTO_SAMPLE_TRANSFER)),
//                        new InstantAction(() -> new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HOME))
//
//
//
//
//                        ));
//            }
//            if (gamepad1.x) {
//                //3RD BUCKET DROP 1380
//                //1ST BUCKET DROP 1380 /1400
//                scheduler.add(
//                        new ParallelAction(
//                        intake.XExtension(IntakeSubsystem.XExtensionState.HIGH),
//                        intake.Gripper(IntakeSubsystem.IntakeGripperState.OPEN),
//                        new InstantAction(() -> new BucketCommand(specimen, SpecimenSubsystem.BucketState.AUTO_DROP_XTRA_SAFE)),
//                        new InstantAction(() -> new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.SAFE)),
//                        new InstantAction(() -> robot.bucket.setPosition(0.82)),
//                        intake.Shoulder(IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK),
//                        intake.Elbow(IntakeSubsystem.ElbowState.SAMPLE_PICK),
//                        /** DROPPING **/
//                        new SequentialAction(
//                        new SleepAction(dt1),//0.1BEST//0.05 Fast
//                        new InstantAction(() -> new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.OPEN)),
//                        new InstantAction(() -> new BucketCommand(specimen, SpecimenSubsystem.BucketState.AUTO_SAMPLE_TRANSFER)),
//                        new InstantAction(() -> new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HOME))
//                        ),
//                        /** PICKING **/
//                        new SequentialAction(
//
////                                new SleepAction(dt2),
//                                intake.Shoulder(IntakeSubsystem.ShoulderState.SAMPLE_PICK),
//                                new SleepAction(dt4),//0.1
//                                intake.Gripper(IntakeSubsystem.IntakeGripperState.CLOSE),
//                                new SleepAction(dt2),//0.3
//                                intake.Elbow(IntakeSubsystem.ElbowState.SAMPLE_DROP),
//                                intake.XExtension(IntakeSubsystem.XExtensionState.HOME),
//                                new SleepAction(dt3),
//                                intake.Wrist(IntakeSubsystem.WristState.SAMPLE_DROP),
//                                intake.Shoulder(IntakeSubsystem.ShoulderState.SAMPLE_DROP),
//                                intake.Viper(IntakeSubsystem.ViperState.INIT)
//
//
////                                /**  **/
////                                intake.Gripper(IntakeSubsystem.IntakeGripperState.OPEN),
////                                intake.Shoulder(IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK),
////                                new SleepAction(0.05),
////                                new InstantAction(()-> new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.CLOSE))
////                                new SleepAction(0.05)
////                                new InstantAction(()->new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HIGH_BASKET))
//                        )
//                        ));
//            }
//
//
//
//
//            if(gamepad1.left_bumper){
//                Actions.runBlocking(new SequentialAction(
//                        myTraj2
//                ));
//
//            }
//
//
//
//            if(gamepad1.dpad_down){
//                scheduler.add(new ParallelAction(
//                        new InstantAction(() -> new BucketCommand(specimen, SpecimenSubsystem.BucketState.AUTO_SAMPLE_TRANSFER)),
//                        new InstantAction(() -> new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HOME)),
//                        new InstantAction(() -> new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.OPEN))
//
//                ));
//            }
//            if (gamepad1.right_bumper) {
//                new ASamplePrePick(intake, "TEST");
//            }
//            if (gamepad1.dpad_left) {
//                new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.CLOSE);
//            }
//            if (gamepad1.dpad_right) {
//                new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.OPEN);
//            }
//
//
//            //TODO====================================================== TELEMETRY =====================================================
//
//
//            printTeleopTelemetry();
//            telemetry.update();
//        }
//
//
//    }
//
//
//    public void AutoToInit(Gamepad gamepad1, Gamepad gamepad2) {
//        gamepad1.rumble(1, 1, 400);
//        gamepad2.rumble(1, 1, 400);
//
//        if (gamepad1.dpad_up) {
//            elevatorPos += 5;
//        } else if (gamepad1.dpad_down) {
//            elevatorPos -= 5;
//        }
//
//        if (gamepad1.left_bumper) {
//            xExtensionPos += 5;
//        } else if (gamepad1.right_bumper) {
//            xExtensionPos -= 5;
//        }
//        if (gamepad1.a) {
//            lowHangPos += 200;
//        } else if (gamepad1.y) {
//            lowHangPos -= 200;
//        }
//
//        if (gamepad1.back) {
//            xExtensionPos = 0;
//            elevatorPos = 0;
//            lowHangPos = 0;
//        }
//
//
//        elevator.extendTo(elevatorPos, 1);
//        intake.extendXExtension(xExtensionPos, 1);
//        extendLowHang(lowHangPos);
//
//        elevator.getPositionTelemetry(telemetry);
//        intake.getPositionTelemetry(telemetry);
//        telemetry.addLine("HANGER");
//        telemetry.addData("LOW", robot.lowHanger.getCurrentPosition());
//        telemetry.update();
//
//    }
//
//    public static List<Action> updateAction() {
//        TelemetryPacket packet = new TelemetryPacket();
//        List<Action> newActions = new ArrayList<>();
//
//        for (Action action : scheduler) {
//            if (action.run(packet)) {
//                newActions.add(action);
//            }
//        }
//        return newActions;
//    }
//
//
//    public void printTeleopTelemetry() {
////        telemetry.addData("dropFlag", dropFlag);
//        telemetry.addData("BEAM BREAKER", robot.bucketBeam.getState());
//        telemetry.addData("x", drive.pose.position.x);
//        telemetry.addData("currPosX", currPosX);
//        telemetry.addData("prevPosX", previousPosX);
//        telemetry.addData("Differnce", currPosX - previousPosX);
//        telemetry.addData("EXTENSION STATE: ", intake.xextensionState);
//        telemetry.addData("EXTENSION COUNTER: ", xExtenCounter);
//        telemetry.addData("X_CURRENT", robot.xExtension.getCurrent(CurrentUnit.AMPS));
//        telemetry.addLine();
//        telemetry.addLine("SESNORS");
//        telemetry.addData("Specimen Distance", robot.specimenColor.getDistance(DistanceUnit.MM));
//        telemetry.addData("BUCKET BEAM IN", robot.bucketBeam.getState());
//        telemetry.addLine();
//        telemetry.addLine("ELEVATOR TELEMETRY");
//        elevator.getTelemetry(telemetry);
//        telemetry.addLine();
//        telemetry.addLine("INTAKE STATES");
//        telemetry.addData("INTAKE SHOULDER STATE", intake.shoulderState);
//        telemetry.addData("SHOULDER POS", robot.intakeShoulder.getPosition());
//        telemetry.addData("INTAKE ELBOW STATE", intake.elbowState);
//        telemetry.addData("ELBOW POS", robot.elbow.getPosition());
//        telemetry.addData("INTAKE WRIST STATE", intake.wristState);
//        telemetry.addData("WRIST POS", robot.wrist.getPosition());
//
//        telemetry.addLine();
//        telemetry.addData("HANGER LOW: ", robot.lowHanger.getCurrentPosition());
//        telemetry.addData("clutchState :", ElevatorSubsystem.cluctchState);
//
//    }
//
//
//    public void extendLowHang(int targetPos) {
//        robot.lowHanger.setTargetPosition(targetPos);
//        robot.lowHanger.setMode(DcMotor.RunMode.RUN_TO_POSITION);
//        robot.lowHanger.setPower(1);
//    }
//
//    public void extendLowHangWithVelocity(int targetPos, int velocity) {
//        robot.lowHanger.setTargetPosition(targetPos);
//        robot.lowHanger.setMode(DcMotor.RunMode.RUN_TO_POSITION);
//        robot.lowHanger.setVelocity(velocity);
//    }
//
//
//}
//
///*
// new InstantAction(() -> new BucketCommand(specimen, SpecimenSubsystem.BucketState.AUTO_DROP_XTRA_SAFE)),
//                        new InstantAction(() -> new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.SAFE)),
////                        new SleepAction(0.1),
//                        new InstantAction(() -> robot.bucket.setPosition(0.82)),
//                        new SleepAction(0.1),
//                        new InstantAction(() -> new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.OPEN)),
//                        new InstantAction(() -> new BucketCommand(specimen, SpecimenSubsystem.BucketState.AUTO_SAMPLE_TRANSFER)),
//                        new InstantAction(() -> new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HOME))
//
// */
//
////Seq
////      if (gamepad1.x) {
////        //3RD BUCKET DROP 1380
////        //1ST BUCKET DROP 1380 /1400
////        scheduler.add(new ParallelAction(
////        intake.XExtension(IntakeSubsystem.XExtensionState.HIGH),
////                        intake.Gripper(IntakeSubsystem.IntakeGripperState.OPEN),
////                        new InstantAction(() -> new BucketCommand(specimen, SpecimenSubsystem.BucketState.AUTO_DROP_XTRA_SAFE)),
////        new InstantAction(() -> new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.SAFE)),
////        new InstantAction(() -> robot.bucket.setPosition(0.82)),
////        intake.Shoulder(IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK),
////                        intake.Elbow(IntakeSubsystem.ElbowState.SAMPLE_PICK),
/////** DROPPING **/
////                        new SequentialAction(
////                        new SleepAction(dt1),//0.1BEST//0.05 Fast
////                        new InstantAction(() -> new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.OPEN)),
////        new InstantAction(() -> new BucketCommand(specimen, SpecimenSubsystem.BucketState.AUTO_SAMPLE_TRANSFER)),
////        new InstantAction(() -> new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HOME))
////        ),
////        /** picking**/
////        new SequentialAction(
////
//////                                new SleepAction(dt2),
////        intake.Shoulder(IntakeSubsystem.ShoulderState.SAMPLE_PICK),
////                                new SleepAction(dt4),//0.1
////                                intake.Gripper(IntakeSubsystem.IntakeGripperState.CLOSE),
////                                new SleepAction(dt3),//0.3
////                                intake.Shoulder(IntakeSubsystem.ShoulderState.AUTO_SAMPLE_TRANSFER),
////                                intake.XExtension(IntakeSubsystem.XExtensionState.AUTO_SAMPLE_TRANSFER),
////                                intake.Elbow(IntakeSubsystem.ElbowState.AUTO_SAMPLE_TRANSFER),
////                                intake.Viper(IntakeSubsystem.ViperState.INIT)
////                        )
////                                ));
////                                }