package org.firstinspires.ftc.teamcode.AllNewAuto.BlueSample.AfterINDIA;

import com.acmerobotics.roadrunner.AccelConstraint;
import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.AngularVelConstraint;
import com.acmerobotics.roadrunner.InstantAction;
import com.acmerobotics.roadrunner.MinVelConstraint;
import com.acmerobotics.roadrunner.ParallelAction;
import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.ProfileAccelConstraint;
import com.acmerobotics.roadrunner.SequentialAction;
import com.acmerobotics.roadrunner.SleepAction;
import com.acmerobotics.roadrunner.TranslationalVelConstraint;
import com.acmerobotics.roadrunner.Vector2d;
import com.acmerobotics.roadrunner.VelConstraint;
import com.acmerobotics.roadrunner.ftc.Actions;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.MecanumDrive;
import org.firstinspires.ftc.teamcode.Sequences.KSleep;
import org.firstinspires.ftc.teamcode.VisionUtils.LimeLightUtils;
import org.firstinspires.ftc.teamcode.hardware.Globals;
import org.firstinspires.ftc.teamcode.hardware.RobotHardware;
import org.firstinspires.ftc.teamcode.instantcommands.BucketCommand;
import org.firstinspires.ftc.teamcode.instantcommands.BucketFlapCommand;
import org.firstinspires.ftc.teamcode.instantcommands.ClutchCommand;
import org.firstinspires.ftc.teamcode.instantcommands.ElbowCommand;
import org.firstinspires.ftc.teamcode.instantcommands.ElevatorCommand;
import org.firstinspires.ftc.teamcode.instantcommands.IntakeGripperCommand;
import org.firstinspires.ftc.teamcode.instantcommands.ShoulderCommand;
import org.firstinspires.ftc.teamcode.instantcommands.SpecimenGripCommand;
import org.firstinspires.ftc.teamcode.instantcommands.ViperCommand;
import org.firstinspires.ftc.teamcode.instantcommands.WristCommand;
import org.firstinspires.ftc.teamcode.instantcommands.XExtensionCommand;
import org.firstinspires.ftc.teamcode.subsystem.ElevatorSubsystem;
import org.firstinspires.ftc.teamcode.subsystem.IntakeSubsystem;
import org.firstinspires.ftc.teamcode.subsystem.SpecimenSubsystem;
import org.opencv.core.Point;

import java.io.DataOutput;
import java.util.Arrays;

//SAFE KO FIX KARNE K LIYE --DAMPING WALA H CHECK KARNA H ACCHESE
//SAFE 2 KA COPY H YE
@Deprecated
@Disabled

@Autonomous(group = "SAMPLE AUTO", name = "🔵 Sample SAFE ")
public class Blue_Sample__SUSSS_SAFEEEE extends LinearOpMode {

    //TODO PRESET POSES

    private Vector2d PRE_FIRST_PICK = new Vector2d(-58.5, -53);

    /*NEVER CHANGE Y POSE JUST ALTER EXTESNION FOR 2ND & 3RD */
    private int SEC_PICK_Y = 990;
    private Vector2d SEC_PICK = new Vector2d(-64, -52);//52

    private int THIRD_PICK_Y = 1000;
    private Vector2d THIRD_PICK = new Vector2d(-65.5, -51);

    //TODO LL POSES
    private static int LL_DETECT_TIME = 300;
    //LL SUBMERSSIBLE POSES
    private Pose2d LL_Pick1 = new Pose2d(-24.1, -12, Math.toRadians(0));
    private Pose2d LL_Pick2 = new Pose2d(-24.01, -9, Math.toRadians(0));
    private Pose2d LL_Pick3 = new Pose2d(-24.001, -7, Math.toRadians(0));
    private Pose2d LL_Pick4 = new Pose2d(-24.0001, -5.5, Math.toRadians(0));

    //LL BUCKET POSES
    private Pose2d LL_score1 = new Pose2d(-53.0001, -58, Math.toRadians(50));
    private Pose2d LL_score2 = new Pose2d(-53.001, -58, Math.toRadians(50));
    private Pose2d LL_score3 = new Pose2d(-53.01, -58, Math.toRadians(50));
    private Pose2d LL_score4 = new Pose2d(-53.1, -58, Math.toRadians(50));


