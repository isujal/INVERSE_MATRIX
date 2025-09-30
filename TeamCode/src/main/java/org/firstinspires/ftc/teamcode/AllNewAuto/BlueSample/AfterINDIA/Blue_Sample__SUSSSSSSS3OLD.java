//day 21-03-25 1+3 90% consis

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
import org.opencv.core.Mat;
import org.opencv.core.Point;

import java.util.Arrays;

@Deprecated
@Disabled

@Autonomous(group = "SAMPLE AUTO", name = "🔵 Sample SUSSSSSSS3OLD ")
public class Blue_Sample__SUSSSSSSS3OLD extends LinearOpMode {
    // TODO REPLACE ELBOW STATE FROM GRIP MODE TO SAMPLE PICK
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

    public Action bucketDrop;

    public Action submersibleTraj;

    public static Action ParkingTraj;


    private double increment = 0;
    static boolean LimePick = false;

    AccelConstraint baseAccelConstraint2 = new ProfileAccelConstraint(-45, 90);
    AccelConstraint baseAccelConstraint3 = new ProfileAccelConstraint(-45, 100);
    VelConstraint baseVelConstraint = new MinVelConstraint(Arrays.asList(
            new TranslationalVelConstraint(90),
            new AngularVelConstraint(Math.PI / 2)
    ));
    public static double sliderTimer = 0.05;//0.1B
    public static double sliderUp = 0.4;//0.1B
    public static double sliderDOwn = 0.4;//0.1B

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
                            new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HIGH_BASKET_EXT);
                            new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_PICK);
                            new ViperCommand(intake, IntakeSubsystem.ViperState.INIT);
                            Actions.runBlocking(new InstantAction(() -> robot.wrist.setPosition(0.52)));
                            Actions.runBlocking(new InstantAction(() -> robot.elbow.setPosition(0.136)));
                        }
                )
                .afterTime(0.3, () -> {//MIGHT TUNE THIS IN COMP
                    Actions.runBlocking(new InstantAction(() -> robot.bucket.setPosition(0.75)));
                    new XExtensionCommand(intake, IntakeSubsystem.XExtensionState.EXTREME);
                })
                .afterTime(1, () -> {//MIGHT TUNE THIS IN COMP
                    new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.OPEN);
                    Actions.runBlocking(new InstantAction(() -> robot.viper.setPosition(0.6128)));
                })
                //TODO PRELOAD DROP AND 1ST SAMPLE PICK    (Note AVOID CHANGING y MIGHT EFFECT DROPPING)
                .strafeToLinearHeading(new Vector2d(-58.5, -52), Math.toRadians(68))//(new Vector2d(-58.5, -53), Math.toRadians(68))
                .stopAndAdd(() -> {
                    Actions.runBlocking(new ParallelAction(
                            new SequentialAction(
                                    new SleepAction(0.05), //MIGHT REMOVE THIS
                                    new InstantAction(() -> new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HOME)),
                                    new InstantAction(() -> new BucketCommand(specimen, SpecimenSubsystem.BucketState.AUTO_SAMPLE_TRANSFER))
                            ),
                            new SequentialAction(
                                    new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PICK)),
                                    new SleepAction(0.2),
                                    new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.CLOSE)),
                                    new SleepAction(0.25),
                                    new ParallelAction(
                                            new InstantAction(() -> new WristCommand(intake, IntakeSubsystem.WristState.SAMPLE_PICK)), //ADDED HOME
                                            new InstantAction(() -> new ViperCommand(intake, IntakeSubsystem.ViperState.INIT)),
                                            new InstantAction(() -> new XExtensionCommand(intake, IntakeSubsystem.XExtensionState.AUTO_SAMPLE_TRANSFER)),
                                            new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.AUTO_SAMPLE_TRANSFER))
                                    ),
                                    new SleepAction(0.35),
                                    new InstantAction(() -> new ElbowCommand(intake, IntakeSubsystem.ElbowState.AUTO_SAMPLE_TRANSFER)),
                                    new SleepAction(0.15),
                                    new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN)),
                                    new InstantAction(() -> new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.CLOSE)),
                                    new InstantAction(() -> new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HIGH_BASKET_EXT))
                            )
                    ));
                })  .stopAndAdd(() -> {
                    Actions.runBlocking(new ParallelAction(
                            new SequentialAction(
                                    new SleepAction(0.05), //MIGHT REMOVE THIS
                                    new InstantAction(() -> new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HOME)),
                                    new InstantAction(() -> new BucketCommand(specimen, SpecimenSubsystem.BucketState.AUTO_SAMPLE_TRANSFER))
                            ),
                            new SequentialAction(
                                    new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PICK)),
                                    new SleepAction(0.2),
                                    new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.CLOSE)),
                                    new SleepAction(0.25),
                                    new ParallelAction(
                                            new InstantAction(() -> new WristCommand(intake, IntakeSubsystem.WristState.SAMPLE_PICK)), //ADDED HOME
                                            new InstantAction(() -> new ViperCommand(intake, IntakeSubsystem.ViperState.INIT)),
                                            new InstantAction(() -> new XExtensionCommand(intake, IntakeSubsystem.XExtensionState.AUTO_SAMPLE_TRANSFER)),
                                            new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.AUTO_SAMPLE_TRANSFER))
                                    ),
                                    new SleepAction(0.35),
                                    new InstantAction(() -> new ElbowCommand(intake, IntakeSubsystem.ElbowState.AUTO_SAMPLE_TRANSFER)),
                                    new SleepAction(0.15),
                                    new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN)),
                                    new InstantAction(() -> new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.CLOSE)),
                                    new InstantAction(() -> new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HIGH_BASKET_EXT))
                            )
                    ));
                })
                .afterTime(0, () -> {
                    new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK);
                    new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_PICK);
                    Actions.runBlocking(new InstantAction(() -> intake.extendXtend(970, 1)));
                })
                .afterTime(0.36, () -> {
                    Actions.runBlocking(
                            new InstantAction(() -> robot.bucket.setPosition(0.75)));
                })

                //TODO 2nd spike mark
                .strafeToLinearHeading(new Vector2d(-64, -53), Math.toRadians(83.5))//-61, -52.5b    85  //OG-62.5, -52.5       //new Vector2d(-63, -52.5), Math.toRadians(82)
                .stopAndAdd(() -> {
                    Actions.runBlocking(new ParallelAction(
                            new SequentialAction(
                                    new SleepAction(0.3),//0.45CB time req to go up add flap open here
                                    new InstantAction(() -> new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.OPEN)),
                                    new SleepAction(0.1),
                                    new InstantAction(() -> new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HOME)),
                                    new InstantAction(() -> new BucketCommand(specimen, SpecimenSubsystem.BucketState.AUTO_SAMPLE_TRANSFER))
                            ),
                            new SequentialAction(
                                    new SleepAction(0.4),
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
                                    new SleepAction(0.25),//0.3 BEST Tune
                                    new InstantAction(() -> new ElbowCommand(intake, IntakeSubsystem.ElbowState.AUTO_SAMPLE_TRANSFER)),
                                    new SleepAction(0.15),
                                    new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN)),
                                    new InstantAction(() -> new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.CLOSE)),
                                    new InstantAction(() -> new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HIGH_BASKET_EXT))
                            )
                    ));
                })
                .afterTime(0, () -> {
                    new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK);
                    new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_PICK);
                    Actions.runBlocking(new InstantAction(() -> intake.extendXtend(1000, 1)));//TODO 3RD SAMPLE PICK Y
                })
                .afterTime(0.36, () -> {
                    Actions.runBlocking(
                            new SequentialAction(
                                    new InstantAction(() -> robot.bucket.setPosition(0.75)),
                                    new InstantAction(() -> robot.viper.setPosition(0.7339)),
                                    new InstantAction(() -> intake.setWristWithViper(0.7, 0.7339))));
                })

