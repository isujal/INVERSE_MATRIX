package org.firstinspires.ftc.teamcode.AllAutos.Blue;

import static org.firstinspires.ftc.teamcode.AllTeleop.Solo.ThresholdDistanceSample;
import static org.firstinspires.ftc.teamcode.Sequences.Sample.SamplePickSeq.SamplePickSeqActionLime;

import static java.lang.Math.abs;

import com.acmerobotics.dashboard.config.Config;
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
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.teamcode.MecanumDrive;
import org.firstinspires.ftc.teamcode.Sequences.InitSeq;
import org.firstinspires.ftc.teamcode.Sequences.autoseq.InitialInitSeq;
import org.firstinspires.ftc.teamcode.VisionUtils.LimeLightUtils;
import org.firstinspires.ftc.teamcode.VisionUtils.VisionConst;
import org.firstinspires.ftc.teamcode.instantcommands.BucketCommand;
import org.firstinspires.ftc.teamcode.instantcommands.BucketFlapCommand;
import org.firstinspires.ftc.teamcode.instantcommands.ElbowCommand;
import org.firstinspires.ftc.teamcode.instantcommands.ElevatorCommand;
import org.firstinspires.ftc.teamcode.instantcommands.IntakeGripperCommand;
import org.firstinspires.ftc.teamcode.instantcommands.ShoulderCommand;
import org.firstinspires.ftc.teamcode.instantcommands.ViperCommand;
import org.firstinspires.ftc.teamcode.instantcommands.WristCommand;
import org.firstinspires.ftc.teamcode.instantcommands.XExtensionCommand;
import org.firstinspires.ftc.teamcode.hardware.Globals;
import org.firstinspires.ftc.teamcode.hardware.RobotHardware;
import org.firstinspires.ftc.teamcode.subsystem.ElevatorSubsystem;
import org.firstinspires.ftc.teamcode.subsystem.IntakeSubsystem;
import org.firstinspires.ftc.teamcode.subsystem.SpecimenSubsystem;
import org.opencv.core.Point;

import java.util.Arrays;

@Autonomous(group = "LIMELIGHT", name = "LIME ONLY PICKING IN AUTO NEW")
@Config
public class Blue_Only_LimePick_New extends LinearOpMode {

    private RobotHardware robot = RobotHardware.getInstance();
    //Subsystems
    IntakeSubsystem intake = null;
    SpecimenSubsystem specimen = null;
    ElevatorSubsystem elevator = null;

    //Drive
    private static MecanumDrive drive = null;

    double pos = 0;
    //TODO  LIME-LIGHT STUFF BEGINS =========================================================================================================================
    private boolean orient = false;
    private Point position = new Point(0, -1);
    private double y_strafe = 4;
    private static Action strafeY = null;

    public LimeLightUtils limeUtil = null;
    public Action bucketDrop;
    public Action submersibleTraj;
    public static Action ParkingTraj;
    VelConstraint baseVelConstraint = new MinVelConstraint(Arrays.asList(
            new TranslationalVelConstraint(90),
            new AngularVelConstraint(Math.PI / 2)
    ));
    AccelConstraint baseAccelConstraint2 = new ProfileAccelConstraint(-45, 100);
    public static int state = 0;

    boolean rotation = false;
    public static boolean OnlyRed = false;
    public static boolean OnlyBlue = false;
    public static boolean RedYellow = false;
    public static boolean BlueYellow = false;
    boolean LimePick = false;
    boolean inRange = false;
    static Pose2d startPose = null;
    public static Action trajectoryAction = null;

    double factor = 1;  // Normalize target extension
    double smoothSleepTimeExtension = 0.48;
    public static double extTimeConst = 0.0005;