    private final RobotHardware robot = RobotHardware.getInstance();
    //Subsystems
    IntakeSubsystem intake = null;
    SpecimenSubsystem specimen = null;
    ElevatorSubsystem elevator = null;
    //Drive
    private MecanumDrive drive = null;

    //TODO  LIME-LIGHT STUFF BEGINS =========================================================================================================================
    private boolean orient = false;
    private Point position = new Point(0, -1);
    public LimeLightUtils limeUtil = null;
    public static double state = 1;

    AccelConstraint baseAccelConstraint2 = new ProfileAccelConstraint(-45, 90);
    AccelConstraint baseAccelConstraint3 = new ProfileAccelConstraint(-45, 100);
    VelConstraint baseVelConstraint = new MinVelConstraint(Arrays.asList(new TranslationalVelConstraint(90), new AngularVelConstraint(Math.PI / 2)));


    @Override
    public void runOpMode() throws InterruptedException {
        robot.init(hardwareMap, telemetry);

        intake = new IntakeSubsystem(robot);
        specimen = new SpecimenSubsystem(robot);
        elevator = new ElevatorSubsystem(robot);
        limeUtil = new LimeLightUtils(hardwareMap);

        Pose2d startPose = new Pose2d(-41, -64, Math.toRadians(90));
        drive = new MecanumDrive(hardwareMap, startPose);

        Thread limelightThread = new Thread(() -> {
            while (opModeIsActive()) {
                limeUtil.clear_samples();
                limeUtil.filter_color(limeUtil.limelight3A.getLatestResult(), telemetry, "BlueYellow");
                synchronized (this) {
                    update_target_sample();
                    limeUtil.getExtYawWrist(position, orient, telemetry);
                }
                limeUtil.print_samples(telemetry);
                telemetry.update();
            }
        });

        //TODO ===============================================TRAJECTORIES =============================================================

        Action trajectoryAction = drive.actionBuilder(startPose)
                .afterTime(0, () -> {
                            new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK);
                            new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HIGH_BASKET);//ext
                            new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_PICK);
                            new ViperCommand(intake, IntakeSubsystem.ViperState.INIT);
                            Actions.runBlocking(new InstantAction(() -> robot.wrist.setPosition(0.52)));
                            Actions.runBlocking(new InstantAction(() -> robot.elbow.setPosition(0.136)));
                        }
                )
                //BUCKET STARTS MOVING **TIMING IS IMP**
                .afterTime(0.1, () -> new BucketCommand(specimen, SpecimenSubsystem.BucketState.AUTO_DROP_XTRA_SAFE))
                .afterTime(0.3, () -> {//MIGHT TUNE THIS IN COMP   0.3
                    new XExtensionCommand(intake, IntakeSubsystem.XExtensionState.EXTREME);
                })
                //BUCKET FINAL POSE AT TOP
                .afterTime(0.9, () -> new BucketCommand(specimen, SpecimenSubsystem.BucketState.AUTO_DROP_SAFE))
                .afterTime(1, () -> {//MIGHT TUNE THIS IN COMP
                    new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.SAFE);
                    Actions.runBlocking(new InstantAction(() -> robot.viper.setPosition(0.6128)));
                })
                //TODO PRELOAD DROP AND 1ST SAMPLE PICK    (Note AVOID CHANGING y MIGHT EFFECT DROPPING)
                .strafeToLinearHeading(PRE_FIRST_PICK, Math.toRadians(68))//(new Vector2d(-58.5, -52), Math.toRadians(68))
                .stopAndAdd(() -> {
                    Actions.runBlocking(new ParallelAction(
                            new SequentialAction(
                                    new SleepAction(0.05),
                                    new InstantAction(() -> new BucketCommand(specimen, SpecimenSubsystem.BucketState.AUTO_SAMPLE_TRANSFER)),
                                    new InstantAction(() -> new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HOME))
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
                                    new SleepAction(0.35),
                                    new InstantAction(() -> new ElbowCommand(intake, IntakeSubsystem.ElbowState.AUTO_SAMPLE_TRANSFER)),
                                    new SleepAction(0.1),
                                    new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN)),
                                    new ParallelAction(
                                            new InstantAction(() -> new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.CLOSE)),
                                            new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK))
                                    ),
                                    new SleepAction(0.05),
                                    new InstantAction(() -> new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HIGH_BASKET))
                            )
                    ));
                })
                .afterTime(0, () -> {
                    new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK);
                    new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_PICK);
                    new WristCommand(intake, IntakeSubsystem.WristState.SAMPLE_PICK);
                    Actions.runBlocking(new InstantAction(() -> intake.extendXtend(SEC_PICK_Y, 1)));
                })
                .afterTime(0.1, () -> {
                    Actions.runBlocking(new InstantAction(() -> robot.bucket.setPosition(0.62)));
                })
                //TODO 1ST SAMPLE SCORE AND 2ND SAMPLE PICK
                .strafeToLinearHeading(SEC_PICK, Math.toRadians(83.5))//-61, -52.5b    85  //OG-62.5, -52.5       //new Vector2d(-63, -52.5), Math.toRadians(82)
                .stopAndAdd(() -> {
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
                                            new InstantAction(() -> new WristCommand(intake, IntakeSubsystem.WristState.SAMPLE_PICK)),
                                            new InstantAction(() -> new ViperCommand(intake, IntakeSubsystem.ViperState.INIT)),
                                            new InstantAction(() -> new XExtensionCommand(intake, IntakeSubsystem.XExtensionState.AUTO_SAMPLE_TRANSFER)),
                                            new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.AUTO_SAMPLE_TRANSFER))
                                    ),
                                    new SleepAction(0.4),// 0.4
                                    new InstantAction(() -> new ElbowCommand(intake, IntakeSubsystem.ElbowState.AUTO_SAMPLE_TRANSFER)),
                                    new SleepAction(0.15),
                                    new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN)),
                                    new InstantAction(() -> new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.CLOSE)),
                                    new InstantAction(() -> new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HIGH_BASKET))
                            )
                    ));
                })
                .afterTime(0, () -> {
                    new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK);
                    new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_PICK);
                    Actions.runBlocking(new InstantAction(() -> robot.bucket.setPosition(0.62)));
                    Actions.runBlocking(new InstantAction(() -> intake.extendXtend(THIRD_PICK_Y, 1)));//TODO 3RD SAMPLE PICK Y

                })
                .afterTime(0.2, () -> {
                    Actions.runBlocking(
                            new SequentialAction(
                                    new InstantAction(() -> robot.viper.setPosition(0.7339)),
                                    new InstantAction(() -> intake.setWristWithViper(0.7, 0.7339))));
                })