//                //TODO 3rd spike mark
                .strafeToLinearHeading(new Vector2d(-65.5, -51), Math.toRadians(95))//new Vector2d(-67, -51)
                .stopAndAdd(() -> {
                    Actions.runBlocking(new ParallelAction(
                            new SequentialAction(
                                    new SleepAction(0.3),//0.3 RISKY BUT WORKS//0.45ES
                                    new InstantAction(() -> new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.OPEN)),
                                    new SleepAction(0.1),
                                    new InstantAction(() -> new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HOME)),
                                    new InstantAction(() -> robot.bucket.setPosition(0.244))
                            ),
                            new SequentialAction(
                                    new SleepAction(sliderDOwn),
                                    new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PICK)),
                                    new SleepAction(0.2),
                                    new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.CLOSE)),
                                    new SleepAction(0.25),
                                    new ParallelAction(
                                            new InstantAction(() -> new ViperCommand(intake, IntakeSubsystem.ViperState.INIT)),
                                            new InstantAction(() -> intake.extendXtend(408, 1)),
                                            new InstantAction(() -> robot.intakeShoulder.setPosition(0.0056))
                                    ),
                                    new SleepAction(0.25),//0.25CB
                                    new InstantAction(() -> robot.elbow.setPosition(0.656)),
                                    new SleepAction(0.15),
                                    new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN)),
                                    new InstantAction(() -> new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.CLOSE)),
                                    new InstantAction(() -> new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HIGH_BASKET)),
                                    new SleepAction(0.45),//0.45CB time req to go up add flap open here
                                    new InstantAction(() -> robot.bucket.setPosition(0.75)),
                                    new SleepAction(0.4),
                                    new InstantAction(() -> new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.OPEN)),
                                    new SleepAction(0.1)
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
                .splineToLinearHeading(new Pose2d(-22, -12, Math.toRadians(0)), Math.toRadians(30), null, baseAccelConstraint2)//10
                .build();


        Pose2d buckDropPose2 = new Pose2d(-22.001, -12.01, Math.toRadians(0));

        Action bucketDrop2 = drive.actionBuilder(buckDropPose2)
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
                .splineToLinearHeading(new Pose2d(-53.001, -58, Math.toRadians(50)), Math.toRadians(-120), null, baseAccelConstraint2)//-53.2001, -55
                .stopAndAdd(() -> new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.OPEN))
                .build();

        Pose2d submersibleTrajPose2 = new Pose2d(-53.001, -58.01, Math.toRadians(50));//-52.2012, -54.1,

        Action submersibleTraj2 = drive.actionBuilder(submersibleTrajPose2)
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
                .splineToLinearHeading(new Pose2d(-22, -10, Math.toRadians(0)), Math.toRadians(10), null, baseAccelConstraint2)//10
                .build();


        Pose2d buckDropPose3 = new Pose2d(-22.001, -10.001, Math.toRadians(0));

        Action bucketDrop3 = drive.actionBuilder(buckDropPose3)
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
                .splineToLinearHeading(new Pose2d(-53.001, -56, Math.toRadians(50)), Math.toRadians(-120), null, baseAccelConstraint2)//-53.2001, -55
                .stopAndAdd(() -> new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.SAFE))
