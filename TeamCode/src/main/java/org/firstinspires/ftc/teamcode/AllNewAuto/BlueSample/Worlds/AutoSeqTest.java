package org.firstinspires.ftc.teamcode.AllNewAuto.BlueSample.Worlds;

import static org.firstinspires.ftc.teamcode.Sequences.InitSeq.InitSeqFastAction;
import static org.firstinspires.ftc.teamcode.Sequences.Sample.SamplePrePickSeq.UpdtaedSamplePrePickSeqAction;
import static org.firstinspires.ftc.teamcode.Sequences.Specimen.SpecimenDropSeq.SpecimenDropSeqAction;
import static org.firstinspires.ftc.teamcode.Sequences.Specimen.SpecimenReadyToDrop.SpecimenReadyToDrop;

import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.InstantAction;
import com.acmerobotics.roadrunner.ParallelAction;
import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.SequentialAction;
import com.acmerobotics.roadrunner.SleepAction;
import com.acmerobotics.roadrunner.ftc.Actions;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.navigation.CurrentUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.teamcode.MecanumDrive;
import org.firstinspires.ftc.teamcode.hardware.Globals;
import org.firstinspires.ftc.teamcode.hardware.RobotHardware;
import org.firstinspires.ftc.teamcode.instantcommands.BucketCommand;
import org.firstinspires.ftc.teamcode.instantcommands.BucketFlapCommand;
import org.firstinspires.ftc.teamcode.instantcommands.ElbowCommand;
import org.firstinspires.ftc.teamcode.instantcommands.ElevatorCommand;
import org.firstinspires.ftc.teamcode.instantcommands.IntakeGripperCommand;
import org.firstinspires.ftc.teamcode.instantcommands.ShoulderCommand;
import org.firstinspires.ftc.teamcode.instantcommands.ViperCommand;
import org.firstinspires.ftc.teamcode.instantcommands.WristCommand;
import org.firstinspires.ftc.teamcode.instantcommands.XExtensionCommand;
import org.firstinspires.ftc.teamcode.subsystem.ElevatorSubsystem;
import org.firstinspires.ftc.teamcode.subsystem.IntakeSubsystem;
import org.firstinspires.ftc.teamcode.subsystem.SpecimenSubsystem;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;

@Config
@Deprecated
@Disabled
@TeleOp(group = "ATELEOP", name = "AutoSeqTesting")
public class AutoSeqTest extends LinearOpMode {

    private static final Logger log = LoggerFactory.getLogger(AutoSeqTest.class);
    //TODO ADD CONDITION IN HIGH HANG IF LIFTER IS ALREADY UP THEN ONLY CLUTCH AND HANG
    private RobotHardware robot = RobotHardware.getInstance();
    static List<Action> scheduler = new ArrayList<>();

    //Subsystems
    private IntakeSubsystem intake = null;
    private SpecimenSubsystem specimen = null;
    private ElevatorSubsystem elevator = null;

    //Drive
    private MecanumDrive drive = null;
    private double strafe = 1;
    private double speed = 1;
    private double turn = 0.75;

    //AUTO TO TELEOP
    private int elevatorPos;
    private int xExtensionPos;
    private int lowHangPos;

    //FLAGS
    public static boolean specimenDone = false;                                 //SPECIMEN_AFTER_DROP  USE THIS INSTEAD OF FLAG

    //SPECIMEN- TIMERS AND SENSORS
    public static int ThresholdDistance = 30;                                   //threshold distance specimen
    public static int ThresholdDistanceSample = 30;                             //threshold distance sample
    public static boolean autoSlowMode = false;
    //Joystick1-Y

    //X-EXTESNSION
    private static IntakeSubsystem.XExtensionState[] X_EXTENSION_PRESETS = {
            IntakeSubsystem.XExtensionState.LOW,  // Preset 1
            IntakeSubsystem.XExtensionState.MID,  // Preset 2
            IntakeSubsystem.XExtensionState.HIGH, // Preset 3
            IntakeSubsystem.XExtensionState.EXTREME  // Preset 34
    };
    private static int xExtenCounter = 3;
    private ElapsedTime xtendDebounce = new ElapsedTime();
    public static double xtendDebounceDelay = 1;

    //TODO HANGER
    public static int lowHangUP = 3000;
    public static int lowHangSafe = 1500;
    public static int lowHangDown = 0;
    private ElapsedTime buttonDebounce;