//                //TODO 2ST SAMPLE SCORE AND 3ND SAMPLE PICK AND SCORE
//
                .strafeToLinearHeading(THIRD_PICK, Math.toRadians(95))//new Vector2d(-67, -51)
                .stopAndAdd(() -> {
                    Actions.runBlocking(new ParallelAction(
                            new SequentialAction(
                                    new SleepAction(0.3), //0.3 WORKING PERFECT
                                    new InstantAction(() -> new BucketCommand(specimen, SpecimenSubsystem.BucketState.AUTO_DROP_SAFE)),
                                    new SleepAction(0.2),
                                    new InstantAction(() -> new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.SAFE)),
                                    new SleepAction(0.3),//0.2
                                    new InstantAction(() -> new BucketCommand(specimen, SpecimenSubsystem.BucketState.AUTO_SAMPLE_TRANSFER)),
                                    new InstantAction(() -> new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HOME))
                            ),
                            new SequentialAction(
                                    new SleepAction(0.65),
                                    new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PICK)),
                                    new SleepAction(0.2),
                                    new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.CLOSE)),
                                    new SleepAction(0.25),
                                    new ParallelAction(
                                            //NOT ADDING WRIST SAMPLEPICK BCOZ DROPPING IS PERFECT
                                            new InstantAction(() -> new ViperCommand(intake, IntakeSubsystem.ViperState.INIT)),
                                            new InstantAction(() -> new XExtensionCommand(intake, IntakeSubsystem.XExtensionState.AUTO_SAMPLE_TRANSFER)),
                                            new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.AUTO_SAMPLE_TRANSFER))
                                    ),
                                    new SleepAction(0.4),//0.55CB
                                    new InstantAction(() -> new ElbowCommand(intake, IntakeSubsystem.ElbowState.AUTO_SAMPLE_TRANSFER)),
                                    new SleepAction(0.15),
                                    new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN)),
                                    new InstantAction(() -> new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.CLOSE)),
                                    new ParallelAction(
                                            new InstantAction(() -> new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HIGH_BASKET)),
                                            new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK))
                                    ),
                                    new InstantAction(() -> Actions.runBlocking(new InstantAction(() -> robot.bucket.setPosition(0.61)))),//new BucketCommand(specimen, SpecimenSubsystem.BucketState.AUTO_DROP_SAFE
                                    new SleepAction(0.7),
                                    new InstantAction(() -> new BucketCommand(specimen, SpecimenSubsystem.BucketState.AUTO_DROP_SAFE)),
                                    new SleepAction(0.2),
                                    new InstantAction(() -> new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.OPEN)),
                                    new SleepAction(0.25)//0.3
                            )
                    ));
                })
                .afterTime(0, () -> {
                    new BucketCommand(specimen, SpecimenSubsystem.BucketState.AUTO_SAMPLE_TRANSFER);
                    new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HOME);
                    new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.OPEN);
                    new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK);
                    new XExtensionCommand(intake, IntakeSubsystem.XExtensionState.HOME);
                    new WristCommand(intake, IntakeSubsystem.WristState.SAMPLE_PICK);
                })
                .afterTime(0.85, () -> {
                    new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.AUTO_SAMPLE_TRANSFER);//TODO CANT BE THIS NEED TO TAKE VALUE ELSE IT WILL PUSH BUCKET.
                    new XExtensionCommand(intake, IntakeSubsystem.XExtensionState.HOME);
                    new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_PICK);
                })
                .setReversed(true)
                .setTangent(Math.toRadians(60))
                //TODO 1ST LIME PICK FROM SUBMERSSIBLE
                .splineToLinearHeading(LL_Pick1, Math.toRadians(30), null, baseAccelConstraint2)//10
                .build();


        if (opModeInInit()) {
            telemetry.addLine("ROBOT INIT MODE");
            Actions.runBlocking(new SequentialAction(
                    new InstantAction(() -> new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.CLOSE)),
                    new SleepAction(0.6),
                    new InstantAction(() -> new ClutchCommand(elevator, ElevatorSubsystem.CLutchState.INIT)),

                    new InstantAction(() -> new SpecimenGripCommand(specimen, SpecimenSubsystem.SpecimenGripState.GRIP_CLOSE)),
                    new InstantAction(() -> new ViperCommand(intake, IntakeSubsystem.ViperState.INIT)),
                    new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN)),
                    new InstantAction(() -> new ElbowCommand(intake, IntakeSubsystem.ElbowState.INIT)),
                    new InstantAction(() -> new WristCommand(intake, IntakeSubsystem.WristState.SAMPLE_PICK)),
                    new InstantAction(() -> new XExtensionCommand(intake, IntakeSubsystem.XExtensionState.HOME)),
                    new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_DROP))

            ));

        }
        telemetry.setMsTransmissionInterval(100);
        limeUtil.limelight3A.pipelineSwitch(0);
        state = 1;
        waitForStart();
        limeUtil.limelight3A.start();
        limelightThread.start();


        while (opModeIsActive() && !isStopRequested()) {

            if (state == 1) {
                Actions.runBlocking(new SequentialAction(
                        trajectoryAction
                ));
                state = 99;
            }

            if (state == 2) {
                sleep(LL_DETECT_TIME);//300
                synchronized (this) {
                    Actions.runBlocking(
                            new SequentialAction(
                                    new InstantAction(() -> intake.extendXExtension(limeUtil.ext_target, 1)),
                                    new ParallelAction(
                                            new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN)),
                                            new InstantAction(() -> intake.setWrist(limeUtil.wrist_target)),
                                            new InstantAction(() -> intake.setShoulder(Globals.shoulderSamplePrePick)),
                                            new InstantAction(() -> intake.setElbow(Globals.elbowSamplePrePick)),
                                            new InstantAction(() -> intake.setViper(limeUtil.viper_target))
                                    ),
                                    new SleepAction(0.5),//0.4
                                    new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PICK)),
                                    new InstantAction(() -> robot.elbow.setPosition(0.12)),//new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_PICK)
                                    new SleepAction(0.15),//0.125
                                    new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.CLOSE)),
                                    new SleepAction(0.2)
                            ));
                    state = 3;
                }
            }
            //TODO GOING TO SCORE 1ST LLSAMPLE AND RETURN TO PICK 2ND LLSAMPLE
            Action LLbucketDrop1 = drive.actionBuilder(drive.pose)
                    .afterTime(0, () -> {
                        new ViperCommand(intake, IntakeSubsystem.ViperState.INIT);
                        Actions.runBlocking(
                                new ParallelAction(
                                        new InstantAction(() -> new WristCommand(intake, IntakeSubsystem.WristState.SAMPLE_PICK)),
                                        new InstantAction(() -> new XExtensionCommand(intake, IntakeSubsystem.XExtensionState.AUTO_SAMPLE_TRANSFER)),
                                        new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.AUTO_SAMPLE_TRANSFER)),
                                        new InstantAction(() -> new ElbowCommand(intake, IntakeSubsystem.ElbowState.AUTO_SAMPLE_TRANSFER))
                                ));
                    })
                    .afterTime(0.4, () -> {
                        new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN);
                        new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.CLOSE);
                    })
                    .afterTime(0.5, () -> {
                        new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK);
                        new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_PICK);
                    })
                    .afterTime(0.6, () -> {
                        new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HIGH_BASKET_EXT);

                    })
                    .afterTime(0.9, () -> {
                        new BucketCommand(specimen, SpecimenSubsystem.BucketState.AUTO_DROP_SAFE);
                    })
                    .setTangent(Math.toRadians(-170))
                    .splineToLinearHeading(LL_score1, Math.toRadians(-120), null, baseAccelConstraint2)//-53.2001, -55
                    .stopAndAdd(() -> new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.OPEN))

                    //TODO SUBMERSSIBLE TRAJECTORY FOR 2ND LLSAMPLE PICK
                    .setReversed(false)
                    .afterTime(0.1, () -> {
                        Actions.runBlocking(new InstantAction(() -> robot.bucket.setPosition(0.244)));
                        new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HOME);
                        new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.OPEN);
                        new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK);
                        new XExtensionCommand(intake, IntakeSubsystem.XExtensionState.HOME);
                        new WristCommand(intake, IntakeSubsystem.WristState.SAMPLE_PICK);
                    })
                    .afterTime(0.9, () -> {
                        Actions.runBlocking(new InstantAction(() -> robot.intakeShoulder.setPosition(0.0056)));
                        new XExtensionCommand(intake, IntakeSubsystem.XExtensionState.HOME);
                        new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_PICK);
                    })
                    .setTangent(Math.toRadians(80))
                    .splineToLinearHeading(LL_Pick2, Math.toRadians(10), null, baseAccelConstraint2)//10
                    .build();


            if (state == 3) {
                Actions.runBlocking(new SequentialAction(
                                LLbucketDrop1
                        )
                );
                state = 4;
            }
            if (state == 4) {
                sleep(LL_DETECT_TIME);//400Best
                synchronized (this) {
                    Actions.runBlocking(
                            new SequentialAction(
                                    new InstantAction(() -> intake.extendXExtension(limeUtil.ext_target, 1)),
                                    new ParallelAction(
                                            new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN)),
                                            new InstantAction(() -> intake.setWrist(limeUtil.wrist_target)),
                                            new InstantAction(() -> intake.setShoulder(Globals.shoulderSamplePrePick)),
                                            new InstantAction(() -> intake.setElbow(Globals.elbowSamplePrePick)),
                                            new InstantAction(() -> intake.setViper(limeUtil.viper_target))
                                    ),
                                    new SleepAction(0.5),//0.4
                                    new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PICK)),
                                    new InstantAction(() -> robot.elbow.setPosition(0.12)),//new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_PICK)
                                    new SleepAction(0.15),//0.125
                                    new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.CLOSE)),
                                    new SleepAction(0.2)
                            ));
                    state = 5;
                }
            }
            //TODO GOING TO SCORE 2ND LLSAMPLE AND RETURN TO PICK 3RD LLSAMPLE
            Action LLbucketDrop2 = drive.actionBuilder(drive.pose)
                    .afterTime(0, () -> {
                        new ViperCommand(intake, IntakeSubsystem.ViperState.INIT);
                        Actions.runBlocking(
                                new ParallelAction(
                                        new InstantAction(() -> new WristCommand(intake, IntakeSubsystem.WristState.SAMPLE_PICK)),
                                        new InstantAction(() -> new XExtensionCommand(intake, IntakeSubsystem.XExtensionState.AUTO_SAMPLE_TRANSFER)),
                                        new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.AUTO_SAMPLE_TRANSFER)),
                                        new InstantAction(() -> new ElbowCommand(intake, IntakeSubsystem.ElbowState.AUTO_SAMPLE_TRANSFER))
                                ));
                    })
                    .afterTime(0.4, () -> {
                        new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN);
                        new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.CLOSE);
                    })
                    .afterTime(0.5, () -> {
                        new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK);
                        new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_PICK);
                    })
                    .afterTime(0.6, () -> {
                        new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HIGH_BASKET_EXT);

                    })
                    .afterTime(0.9, () -> {
                        new BucketCommand(specimen, SpecimenSubsystem.BucketState.AUTO_DROP_SAFE);
                    })
                    .setTangent(Math.toRadians(-170))
                    .splineToLinearHeading(LL_score2, Math.toRadians(-120), null, baseAccelConstraint2)//-53.2001, -55
                    .stopAndAdd(() -> new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.OPEN))

                    //TODO SUBMERSSIBLE TRAJECTORY FOR 3RD LLSAMPLE PICK
                    .setReversed(false)
                    .afterTime(0.1, () -> {
                        Actions.runBlocking(new InstantAction(() -> robot.bucket.setPosition(0.244)));
                        new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HOME);
                        new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.OPEN);
                        new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK);
                        new XExtensionCommand(intake, IntakeSubsystem.XExtensionState.HOME);
                        new WristCommand(intake, IntakeSubsystem.WristState.SAMPLE_PICK);
                    })
                    .afterTime(0.9, () -> {
                        Actions.runBlocking(new InstantAction(() -> robot.intakeShoulder.setPosition(0.0056)));
                        new XExtensionCommand(intake, IntakeSubsystem.XExtensionState.HOME);
                        new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_PICK);
                    })
                    .setTangent(Math.toRadians(80))
                    .splineToLinearHeading(LL_Pick3, Math.toRadians(10), null, baseAccelConstraint2)//10
                    .build();

            if (state == 5) {
                Actions.runBlocking(new SequentialAction(
                                LLbucketDrop2
                        )
                );
                state = 6;
            }
            if (state == 6) {
                sleep(LL_DETECT_TIME);//400
                synchronized (this) {
                    Actions.runBlocking(
                            new SequentialAction(
                                    new InstantAction(() -> intake.extendXExtension(limeUtil.ext_target, 1)),
                                    new ParallelAction(
                                            new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN)),
                                            new InstantAction(() -> intake.setWrist(limeUtil.wrist_target)),
                                            new InstantAction(() -> intake.setShoulder(Globals.shoulderSamplePrePick)),
                                            new InstantAction(() -> intake.setElbow(Globals.elbowSamplePrePick)),
                                            new InstantAction(() -> intake.setViper(limeUtil.viper_target))
                                    ),
                                    new SleepAction(0.5),//0.4
                                    new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PICK)),
                                    new InstantAction(() -> robot.elbow.setPosition(0.12)),//new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_PICK)
                                    new SleepAction(0.15),//0.125
                                    new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.CLOSE)),
                                    new SleepAction(0.2)
                            ));
                    state = 7;
                }
            }

            //TODO GOING TO SCORE 2ND LLSAMPLE AND RETURN TO PICK 3RD LLSAMPLE
            Action LLbucketDrop3 = drive.actionBuilder(drive.pose)
                    .afterTime(0, () -> {
                        new ViperCommand(intake, IntakeSubsystem.ViperState.INIT);
                        Actions.runBlocking(
                                new ParallelAction(
                                        new InstantAction(() -> new WristCommand(intake, IntakeSubsystem.WristState.SAMPLE_PICK)),
                                        new InstantAction(() -> new XExtensionCommand(intake, IntakeSubsystem.XExtensionState.AUTO_SAMPLE_TRANSFER)),
                                        new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.AUTO_SAMPLE_TRANSFER)),
                                        new InstantAction(() -> new ElbowCommand(intake, IntakeSubsystem.ElbowState.AUTO_SAMPLE_TRANSFER))
                                ));
                    })
                    .afterTime(0.4, () -> {
                        new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN);
                        new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.CLOSE);
                    })
                    .afterTime(0.5, () -> {
                        new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK);
                        new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_PICK);
                    })
                    .afterTime(0.6, () -> {
                        new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HIGH_BASKET_EXT);

                    })
                    .afterTime(0.9, () -> {
                        new BucketCommand(specimen, SpecimenSubsystem.BucketState.AUTO_DROP_SAFE);
                    })
                    .setTangent(Math.toRadians(-170))
                    .splineToLinearHeading(LL_score3, Math.toRadians(-120), null, baseAccelConstraint2)//-53.2001, -55
                    .stopAndAdd(() -> new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.OPEN))

                    //TODO SUBMERSSIBLE TRAJECTORY FOR 3RD LLSAMPLE PICK
                    .setReversed(false)
                    .afterTime(0.1, () -> {
                        Actions.runBlocking(new InstantAction(() -> robot.bucket.setPosition(0.244)));
                        new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HOME);
                        new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.OPEN);
                        new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK);
                        new XExtensionCommand(intake, IntakeSubsystem.XExtensionState.HOME);
                        new WristCommand(intake, IntakeSubsystem.WristState.SAMPLE_PICK);
                    })
                    .afterTime(0.9, () -> {
                        Actions.runBlocking(new InstantAction(() -> robot.intakeShoulder.setPosition(0.0056)));
                        new XExtensionCommand(intake, IntakeSubsystem.XExtensionState.HOME);
                        new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_PICK);
                    })
                    .setTangent(Math.toRadians(80))
                    .splineToLinearHeading(LL_Pick4, Math.toRadians(10), null, baseAccelConstraint2)//10
                    .build();

            if (state == 7) {
                Actions.runBlocking(new SequentialAction(LLbucketDrop3));
                state = 8;
            }
            if (state == 8) {
                sleep(LL_DETECT_TIME);//400
                synchronized (this) {
                    Actions.runBlocking(
                            new SequentialAction(
                                    new InstantAction(() -> intake.extendXExtension(limeUtil.ext_target, 1)),
                                    new ParallelAction(
                                            new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN)),
                                            new InstantAction(() -> intake.setWrist(limeUtil.wrist_target)),
                                            new InstantAction(() -> intake.setShoulder(Globals.shoulderSamplePrePick)),
                                            new InstantAction(() -> intake.setElbow(Globals.elbowSamplePrePick)),
                                            new InstantAction(() -> intake.setViper(limeUtil.viper_target))
                                    ),
                                    new SleepAction(0.5),//0.4
                                    new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PICK)),
                                    new InstantAction(() -> robot.elbow.setPosition(0.12)),//new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_PICK)
                                    new SleepAction(0.15),//0.125
                                    new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.CLOSE)),
                                    new SleepAction(0.2)
                            ));
                    state = 9;
                }
            }
            //TODO GOING TO SCORE 2ND LLSAMPLE AND RETURN TO PICK 3RD LLSAMPLE
            Action LL_Drop_4_PARK = drive.actionBuilder(drive.pose)
                    .afterTime(0, () -> {
                        new ViperCommand(intake, IntakeSubsystem.ViperState.INIT);
                        Actions.runBlocking(
                                new ParallelAction(
                                        new InstantAction(() -> new WristCommand(intake, IntakeSubsystem.WristState.SAMPLE_PICK)),
                                        new InstantAction(() -> new XExtensionCommand(intake, IntakeSubsystem.XExtensionState.AUTO_SAMPLE_TRANSFER)),
                                        new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.AUTO_SAMPLE_TRANSFER)),
                                        new InstantAction(() -> new ElbowCommand(intake, IntakeSubsystem.ElbowState.AUTO_SAMPLE_TRANSFER))));
                    })
                    .afterTime(0.4, () -> {
                        new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN);
                        new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.CLOSE);
                    })
                    .afterTime(0.5, () -> {
                        new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK);
                        new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_PICK);
                    })
                    .afterTime(0.6, () -> {
                        new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HIGH_BASKET_EXT);
                    })
                    .afterTime(0.9, () -> {
                        new BucketCommand(specimen, SpecimenSubsystem.BucketState.AUTO_DROP_SAFE);
                    })
                    .setTangent(Math.toRadians(-170))
                    .splineToLinearHeading(LL_score4, Math.toRadians(-120), baseVelConstraint, baseAccelConstraint3)//-53.2001, -55
                    .stopAndAdd(() -> new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.OPEN))

                    //TODO SUBMERSSIBLE TRAJECTORY FOR 3RD LLSAMPLE PICK
                    .setReversed(false)
                    .afterTime(0.1, () -> {
                        Actions.runBlocking(new InstantAction(() -> robot.bucket.setPosition(0.244)));
                        new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HOME);
                        new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.OPEN);
                        new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK);
                        new XExtensionCommand(intake, IntakeSubsystem.XExtensionState.HOME);
                        new WristCommand(intake, IntakeSubsystem.WristState.SAMPLE_PICK);
                    })
                    .afterTime(0.9, () -> {
                        Actions.runBlocking(new InstantAction(() -> robot.intakeShoulder.setPosition(0.0056)));
                        new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_PICK);
                    })
                    .setTangent(Math.toRadians(80))
                    .splineToLinearHeading(LL_Pick4, Math.toRadians(10), baseVelConstraint, baseAccelConstraint3)//10
                    .build();

            if (state == 9) {
                Actions.runBlocking(new SequentialAction(
                                LL_Drop_4_PARK
                        )
                );
                state = 10;

            }


            if (state == 10) {
//                sleep(200);
                limelightThread.interrupt();
                state = 11;
            }


        }
    }

    private void update_target_sample() {
        try {
            if (!limeUtil.relevantSamples.isEmpty()) {
                position = limeUtil.relevantSamples.get(0).field_pos;
                orient = limeUtil.relevantSamples.get(0).orientation;
//                pos = orient ? Globals.vertical : Globals.horizontal;
            }

        } catch (Exception e) {
            telemetry.addData("No samples to add ", e);
        }
    }

}