    @Override
    public void runOpMode() throws InterruptedException {
        robot.init(hardwareMap, telemetry);

        intake = new IntakeSubsystem(robot);
        specimen = new SpecimenSubsystem(robot);
        elevator = new ElevatorSubsystem(robot);

        limeUtil = new LimeLightUtils(hardwareMap);
        startPose = new Pose2d(0, 0, Math.toRadians(0));
        drive = new MecanumDrive(hardwareMap, startPose);
        OnlyRed = false;
        OnlyBlue = false;
        RedYellow = false;
        BlueYellow = true;
        LimePick = false;
        inRange = false;
        VisionConst.x_range_min = 5;
        new InitSeq(intake, specimen, elevator);
        Thread limelightThread = new Thread(() -> {
            while (opModeIsActive()) {
                limeUtil.clear_samples();
                limeUtil.filter_color(limeUtil.limelight3A.getLatestResult(), telemetry, "BlueYellow");
                synchronized (this) {
                    update_target_sample();
                    limeUtil.getExtYawWrist(position, orient, telemetry);
                    factor=Math.min(1, limeUtil.ext_target / 1035);
                    smoothSleepTimeExtension=interpolateTime(0, 0.49, factor);
                    telemetry.addData("LENGTH OG", limeUtil.ext_target);
                    telemetry.addData("Time OG",smoothSleepTimeExtension);

                }
                telemetry.addData("Time",smoothSleepTimeExtension);
                telemetry.addData("LENGTH", limeUtil.ext_target);
                telemetry.addData("distance ", robot.colorSensor.getDistance(DistanceUnit.MM));
                telemetry.addData("state ", state);
                telemetry.addData("xtension ", robot.xExtension.getCurrentPosition());
                telemetry.addData("in range", inRange);
                limeUtil.print_samples(telemetry);
                telemetry.update();
            }
        });
        //TODO ===============================================TRAJECTORIES =============================================================


        if (opModeInInit()) {
            telemetry.addLine("ROBOT INIT MODE");
            telemetry.addData("distance ", robot.colorSensor.getDistance(DistanceUnit.MM));
            telemetry.update();
            Actions.runBlocking(new InstantAction(() -> new InitialInitSeq(intake, specimen, elevator)));
        }

        telemetry.setMsTransmissionInterval(100);
        limeUtil.limelight3A.pipelineSwitch(0);
        state = 1;
        LimePick = false;
        updateTraj1();
        waitForStart();
        limeUtil.limelight3A.start();
        limelightThread.start();

        while (opModeIsActive() && !isStopRequested()) {

            if (state == 1) {
                Actions.runBlocking(new SequentialAction(
                        trajectoryAction
                ));
                state = 3;
            }
            if (state == 3) {
                sleep(100);
                synchronized (this) {
                    if (inRange) {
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
//                                            new SleepAction(0.48),//0.48
//                                        new SleepAction(smoothSleepTimeExtension),//0.48  limeUtil.ext_target / 2140
                                        new SleepAction(limeUtil.ext_target*extTimeConst),                                        new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_LIME_PICK)),
                                        new SleepAction(0.15),
                                        new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.CLOSE)),
                                        new SleepAction(0.2),
                                        new ParallelAction(
                                                new InstantAction(() -> new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_DROP)),
                                                new InstantAction(() -> new WristCommand(intake, IntakeSubsystem.WristState.SAMPLE_DROP)),
                                                new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_DROP)),
                                                new InstantAction(() -> new XExtensionCommand(intake, IntakeSubsystem.XExtensionState.HOME))

                                        ),
                                        new InstantAction(() -> new ViperCommand(intake, IntakeSubsystem.ViperState.INIT))
                                ));
                    } else {
                        drive.updatePoseEstimate();
                        telemetry.addLine("OUT OF RANGE");
                        updateStrafe(drive.pose.position.y + y_strafe);
                        Actions.runBlocking(strafeY);
                        startPose = new Pose2d(0, drive.pose.position.y + y_strafe, Math.toRadians(0));
                        updateTraj1();
                    }
                    state = 6;
                }
            }
            if (state == 4) {
                if (Math.abs(robot.xExtension.getCurrentPosition()) < 10) {
                    if (robot.colorSensor.getDistance(DistanceUnit.MM) < ThresholdDistanceSample) {
                        state = 5;
                    } else {
                        state = 3;
                    }
                }
            }