    private boolean YFlag = false;
    private boolean colorTransferFlag = false;
    private boolean colorTransferFlag2 = false;
    private boolean HighBasketFlag = false;

    //AUTO SPECIMEN ARM RESET
    public double currPosX;
    public double previousPosX;
    public static boolean transferReady = false;
    public double previousPosXLift;

    public static double delay1=0.34;
    public static double delay2=0.15;
    public static double delay3=0.1;
    public static double delay4=0.005;





    @Override
    public void runOpMode() throws InterruptedException {
        robot.init(hardwareMap, telemetry);
        drive = new MecanumDrive(hardwareMap, new Pose2d(0, 0, Globals.autoToTeleHeading));

        intake = new IntakeSubsystem(robot);
        specimen = new SpecimenSubsystem(robot);
        elevator = new ElevatorSubsystem(robot);


        buttonDebounce = new ElapsedTime();


        Gamepad CG1 = new Gamepad();
        Gamepad PG1 = new Gamepad();

        Gamepad CG2 = new Gamepad();
        Gamepad PG2 = new Gamepad();

//        if (opModeInInit()) {
//            new TeleInit(intake, specimen, elevator);
//        }
//
//        while (opModeInInit()) {
//            AutoToInit(gamepad1, gamepad2);
//        }
        ThresholdDistanceSample = 30;
        ThresholdDistance = 30;
        transferReady = false;
        robot.resetEncoder();
        //TODO ROBOT-INIT
        waitForStart();
        while (opModeIsActive()) {

            PG1.copy(CG1);
            CG1.copy(gamepad1);
            PG2.copy(CG2);
            CG2.copy(gamepad2);
            currPosX = drive.pose.position.x;
            scheduler = updateAction();

            //DRIVE
            if (gamepad1.left_trigger > 0.25 || autoSlowMode) {
                speed = 0.4;//0.35
                strafe = 0.4;//0.35
                turn = 0.3;
            } else {
                speed = 1;
                strafe = 1;
                turn = 0.75;
            }
            if (gamepad1.left_stick_button) {
                autoSlowMode = false;
            }
            drive.driveFieldCentric(-gamepad1.left_stick_x * strafe, -gamepad1.left_stick_y * speed, gamepad1.right_stick_x * turn, drive.pose.heading.toDouble());
            drive.updatePoseEstimate();

            if (gamepad1.dpad_left) {
                new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.OPEN);
            }
            if (gamepad1.dpad_right) {
                new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.CLOSE);
            }

            if (CG1.dpad_up && !PG1.dpad_up && buttonDebounce.seconds() >= 0.2) {          /* - TO ADD SAFE KILL CODE  */
                scheduler.add(new SequentialAction(
                        InitSeqFastAction(intake, specimen, elevator)
                ));
                buttonDebounce.reset();
            }

            if (gamepad1.left_trigger > 0.3) {
                Actions.runBlocking(UpdtaedSamplePrePickSeqAction(intake, IntakeSubsystem.XExtensionState.EXTREME, 0));
            }