//                .waitSeconds(0.15)//0.3CB
//                .afterTime(0.1, () -> {
//                    new BucketCommand(specimen, SpecimenSubsystem.BucketState.INIT);
//                    new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HOME);
//                    new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.OPEN);
//
//                })
                .build();
        Pose2d submersibleTrajPose3 = new Pose2d(-53.001, -56, Math.toRadians(48));

        Action submersibleTraj3 = drive.actionBuilder(submersibleTrajPose3)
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
                .splineToLinearHeading(new Pose2d(-22, -8, Math.toRadians(0)), Math.toRadians(10), null, baseAccelConstraint2)//10
                .build();


        Pose2d buckDropPose4 = new Pose2d(-22.0001, -8.001, Math.toRadians(0));

        Action bucketDrop4 = drive.actionBuilder(buckDropPose4)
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
                .splineToLinearHeading(new Pose2d(-53.001, -56, Math.toRadians(48)), Math.toRadians(-120), null, baseAccelConstraint2)//-53.2001, -55
                .stopAndAdd(() -> new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.SAFE))
//                .waitSeconds(0.15)//0.3CB
//                .afterTime(0.1, () -> {
//                    new BucketCommand(specimen, SpecimenSubsystem.BucketState.INIT);
//                    new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HOME);
//                    new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.OPEN);
//
//                })
                .build();
        Pose2d submersibleTrajPose4 = new Pose2d(-53.001, -56, Math.toRadians(48));

        Action submersibleTraj4 = drive.actionBuilder(submersibleTrajPose4)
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
                .splineToLinearHeading(new Pose2d(-22, -6.5001, Math.toRadians(0)), Math.toRadians(10), baseVelConstraint, baseAccelConstraint3)//10
                .build();


        Pose2d buckDropPose5 = new Pose2d(-22, -6.5, Math.toRadians(0));

        Action bucketDrop5 = drive.actionBuilder(buckDropPose5)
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
                .splineToLinearHeading(new Pose2d(-53.001, -56, Math.toRadians(48)), Math.toRadians(-120), baseVelConstraint, baseAccelConstraint3)//-53.2001,
                .stopAndAdd(() -> new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.SAFE))
//                .waitSeconds(0.15)//0.3CB
                .afterTime(0.1, () -> {
                    new BucketCommand(specimen, SpecimenSubsystem.BucketState.INIT);
                    new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HOME);
                    new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.OPEN);

                })
                .build();


        Pose2d parkPose = new Pose2d(-53.0001, -56, Math.toRadians(48));

        Action ParkingTraj2 = drive.actionBuilder(parkPose)
                .setReversed(false)
                .afterTime(0.1, () -> {
                    new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK));
                    new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_PREPICK);
                })