//            sleep(10000);

        }

    }

    double interpolateTime(double start, double end, double factor) {
        return start + (end - start) * factor;  // Linear interpolation (LERP)
    }
    public void updateTraj() {

        bucketDrop = drive.actionBuilder(new Pose2d(-26.01, -12.01, Math.toRadians(0)))
                .afterTime(0.15, () -> {
                    new WristCommand(intake, IntakeSubsystem.WristState.VERTICAL);

                    new XExtensionCommand(intake, IntakeSubsystem.XExtensionState.HOME);
                    new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.INIT);
                    new ElbowCommand(intake, IntakeSubsystem.ElbowState.INIT);
                    new InstantAction(() -> intake.setViper(0.4));
                    new ViperCommand(intake, IntakeSubsystem.ViperState.INIT);


                })

                .afterTime(0.5, () -> {
                    new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN);
                })
                .afterTime(0.7, () -> {
                    new WristCommand(intake, IntakeSubsystem.WristState.SAMPLE_PICK);
                    new ElbowCommand(intake, IntakeSubsystem.ElbowState.GRIP_MODE);
                    new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.INIT);
                })
                .afterTime(0.9, () -> {
                    new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.CLOSE);
                    new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HIGH_BASKET);
                    new BucketCommand(specimen, SpecimenSubsystem.BucketState.DROP);
                })
                .setReversed(true)
                .splineToLinearHeading(new Pose2d(-52.2001, -54, Math.toRadians(45)), Math.toRadians(-45), baseVelConstraint, baseAccelConstraint2)

                .stopAndAdd(() -> new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.SAFE))
                .waitSeconds(0.3)
                .afterTime(0.1, () -> {
                    new BucketCommand(specimen, SpecimenSubsystem.BucketState.INIT);
                    new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HOME);
                    new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.OPEN);
                    new XExtensionCommand(intake, IntakeSubsystem.XExtensionState.MID);

                })
                .build();

        submersibleTraj = drive.actionBuilder(new Pose2d(-52.2012, -54.1, Math.toRadians(45)))
                .setReversed(false)
                .afterTime(0.1, () -> {
                    new InstantAction(() -> intake.setShoulder(0.28));
                    new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_PREPICK);
                })

                .splineToLinearHeading(new Pose2d(-26.02, -12.01, Math.toRadians(0)), Math.toRadians(-20), baseVelConstraint, baseAccelConstraint2)
                .waitSeconds(0.5)
//                .stopAndAdd(this::updateLime)
                .build();

        ParkingTraj = drive.actionBuilder(new Pose2d(-52.2012, -54.1, Math.toRadians(45)))
                .setReversed(false)
                .afterTime(0.1, () -> {
                    new InstantAction(() -> intake.setShoulder(0.28));
                    new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_PREPICK);
                    new InstantAction(() -> specimen.setSpecimenArm(0.4));
                })
                .splineToLinearHeading(new Pose2d(-20, -12, Math.toRadians(0)), Math.toRadians(0))
                .waitSeconds(0.2)

                .build();

    }


    private void update_target_sample() {
        try {
            if (!limeUtil.relevantSamples.isEmpty()) {
                position = limeUtil.relevantSamples.get(0).field_pos;
                orient = limeUtil.relevantSamples.get(0).orientation;
                inRange = true;
//                pos = orient ? Globals.vertical : Globals.horizontal;
            } else {
                inRange = false;
            }

        } catch (Exception e) {
            telemetry.addData("No samples to add ", e);
        }
    }

    public static void updateStrafe(double y) {
        strafeY = drive.actionBuilder(drive.pose)
                .strafeTo(new Vector2d(drive.pose.position.x, y))
                .build();
    }

    public static void updateTraj1() {
        trajectoryAction = drive.actionBuilder(startPose)
                .strafeToConstantHeading(new Vector2d(4, 0))
//                PRELOAD UP
//                .waitSeconds(0.4)
                .build();
    }

}