/*BEST BUCKET DROP TILL NOW
 Action bucketDrop3 = drive.actionBuilder(buckDropPose3)
                .afterTime(0, () -> {
                    new WristCommand(intake, IntakeSubsystem.WristState.SAMPLE_PICK);
                    new ViperCommand(intake, IntakeSubsystem.ViperState.INIT);
                    Actions.runBlocking(new ParallelAction(
                            new InstantAction(() -> intake.extendXtend(408, 1)),
                            new InstantAction(() -> robot.intakeShoulder.setPosition(0.0056)),
                            new InstantAction(() -> robot.elbow.setPosition(0.656))
                    ));
                })
                .afterTime(0.4, () -> {
                    new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN);
                    new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.CLOSE);
                })
                .afterTime(0.5, () -> {
                    new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_PICK);
                })
                .afterTime(0.6, () -> {
                    new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HIGH_BASKET_EXT);
                    new BucketCommand(specimen, SpecimenSubsystem.BucketState.AUTO_DROP_SAFE);
                })

                .setTangent(Math.toRadians(-170))
                .splineToLinearHeading(new Pose2d(-53.001, -56, Math.toRadians(50)), Math.toRadians(-120), null, baseAccelConstraint2)//-53.2001, -55
                .stopAndAdd(() -> new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.SAFE))
//                .waitSeconds(0.15)//0.3CB
                //below part not needed
//                .afterTime(0.1, () -> {
//                    new BucketCommand(specimen, SpecimenSubsystem.BucketState.INIT);
//                    new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HOME);
//                    new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.OPEN);
//
//                })
                .build();

 */