//                .setTangent(Math.toRadians(80))
                .splineToLinearHeading(new Pose2d(-53.0001, -54, Math.toRadians(90)), Math.toRadians(90), baseVelConstraint, baseAccelConstraint3)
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
        LimePick = false;
        waitForStart();
        limeUtil.limelight3A.start();
        limelightThread.start();


        while (opModeIsActive() && !isStopRequested()) {

            if (state == 1) {
                Actions.runBlocking(new SequentialAction(
                        trajectoryAction
                ));
                state = 2;
            }


            if (state == 2) {
                sleep(200);//300
                synchronized (this) {
                    Actions.runBlocking(
                            new SequentialAction(
                                    new ParallelAction(
                                            new InstantAction(() -> intake.setShoulder(Globals.shoulderSamplePrePick)),
                                            new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN)),
                                            new InstantAction(() -> intake.extendXExtension(limeUtil.ext_target, 1)),
                                            new InstantAction(() -> intake.setWrist(limeUtil.wrist_target)),
                                            new InstantAction(() -> robot.elbow.setPosition(0.12)),
                                            new InstantAction(() -> intake.setViper(limeUtil.viper_target))
                                    ),
                                    new SleepAction(0.5),
                                    new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_LIME_PICK)),
                                    new SleepAction(0.15),//0.2ES
                                    new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.CLOSE)),
                                    new SleepAction(0.2)//0.25ES
                            ));
                    increment = 3;
                    state = 3;
                }
            }

            if (state == 3) {

                Actions.runBlocking(new SequentialAction(
                                bucketDrop2,
                                submersibleTraj2
                        )
                );
                state = 4;
            }
            if (state == 4) {
                sleep(200);//400Best
                synchronized (this) {
                    Actions.runBlocking(
                            new SequentialAction(
                                    new ParallelAction(
                                            new InstantAction(() -> intake.setShoulder(Globals.shoulderSamplePrePick)),
                                            new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN)),
                                            new InstantAction(() -> intake.extendXExtension(limeUtil.ext_target, 1)),
                                            new InstantAction(() -> intake.setWrist(limeUtil.wrist_target)),
                                            new InstantAction(() -> robot.elbow.setPosition(0.12)),
                                            new InstantAction(() -> intake.setViper(limeUtil.viper_target))
                                    ),
                                    new SleepAction(0.5),//0.48
                                    new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_LIME_PICK)),
                                    new SleepAction(0.15),
                                    new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.CLOSE)),
                                    new SleepAction(0.2)
                            ));
                    increment = 4;
                    state = 5;
                }
            }
            if (state == 5) {
                Actions.runBlocking(new SequentialAction(
                                bucketDrop3,
                                submersibleTraj3
                        )
                );
                state = 6;
            }
            if (state == 6) {
                sleep(200);//400
                synchronized (this) {
                    Actions.runBlocking(
                            new SequentialAction(
                                    new ParallelAction(
                                            new InstantAction(() -> intake.setShoulder(Globals.shoulderSamplePrePick)),
                                            new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN)),
                                            new InstantAction(() -> intake.extendXExtension(limeUtil.ext_target, 1)),
                                            new InstantAction(() -> intake.setWrist(limeUtil.wrist_target)),
                                            new InstantAction(() -> robot.elbow.setPosition(0.12)),
                                            new InstantAction(() -> intake.setViper(limeUtil.viper_target))
                                    ),
                                    new SleepAction(0.5),//0.48
                                    new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_LIME_PICK)),
                                    new SleepAction(0.15),
                                    new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.CLOSE)),
                                    new SleepAction(0.2)
                            ));
                    state = 7;
                }
            }
            if (state == 7) {
                Actions.runBlocking(new SequentialAction(
                                bucketDrop4,
                                submersibleTraj4
                        )
                );
                state = 8;

            }
            if (state == 8) {
                sleep(200);//400
                synchronized (this) {
                    Actions.runBlocking(
                            new SequentialAction(
                                    new ParallelAction(
                                            new InstantAction(() -> intake.setShoulder(Globals.shoulderSamplePrePick)),
                                            new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN)),
                                            new InstantAction(() -> intake.extendXExtension(limeUtil.ext_target, 1)),
                                            new InstantAction(() -> intake.setWrist(limeUtil.wrist_target)),
                                            new InstantAction(() -> robot.elbow.setPosition(0.12)),
                                            new InstantAction(() -> intake.setViper(limeUtil.viper_target))
                                    ),
                                    new SleepAction(0.5),//0.48
                                    new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_LIME_PICK)),
                                    new SleepAction(0.15),
                                    new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.CLOSE)),
                                    new SleepAction(0.2)
                            ));
                    state = 9;
                }
            }
            if (state == 9) {
                Actions.runBlocking(new SequentialAction(
                                bucketDrop5,
                                ParkingTraj2
                        )
                );
                state = 10;

            }


            if (state == 10) {
                sleep(200);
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


/*
preload +1 3 sec pick
 */