            if (gamepad1.back) {
                Actions.runBlocking(new ParallelAction(
                        new InstantAction(() -> new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HIGH_BASKET)),
                        new InstantAction(() -> new BucketCommand(specimen, SpecimenSubsystem.BucketState.AUTO_DROP_SAFE))
                ));
            }
            if (gamepad1.left_bumper) {
                Actions.runBlocking(new SequentialAction(
                        new InstantAction(() -> new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HIGH_BASKET)),
                        new InstantAction(() -> new BucketCommand(specimen, SpecimenSubsystem.BucketState.AUTO_DROP_XTRA_SAFE)),
                        new SleepAction(0.5),
                        new SleepAction(0.1),//this responsible for bucket curve ki upar jaane k baad kab curve lena h
                        new InstantAction(() -> new BucketCommand(specimen, SpecimenSubsystem.BucketState.AUTO_DROP_SAFE)),
                        new SleepAction(0.15),//0.2purana bekar h// this responsible ki bucket final servo pos pe pocha (0.15 enough h)GG
                        new InstantAction(() -> new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.SAFE)),
                        new SleepAction(0.1),//0.2
                        new InstantAction(() -> robot.bucket.setPosition(0.76)),
                        new SleepAction(0.05),
                        new InstantAction(() -> new BucketCommand(specimen, SpecimenSubsystem.BucketState.AUTO_DROP_SAFE)),
                        new SleepAction(0.15),
                        new InstantAction(() -> new BucketCommand(specimen, SpecimenSubsystem.BucketState.AUTO_SAMPLE_TRANSFER))

                ));

            }
            if (gamepad1.right_bumper) {
                Actions.runBlocking(new ParallelAction(
                        new InstantAction(() -> new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HOME)),
                        new InstantAction(() -> new BucketCommand(specimen, SpecimenSubsystem.BucketState.AUTO_SAMPLE_TRANSFER))
                ));
            }
            if (gamepad1.b) {
                Actions.runBlocking(new ParallelAction(
                        new SequentialAction(
                                new SleepAction(0.1),//this responsible for bucket curve ki upar jaane k baad kab curve lena h
                                new InstantAction(() -> new BucketCommand(specimen, SpecimenSubsystem.BucketState.AUTO_DROP_SAFE)),
                                new SleepAction(0.15),//0.2purana bekar h// this responsible ki bucket final servo pos pe pocha (0.15 enough h)GG
                                new InstantAction(() -> new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.SAFE)),
                                new SleepAction(0.1),//0.2
                                new InstantAction(() -> robot.bucket.setPosition(0.76)),
                                new SleepAction(0.05),
                                new InstantAction(() -> new BucketCommand(specimen, SpecimenSubsystem.BucketState.AUTO_DROP_SAFE)),
                                new SleepAction(0.2),
                                new InstantAction(() -> new BucketCommand(specimen, SpecimenSubsystem.BucketState.AUTO_SAMPLE_TRANSFER)),
                                new InstantAction(() -> new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HOME))
                        ),
                        new SequentialAction(
                                new SleepAction(0.55),
                                new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PICK)),
                                new SleepAction(0.2),
                                new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.CLOSE)),
                                new SleepAction(0.25),
                                new ParallelAction(
                                        new InstantAction(() -> new WristCommand(intake, IntakeSubsystem.WristState.SAMPLE_DROP)),
                                        new InstantAction(() -> new ViperCommand(intake, IntakeSubsystem.ViperState.INIT)),
                                        new InstantAction(() -> new XExtensionCommand(intake, IntakeSubsystem.XExtensionState.AUTO_SAMPLE_TRANSFER)),
                                        new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.AUTO_SAMPLE_TRANSFER))
                                ),
                                new SleepAction(0.4),// 0.4
                                new InstantAction(() -> new ElbowCommand(intake, IntakeSubsystem.ElbowState.AUTO_SAMPLE_TRANSFER)),
                                new SleepAction(0.15),
                                new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN)),
                                new InstantAction(() -> new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.CLOSE)),
                                new ParallelAction(
                                new InstantAction(() -> new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HIGH_BASKET)),
                                new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK))
                                )
                        )
                ));
            }


            if (gamepad1.a) {
                Actions.runBlocking(new ParallelAction(
                        new SequentialAction(
                                new InstantAction(() -> new BucketCommand(specimen, SpecimenSubsystem.BucketState.AUTO_SAMPLE_TRANSFER)),
                                new InstantAction(() -> new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HOME)),
                                new InstantAction(() -> robot.viper.setPosition(0.6128))
                        ),
                        new SequentialAction(
                                new InstantAction(() -> new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.OPEN)),
                                new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PICK)),
                                new SleepAction(0.2),
                                new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.CLOSE)),
                                new SleepAction(0.25),
                                new InstantAction(() -> new ViperCommand(intake, IntakeSubsystem.ViperState.INIT)),
                                new ParallelAction(
                                        new InstantAction(() -> new WristCommand(intake, IntakeSubsystem.WristState.SAMPLE_DROP)), //ADDED HOME
                                        new InstantAction(() -> new XExtensionCommand(intake, IntakeSubsystem.XExtensionState.AUTO_SAMPLE_TRANSFER)),
                                        new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.AUTO_SAMPLE_TRANSFER))
                                ),
                                new SleepAction(delay1),
                                new InstantAction(() -> new ElbowCommand(intake, IntakeSubsystem.ElbowState.AUTO_SAMPLE_TRANSFER)),
                                new SleepAction(delay2),
                                new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN)),
                                new ParallelAction(
                                new InstantAction(() -> new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.CLOSE)),
                                new InstantAction(()-> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK))),
                                new SleepAction(delay3),
                                new InstantAction(() -> new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HIGH_BASKET))
                        )
                ));
            }


////TODO=================================================== DRIVER CONTROL ===============================================================================================
//
//            //TODO ROBOT INIT
//            if (CG1.dpad_up && !PG1.dpad_up && buttonDebounce.seconds() >= 0.2) {          /* - TO ADD SAFE KILL CODE  */
//                scheduler.add(new SequentialAction(
//                        InitSeqFastAction(intake, specimen, elevator)
//                ));
//                buttonDebounce.reset();
//            }
//
//            //TODO SAMPLE PRE-PICK   look alternative
//            if (CG1.right_bumper && !PG1.right_bumper && elevator.elevateState.equals(ElevatorSubsystem.ElevatorState.HOME)) {
//                if (intake.xextensionState.equals(IntakeSubsystem.XExtensionState.INIT) || intake.xextensionState.equals(IntakeSubsystem.XExtensionState.EXTREME) || intake.xextensionState.equals(IntakeSubsystem.XExtensionState.HOME) || intake.xextensionState.equals(IntakeSubsystem.XExtensionState.LOW) || intake.xextensionState.equals(IntakeSubsystem.XExtensionState.HIGH)) {
//                    scheduler.add(new SequentialAction(
//                            UpdtaedSamplePrePickSeqAction(intake, X_EXTENSION_PRESETS[xExtenCounter - 1], ATIMER),
//                            new InstantAction(() -> autoSlowMode = true)
//                    ));
//                }
//
//            }
//
//            //TODO======================================= SAMPLE ========================================================
//
//
//            //TODO======================================= SAMPLE PICK =================================================
//
//            /* BACK- Kills color sensor and make it as manual controlled.
//               X-
//             */
//            if (gamepad2.back) {
//                ThresholdDistanceSample = 250;
//            }
//
//
//            if (gamepad1.x && elevator.elevateState.equals(ElevatorSubsystem.ElevatorState.HOME)) {
//
//                scheduler.add(new SequentialAction(
//                        TeleSamplePickSeq.PickSequence(intake, "k"),       //TODO TUNE TIME
//                        new InstantAction(() -> colorTransferFlag = true)
//                ));
//            }
//
//            if (colorTransferFlag && robot.colorSensor.getDistance(DistanceUnit.MM) < ThresholdDistanceSample) {
//                scheduler.add(new SequentialAction(
//                       new InstantAction(()-> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK)),
//                        new InstantAction(() -> {
//                            colorTransferFlag = false;
//
//                        }),
////                        new SleepAction(0.2),
//                        new InstantAction(()-> transferReady = true),
//                        new InstantAction(() -> autoSlowMode = false)
//
//                ));
//            }
//            else if (colorTransferFlag ) {
//                scheduler.add(new SequentialAction(
//                        new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN)),
//                        new InstantAction(() -> {
//                            colorTransferFlag = false;
////                            dropFlag = false;
//                        })
//                ));
//
//            }
//
//            if(transferReady &&robot.colorSensor.getDistance(DistanceUnit.MM) < ThresholdDistanceSample && gamepad1.left_stick_y > 0.2){
//                scheduler.add( new SequentialAction(
//                new ParallelAction(
//                        new InstantAction(() -> new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_DROP)),
//                        new InstantAction(() -> new WristCommand(intake, IntakeSubsystem.WristState.SAMPLE_DROP)),
//                        new InstantAction(() -> new XExtensionCommand(intake, IntakeSubsystem.XExtensionState.HOME))
//                ),
//                        new SleepAction(0.25),
//                        new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_DROP)),
////                        new SleepAction(0.1),
//                        new InstantAction(()->transferReady = false)
//                ));
//            }
//
//            //TODO GRIPPER MODE
//            if (!intake.xextensionState.equals(IntakeSubsystem.XExtensionState.HOME)) {
//
//                if (gamepad1.y && !YFlag) {
//                    if (intake.wristState.equals(IntakeSubsystem.WristState.SAMPLE_PICK) || intake.wristState.equals(IntakeSubsystem.WristState.SAMPLE_DROP)) {
//                        scheduler.add(new SequentialAction(new InstantAction(() -> new WristCommand(intake, IntakeSubsystem.WristState.VERTICAL)),
//                                new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN))));
//
//                    } else if (intake.wristState.equals(IntakeSubsystem.WristState.VERTICAL)) {
//                        scheduler.add(new SequentialAction(new InstantAction(() -> new WristCommand(intake, IntakeSubsystem.WristState.SAMPLE_PICK)),
//                                new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN))));
//                    }
//                    YFlag = true;
//                } else if (!gamepad1.y) {
//                    YFlag = false;
//                }
//            }
//
//
//            //TODO======================================= SAMPLE TRANSFER =================================================
//
//
////
//
//            if (CG1.right_trigger > 0.3 && PG1.right_trigger > 0.3 && elevator.elevateState.equals(ElevatorSubsystem.ElevatorState.HOME)) {
//                scheduler.add(
//                        new SequentialAction(
//                                new ParallelAction(
//                                        new InstantAction(() -> new XExtensionCommand(intake, IntakeSubsystem.XExtensionState.HIGH)),
//                                        new InstantAction(() -> robot.intakeShoulder.setPosition(0.3978)),
//                                        new InstantAction(() -> robot.elbow.setPosition(0.772)),
//                                        new InstantAction(() -> new WristCommand(intake, IntakeSubsystem.WristState.INIT))
//                                ),
//                                new SleepAction(0.35),
//                                new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN)),
//                                new SleepAction(0.1),//25
//                                new ParallelAction(
//                                        new InstantAction(() -> new XExtensionCommand(intake, IntakeSubsystem.XExtensionState.HOME)),
//                                        new InstantAction(() -> new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_DROP)),
//                                        new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.INIT)),
//                                        new InstantAction(() -> autoSlowMode = false)
//                                )
//
//                        )
//                );
//
//            }
//
//            if (gamepad1.left_stick_button) {
//                autoSlowMode = false;
//            }
//
//            //Optimize side dropping
//            if (gamepad1.a && elevator.elevateState.equals(ElevatorSubsystem.ElevatorState.HOME)) {
//                scheduler.add(
//                        new SequentialAction(
//                                new InstantAction(() -> new XExtensionCommand(intake, IntakeSubsystem.XExtensionState.INIT)),
//                                new InstantAction(() -> {
//                                    robot.intakeShoulder.setPosition(Globals.shoudlerSampleSideDrop); //shoudlerSampleSideDrop
//                                    robot.elbow.setPosition(Globals.elbowSampleSideDrop); //elbowSampleSideDrop
//                                }),
//                                new SleepAction(0.1),
//                                new InstantAction(() -> {
//                                    robot.viper.setPosition(Globals.viperSideDrop); //viperSideDrop
//                                }),
//                                new SleepAction(0.2),
//                                new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN)),
//                                new SleepAction(0.2),
//                                new InstantAction(() -> new ViperCommand(intake, IntakeSubsystem.ViperState.INIT)),
//                                new SleepAction(0.15),
//                                new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_DROP)),
//                                new InstantAction(() -> new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_DROP)),
//                                new InstantAction(() -> new WristCommand(intake, IntakeSubsystem.WristState.INIT))
//
//                        )
//                );
//            }
//
//
//            //TODO======================================= SAMPLE DROP =================================================
//            if (specimen.armState.equals(SpecimenSubsystem.SpecimenArmState.SPECIMEN_PICK)) {
//
//                if (CG2.left_bumper && !PG2.left_bumper) {
//                    HighBasketFlag = !HighBasketFlag;
//                }
//
//                //TODO MANUAL LIFTER UP
//                if (gamepad1.b && robot.xExtension.getCurrentPosition() <= 2) {
//                    if (HighBasketFlag) {
//                        scheduler.add(new SequentialAction(
//                                new InstantAction(() -> autoSlowMode = false),
//                                new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN)),
//                                new SleepAction(0.2),
//                                new InstantAction(() -> new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_PREPICK)),
//                                new InstantAction(() -> new WristCommand(intake, IntakeSubsystem.WristState.SAMPLE_PICK)),
//                                new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.INIT)),
//                                new SleepAction(0.1),
//                                new InstantAction(() -> new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.CLOSE)),
//                                new InstantAction(() -> new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.LOW_BASKET)),
//                                new InstantAction(() -> new BucketCommand(specimen, SpecimenSubsystem.BucketState.DROP))
//                        ));
//                    } else {
//                        scheduler.add(new SequentialAction(
//                                new InstantAction(() -> autoSlowMode = false),
//                                new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN)),
//                                new SleepAction(0.2),
//                                new InstantAction(() -> new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_PREPICK)),
//                                new InstantAction(() -> new WristCommand(intake, IntakeSubsystem.WristState.SAMPLE_PICK)),
//                                new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.INIT)),
//                                new SleepAction(0.1),
//                                new InstantAction(() -> new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.CLOSE)),
//                                new InstantAction(() -> new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HIGH_BASKET)),
//                                new InstantAction(() -> new BucketCommand(specimen, SpecimenSubsystem.BucketState.DROP)),
//                                new InstantAction(() -> autoSlowMode = false)
//                        ));
//                    }
//
//                }
//
//                //TODO MANUAL LIFTER DOWN
//                if (gamepad1.dpad_down && !elevator.elevateState.equals(ElevatorSubsystem.ElevatorState.HOME)) {
////                    dropFlag = false;
//                    scheduler.add(new SequentialAction(
//                            new InstantAction(() -> autoSlowMode = false),
//                            TeleSampleScoreSeq.sampleScoreSeq(intake, specimen, elevator, 0.2)
//                    ));
//                    gamepad1.rumble(1, 1, 300);
//                }
//
//
//            }
//
//
////TODO=================================================== OPERATOR CONTROL ===============================================================================================
//
//            //LEFT RIGHT X Y LEFT AND RIGHT STCICK BUTTON
//            //TODO======================================= SPECIMEN ======================================================
//
//            if (elevator.elevateState.equals(ElevatorSubsystem.ElevatorState.HOME)) {
//
//                //TODO AUTO PICK
//                if ((robot.specimenColor.getDistance(DistanceUnit.MM) < ThresholdDistance) && (specimen.armState.equals(SpecimenSubsystem.SpecimenArmState.INIT) || specimen.armState.equals(SpecimenSubsystem.SpecimenArmState.SPECIMEN_PICK))) {
//
//                    scheduler.add(
//                            new SequentialAction(
//                                    SpecimenReadyToDrop(specimen)
//                            )
//                    );
//                }
//
//                //TODO MANUAL PICK
//                if (CG2.right_bumper && !PG2.right_bumper && (specimen.armState.equals(SpecimenSubsystem.SpecimenArmState.INIT) || specimen.armState.equals(SpecimenSubsystem.SpecimenArmState.SPECIMEN_PICK))) {
//                    scheduler.add(
//                            SpecimenReadyToDrop(specimen)
//                    );
//                }
//
//                //TODO MANUAL DROP
//                if (CG1.left_bumper && !PG1.left_bumper && specimen.armState.equals(SpecimenSubsystem.SpecimenArmState.SPECIMEN_PRE_DROP)) {
//                    scheduler.add(new SequentialAction(
//                            SpecimenDropSeqAction(specimen, intake, 0.25),//0.25B
//                            new InstantAction(() -> specimenDone = true),
//                            new InstantAction(() -> previousPosX = drive.pose.position.x)
//                    ));
//                }
//
//
//                //TODO AUTO SPECIMEN ARM INIT
//                if ((specimenDone && (currPosX - previousPosX <= -13))) {//tune this value
//                    scheduler.add(new ParallelAction(                                             /*SPECIMEN ARM AUTO INIT=PICK-POS*/
////
//                            new InstantAction(() -> new SpecimenGripCommand(specimen, SpecimenSubsystem.SpecimenGripState.GRIP_OPEN)),
//                            new InstantAction(() -> new SpecimenWristCommand(specimen, SpecimenSubsystem.SpecimenWristState.SPECIMEN_PICK)),
//                            new InstantAction(() -> new SpecimenArmCommand(specimen, SpecimenSubsystem.SpecimenArmState.SPECIMEN_PICK)),
//                            new InstantAction(() -> {
//                                specimenDone = false;
//                            })
//                    ));
//                }
//
//
//                //TODO MANUAL SPECIMEN ARM INIT
//                if ((gamepad2.a)) {//specimenDone &&
//                    scheduler.add(new ParallelAction(                                             //FOR FAST INIT
//                            new InstantAction(() -> new SpecimenGripCommand(specimen, SpecimenSubsystem.SpecimenGripState.GRIP_OPEN_TELE)),
//                            new InstantAction(() -> new SpecimenWristCommand(specimen, SpecimenSubsystem.SpecimenWristState.SPECIMEN_PICK)),
//                            new InstantAction(() -> new SpecimenArmCommand(specimen, SpecimenSubsystem.SpecimenArmState.SPECIMEN_PICK)),
//                            new InstantAction(() -> {
//                                specimenDone = false;
//                            })
//                    ));
//                }
//
//            }
//
//            //TODO=================================================== X-EXTENSION  ======================================================
//
//            if (CG2.right_trigger > 0.3 && !(PG2.right_trigger > 0.3)) {
//                if (xtendDebounce.seconds() >= xtendDebounceDelay) {
//                    xExtenCounter++;
//                }
//                if (intake.shoulderState.equals(IntakeSubsystem.ShoulderState.SAMPLE_PICK) || intake.shoulderState.equals(IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK)) {
//                    scheduler.add(new SequentialAction(
//                            new InstantAction(() -> new XExtensionCommand(intake, X_EXTENSION_PRESETS[xExtenCounter - 1]))
//                    ));
//                }
//
//            } else if (CG2.left_trigger > 0.3 && !(PG2.left_trigger > 0.3)) {
//                if (xtendDebounce.seconds() >= xtendDebounceDelay) {
//                    xExtenCounter--;
//                }
//                if (intake.shoulderState.equals(IntakeSubsystem.ShoulderState.SAMPLE_PICK) || intake.shoulderState.equals(IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK)) {
//                    scheduler.add(new SequentialAction(
//                            new InstantAction(() -> new XExtensionCommand(intake, X_EXTENSION_PRESETS[xExtenCounter - 1]))
//                    ));
//                }
//            }
//
//
//            if (xExtenCounter >= 4) {
//                xExtenCounter = 4;
//            }
//            if (xExtenCounter <= 1) {
//                xExtenCounter = 1;
//            }
//
//
//            //TODO==================================================== DRIVE ======================================================
//
//            if (gamepad1.right_stick_button) {                                                                      //Reset IMU
//                drive.navxMicro.initialize();
//            }
//
//            //TODO =============================== HANGER ===============================
//
//            if (gamepad2.dpad_up) {  //add if specimen arm-state pick else if sp drop follow diff seq
//                extendLowHangWithVelocity(lowHangUP, 3000);
//                scheduler.add(
//                        new SequentialAction(
//                                new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PICK)),
//                                new InstantAction(() -> new SpecimenArmCommand(specimen, SpecimenSubsystem.SpecimenArmState.SPECIMEN_DROP)),
//                                new SleepAction(0.3),
//                                new InstantAction(() -> new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HIGH_BASKET))//SAME VALUE AS BASKET
//                        ));
////                slowMode(false);
//            } else if (gamepad2.dpad_down) {
//                scheduler.add(new SequentialAction(
//                        new InstantAction(() -> extendLowHangWithVelocity(lowHangSafe, 3000)),
//                        new InstantAction(() -> new ClutchCommand(elevator, ElevatorSubsystem.CLutchState.HANG)),
//                        new InstantAction(() -> new BucketCommand(specimen, SpecimenSubsystem.BucketState.INIT)),
//                        new SleepAction(1),
//                        new InstantAction(() -> new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HANG)),
//                        new SleepAction(0.6),
//                        new InstantAction(() -> extendLowHangWithVelocity(800, 3000))
//
//                ));
//            }
//
////            if (gamepad2.right_stick_button) {
////                Actions.runBlocking(new SequentialAction(
////                        new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.CLOSE)),
////                        new SleepAction(0.2),
////                        new ParallelAction(
////                                new InstantAction(() -> new WristCommand(intake, IntakeSubsystem.WristState.SAMPLE_PICK)),
////                                new InstantAction(() -> intake.extendXtend(408, 1)),
////                                new InstantAction(() -> robot.bucket.setPosition(0.244)),
////                                new InstantAction(() -> robot.elbow.setPosition(0.656)),
////                                new InstantAction(() -> robot.intakeShoulder.setPosition(0.0056))
////                        ),
////                        new SleepAction(TEst),
////                        new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN))
////                ));
////            }
//


            //TODO ====================== CLUTCH ========================


            //TODO====================================================== TELEMETRY =====================================================


            printTeleopTelemetry();
            telemetry.update();
        }


    }


    public void AutoToInit(Gamepad gamepad1, Gamepad gamepad2) {
        gamepad1.rumble(1, 1, 400);
        gamepad2.rumble(1, 1, 400);

        if (gamepad1.dpad_up) {
            elevatorPos += 5;
        } else if (gamepad1.dpad_down) {
            elevatorPos -= 5;
        }

        if (gamepad1.left_bumper) {
            xExtensionPos += 5;
        } else if (gamepad1.right_bumper) {
            xExtensionPos -= 5;
        }
        if (gamepad1.a) {
            lowHangPos += 200;
        } else if (gamepad1.y) {
            lowHangPos -= 200;
        }

        if (gamepad1.back) {
            xExtensionPos = 0;
            elevatorPos = 0;
            lowHangPos = 0;
        }


        elevator.extendTo(elevatorPos, 1);
        intake.extendXExtension(xExtensionPos, 1);
        extendLowHang(lowHangPos);

        elevator.getPositionTelemetry(telemetry);
        intake.getPositionTelemetry(telemetry);
        telemetry.addLine("HANGER");
        telemetry.addData("LOW", robot.lowHanger.getCurrentPosition());
        telemetry.update();

    }

    public static List<Action> updateAction() {
        TelemetryPacket packet = new TelemetryPacket();
        List<Action> newActions = new ArrayList<>();

        for (Action action : scheduler) {
            if (action.run(packet)) {
                newActions.add(action);
            }
        }
        return newActions;
    }


    public void printTeleopTelemetry() {
        telemetry.addData("Condition", robot.colorSensor.getDistance(DistanceUnit.MM) < ThresholdDistanceSample && -gamepad1.left_stick_y < 0.2);
        telemetry.addData("CoLor", robot.colorSensor.getDistance(DistanceUnit.MM) < ThresholdDistanceSample);
        telemetry.addData("Color Val", robot.colorSensor.getDistance(DistanceUnit.MM));
        telemetry.addData("-gamepad", gamepad1.left_stick_y);
        telemetry.addData("BEAM BREAKER", robot.bucketBeam.getState());
        telemetry.addData("x", drive.pose.position.x);
        telemetry.addData("currPosX", currPosX);
        telemetry.addData("prevPosX", previousPosX);
        telemetry.addData("Differnce", currPosX - previousPosX);
        telemetry.addData("EXTENSION STATE: ", intake.xextensionState);
        telemetry.addData("EXTENSION COUNTER: ", xExtenCounter);
        telemetry.addData("X_CURRENT", robot.xExtension.getCurrent(CurrentUnit.AMPS));
        telemetry.addLine();
        telemetry.addLine("SESNORS");
        telemetry.addData("Specimen Distance", robot.specimenColor.getDistance(DistanceUnit.MM));
        telemetry.addData("BUCKET BEAM IN", robot.bucketBeam.getState());
        telemetry.addLine();
        telemetry.addLine("ELEVATOR TELEMETRY");
        elevator.getTelemetry(telemetry);
        telemetry.addLine();
        telemetry.addLine("INTAKE STATES");
        telemetry.addData("INTAKE SHOULDER STATE", intake.shoulderState);
        telemetry.addData("SHOULDER POS", robot.intakeShoulder.getPosition());
        telemetry.addData("INTAKE ELBOW STATE", intake.elbowState);
        telemetry.addData("ELBOW POS", robot.elbow.getPosition());
        telemetry.addData("INTAKE WRIST STATE", intake.wristState);
        telemetry.addData("WRIST POS", robot.wrist.getPosition());

        telemetry.addLine();
        telemetry.addData("HANGER LOW: ", robot.lowHanger.getCurrentPosition());
        telemetry.addData("clutchState :", ElevatorSubsystem.cluctchState);

    }


    public void extendLowHang(int targetPos) {
        robot.lowHanger.setTargetPosition(targetPos);
        robot.lowHanger.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        robot.lowHanger.setPower(1);
    }

    public void extendLowHangWithVelocity(int targetPos, int velocity) {
        robot.lowHanger.setTargetPosition(targetPos);
        robot.lowHanger.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        robot.lowHanger.setVelocity(velocity);
    }


}

