//package org.firstinspires.ftc.teamcode.AllNewAuto.BlueSpecimen.AfterIndia;
//
//
//import static org.firstinspires.ftc.teamcode.VisionUtils.VisionConst.sampleInRange;
//import static java.lang.Math.toRadians;
//
//import com.acmerobotics.dashboard.config.Config;
//import com.acmerobotics.roadrunner.AccelConstraint;
//import com.acmerobotics.roadrunner.Action;
//import com.acmerobotics.roadrunner.AngularVelConstraint;
//import com.acmerobotics.roadrunner.InstantAction;
//import com.acmerobotics.roadrunner.MinVelConstraint;
//import com.acmerobotics.roadrunner.ParallelAction;
//import com.acmerobotics.roadrunner.Pose2d;
//import com.acmerobotics.roadrunner.ProfileAccelConstraint;
//import com.acmerobotics.roadrunner.SequentialAction;
//import com.acmerobotics.roadrunner.SleepAction;
//import com.acmerobotics.roadrunner.TranslationalVelConstraint;
//import com.acmerobotics.roadrunner.Vector2d;
//import com.acmerobotics.roadrunner.VelConstraint;
//import com.acmerobotics.roadrunner.ftc.Actions;
//import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
//import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
//
//import org.firstinspires.ftc.teamcode.MecanumDrive;
//import org.firstinspires.ftc.teamcode.Sequences.KSleep;
//import org.firstinspires.ftc.teamcode.Sequences.Sample.SamplePickSeq;
//import org.firstinspires.ftc.teamcode.Sequences.Specimen.SpecimenReadyToDrop;
//import org.firstinspires.ftc.teamcode.Sequences.autoseq.AutoAfterSpecimenDrop;
//import org.firstinspires.ftc.teamcode.Sequences.autoseq.AutoSpecimenDropSeq;
//import org.firstinspires.ftc.teamcode.Sequences.autoseq.InitialInitSeq;
//import org.firstinspires.ftc.teamcode.VisionUtils.LimeLightUtils;
//import org.firstinspires.ftc.teamcode.VisionUtils.VisionConst;
//import org.firstinspires.ftc.teamcode.hardware.Globals;
//import org.firstinspires.ftc.teamcode.hardware.RobotHardware;
//import org.firstinspires.ftc.teamcode.instantcommands.ElbowCommand;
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
//import org.opencv.core.Point;
//
//import java.util.Arrays;
//
//@Config
//
////TODO BLUE KA CODE H  WORKINNG BEST
//@Autonomous(group = "SPECIMEN AUTO")
//public class BLUE_Specimen_2_4OPTUNSAFE4 extends LinearOpMode {
//    private RobotHardware robot = RobotHardware.getInstance();
//    //Subsystems
//    IntakeSubsystem intake = null;
//    SpecimenSubsystem specimen = null;
//    ElevatorSubsystem elevator = null;
//
//    //Drive
//    private static MecanumDrive drive = null;
//    static Vector2d samplePick1 = new Vector2d(27, -42);//26, -43)
//
//    //TODO SPECIMEN PICK
//    public static double pickOffset = 4;
//    public static Vector2d specimenPick1 = new Vector2d(30.5, -66);
//    public static Vector2d specimenPick2 = new Vector2d(27 + 5, -66);
//    public static Vector2d specimenPick3 = new Vector2d(27 + 5, -66);
//
//    //TODO LIMELIGHT VARIABLES
//
//    public boolean rotation = false;
//    //TODO TESTING PROFILE ACCELERATION
//    VelConstraint baseVelConstraint = new MinVelConstraint(Arrays.asList(
//            new TranslationalVelConstraint(90),
//            new AngularVelConstraint(Math.PI / 2)
//    ));
//    AccelConstraint baseAccelConstraint2 = new ProfileAccelConstraint(-45, 100);//90
//    AccelConstraint baseAccelConstraint3 = new ProfileAccelConstraint(-45, 100);//90
//
//    VelConstraint baseVelPick = new TranslationalVelConstraint(90);
//    AccelConstraint baseAccelPick = new ProfileAccelConstraint(-45, 90);
//    private Action dropSample, Specimen3and4;
//    static double y_strafe = 0;
//    private static Action strafeY = null;
//    //TODO  LIME-LIGHT STUFF BEGINS =========================================================================================================================
//    private boolean orient = false;
//    private Point position = new Point(0, -1);
//    public LimeLightUtils limeUtil = null;
//    public static double state = 1;
//    public static double limit = 0;
//    public static boolean isPicked = false;
//
//    private double dy = 0.487;
//    public static int Lpick = 3; //0.0005;
//
//
//    @Override
//    public void runOpMode() throws InterruptedException {
//        robot.init(hardwareMap, telemetry);
//
//        intake = new IntakeSubsystem(robot);
//        specimen = new SpecimenSubsystem(robot);
//        elevator = new ElevatorSubsystem(robot);
//
//        limeUtil = new LimeLightUtils(hardwareMap);
//
//
//        Pose2d startPose = new Pose2d(17.5, -64, toRadians(90));
//
//        drive = new MecanumDrive(hardwareMap, startPose);
//
//
//        Thread limelightThread = new Thread(() -> {
//            while (opModeIsActive()) {
//                limeUtil.clear_samples();
//                limeUtil.filter_color(limeUtil.limelight3A.getLatestResult(), telemetry, "Blue");
//                synchronized (this) {
//                    update_target_sample();
//                    limeUtil.getExtYawWrist(position, orient, telemetry);
//                    telemetry.addData("In range ", sampleInRange);
//                    telemetry.addData("limit ", limit);
//                }
//                limeUtil.print_samples(telemetry);
//                telemetry.update();
//            }
//        });
//        //TODO ===============================================TRAJECTORIES =============================================================
//
//
//        Action trajectoryAction = drive.actionBuilder(drive.pose)
//
//                //TODO SPECIMEN DROP
//                .afterTime(0, () -> new SpecimenReadyToDrop(specimen, 3))//1
//                .splineToLinearHeading(new Pose2d(5, -31, toRadians(90)), toRadians(110), null, baseAccelConstraint2) //34.5, -45.5
//
//                //TODO PRELOAD DROP
//                .stopAndAdd(() -> new AutoSpecimenDropSeq(specimen, 0, 4))//0.2B
//                .afterTime(0.1, () -> new SpecimenGripCommand(specimen, SpecimenSubsystem.SpecimenGripState.GRIP_OPEN))
//
//                .setReversed(true)
//                .afterTime(0.6, () -> new AutoAfterSpecimenDrop(specimen)) //0.8
//
//                //TODO -GOTO SAMPLE PICK
//                //TODO PICK 1
//                .afterTime(1.1, () -> new SamplePickSeq(intake, SamplePickSeq.PickState.FIRST_PRE_PICK))//1.2
//                .splineToLinearHeading(new Pose2d(36, -46.8, toRadians(48)), toRadians(-10)) //36.2, -44.5, toRadians(48)
//                //PICKING SEQ
//                .stopAndAdd(() -> {
//                    new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.AUTO_SAMPLE_PICK);
//                    new KSleep(0.1); //0.15
//                    new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.CLOSE);
//                    new KSleep(0.2);//0.1
////                   new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK);
//                })
//                .afterTime(0.1, () -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK))
//                //TODO 1st sample drop
//                .afterTime(0.6, () -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN))
//                .strafeToLinearHeading(new Vector2d(34, -44.0001), toRadians((-48)))//34, -43.0001
//
//                //TODO 2ND SAMPLE PICK
//                .afterTime(0, () -> new SamplePickSeq(intake, SamplePickSeq.PickState.FIRST_PRE_PICK))//1.2
//                .strafeToLinearHeading(new Vector2d(43, -43.5), toRadians(48))//42.5, -43
//                //PICKING SEQ
//                .stopAndAdd(() -> {
//                    new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.AUTO_SAMPLE_PICK);
//                    new KSleep(0.1);
//                    new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.CLOSE);
//                    new KSleep(0.2);
//                })
//                .afterTime(0.1, () -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK))
//
//
//                // TODO 2nd sample drop
//                .afterTime(0.6, () -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN))
//                .strafeToLinearHeading(new Vector2d(40.00, -46), toRadians((-48)))//new Vector2d(40.00, -44), Math.toRadians((-48))
//
//
//                //TODO 3 SAMPLE PICK
//                .afterTime(0.2, () -> intake.extendXtend(650, 1))
//                .afterTime(0.4, () -> new SamplePickSeq(intake, SamplePickSeq.PickState.FIRST_PRE_PICK))//1.2
//                .strafeToLinearHeading(new Vector2d(54.5, -43.5), toRadians(48))//54, -41.5
//                //PICKING SEQ
//                .stopAndAdd(() -> {
//                    new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.AUTO_SAMPLE_PICK);
//                    new KSleep(0.1);
//                    new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.CLOSE);
//                    new KSleep(0.2);
//                })
//                .afterTime(0.1, () -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK))
//
//                .afterTime(0.4, () -> {
//                    new XExtensionCommand(intake, IntakeSubsystem.XExtensionState.HOME);
//                    robot.elbow.setPosition(0.601);
//                    new WristCommand(intake, IntakeSubsystem.WristState.VERTICAL);
//                    robot.intakeShoulder.setPosition(0.3606);
//                })
//
//                //TODO 3RD SAMPLE DROP
//                .afterTime(0.8, () -> {//0.8
//                    robot.viper.setPosition(0.25);//0.238
//                })
//
//                .afterTime(1, () -> {
//                    new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN);
//                })
//
//                .strafeToLinearHeading(new Vector2d(41, -66.50001), toRadians(90))
//                .stopAndAdd(() -> {
//                            Actions.runBlocking(new ParallelAction(
//                                    new InstantAction(() -> new SpecimenGripCommand(specimen, SpecimenSubsystem.SpecimenGripState.GRIP_CLOSE)),
//                                    new InstantAction(() -> new ViperCommand(intake, IntakeSubsystem.ViperState.INIT))));
//                            new KSleep(0.05);
//                            new SpecimenArmCommand(specimen, SpecimenSubsystem.SpecimenArmState.SPECIMEN_PRE_DROP);
//                        }
//                )
//
//                //TODO DROP 1st SPECIMEN  DROP
//                .afterTime(0.1, () -> {
//                    new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_MOD_INIT);
//                    new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_MOD_INIT);
//                    new WristCommand(intake, IntakeSubsystem.WristState.SAMPLE_PICK);
//                })
//                .afterTime(0.5, () -> new SpecimenWristCommand(specimen, SpecimenSubsystem.SpecimenWristState.SPECIMEN_DROP))
//                .setReversed(false)
//                .setTangent(toRadians(135))
//                .splineToLinearHeading(new Pose2d(3.5, -31.01, toRadians(90)), toRadians(135), null, baseAccelConstraint2) //2
//                .stopAndAdd(() -> new AutoSpecimenDropSeq(specimen, 0, 4))//0.2B
//                .afterTime(0.1, () -> new SpecimenGripCommand(specimen, SpecimenSubsystem.SpecimenGripState.GRIP_OPEN))
//                .build();
//
//        Pose2d after1stDrop = new Pose2d(3.5001, -31.001, Math.toRadians(90));
//
//        Action after1stDropPath = drive.actionBuilder(after1stDrop)
//                .setReversed(true)
//                .afterTime(0, () -> {
//                    new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK);
//                    new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_DROP);
//                    new ViperCommand(intake, IntakeSubsystem.ViperState.INIT);
//                    new WristCommand(intake, IntakeSubsystem.WristState.SAMPLE_DROP);
//                    new XExtensionCommand(intake, IntakeSubsystem.XExtensionState.HOME);
//                })
//                .afterTime(0.8, () -> {//0.55
//                    new AutoAfterSpecimenDrop(specimen);
//                    robot.intakeShoulder.setPosition(0.3606);
//                    robot.elbow.setPosition(0.601);
//                })
//                .afterTime(1.6, () -> {//0.8
//                    robot.viper.setPosition(0.25);//0.238
//
//                })
//                .afterTime(1.8, () -> {
//                    new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN);
//                })
//                .setTangent(toRadians(-60))
//                .splineToLinearHeading(new Pose2d(32, -66.50001, Math.toRadians(90)), Math.toRadians(-45), baseVelPick, baseAccelPick)
////
//                .stopAndAdd(() -> {
//                            Actions.runBlocking(new ParallelAction(
//                                    new InstantAction(() -> new SpecimenGripCommand(specimen, SpecimenSubsystem.SpecimenGripState.GRIP_CLOSE)),
//                                    new InstantAction(() -> new ViperCommand(intake, IntakeSubsystem.ViperState.INIT))));
//                            new KSleep(0.05);
//                            new SpecimenArmCommand(specimen, SpecimenSubsystem.SpecimenArmState.SPECIMEN_PRE_DROP);
//                        }
//                )
//
//
//                //TODO  1st SPECIMEN  DROP
//                .afterTime(0.1, () -> {
//                    new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_MOD_INIT);
//                    new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_MOD_INIT);//0.2089
//                    new WristCommand(intake, IntakeSubsystem.WristState.SAMPLE_PICK);//0.969
//                })
//                .afterTime(0.5, () -> new SpecimenWristCommand(specimen, SpecimenSubsystem.SpecimenWristState.SPECIMEN_DROP))
//                .setTangent(toRadians(135)) //how it should start 145
//                .splineToLinearHeading(new Pose2d(-4.5, -31.001, Math.toRadians(90)), Math.toRadians(135), baseVelConstraint, baseAccelConstraint2)
//                .stopAndAdd(() -> new AutoSpecimenDropSeq(specimen, 0, 4))//0.2B
//                .afterTime(0.1, () -> new SpecimenGripCommand(specimen, SpecimenSubsystem.SpecimenGripState.GRIP_OPEN))
//                .build();
//
//        Pose2d after2ndDrop = new Pose2d(-4.5, -31.001, Math.toRadians(90));
//
//        Action after2ndDropPath = drive.actionBuilder(after2ndDrop)
//                .setReversed(true)
//                .afterTime(0, () -> {
//                    new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK);
//                    new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_DROP);
//                    new ViperCommand(intake, IntakeSubsystem.ViperState.INIT);
//                    new WristCommand(intake, IntakeSubsystem.WristState.SAMPLE_DROP);
//                    new XExtensionCommand(intake, IntakeSubsystem.XExtensionState.HOME);
//                })
//                .afterTime(0.8, () -> {//0.55
//                    new AutoAfterSpecimenDrop(specimen);
//                    robot.intakeShoulder.setPosition(0.3606);
//                    robot.elbow.setPosition(0.601);
//                })
//                .afterTime(1.6, () -> {//0.8
//                    robot.viper.setPosition(0.25);//0.238
//
//                })
//                .afterTime(1.8, () -> {
//                    new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN);
//                })
//                .setTangent(toRadians(-60))
//                .splineToLinearHeading(new Pose2d(32, -66.50001, Math.toRadians(90)), Math.toRadians(-45), baseVelPick, baseAccelPick)
//
//                .stopAndAdd(() -> {
//                            Actions.runBlocking(
//                                    new ParallelAction(
//                                            new InstantAction(() -> new SpecimenGripCommand(specimen, SpecimenSubsystem.SpecimenGripState.GRIP_CLOSE)),
//                                            new InstantAction(() -> new ViperCommand(intake, IntakeSubsystem.ViperState.INIT))));
//                            new KSleep(0.05);
//                            new SpecimenArmCommand(specimen, SpecimenSubsystem.SpecimenArmState.SPECIMEN_PRE_DROP);
//                        }
//                )
//
//                //TODO DROP 1st SPECIMEN  DROP
//                .afterTime(0.1, () -> {
//                    new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_MOD_INIT);
//                    new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_MOD_INIT);//0.2089
//                    new WristCommand(intake, IntakeSubsystem.WristState.SAMPLE_PICK);//0.969
//                })
//                .afterTime(0.5, () -> new SpecimenWristCommand(specimen, SpecimenSubsystem.SpecimenWristState.SPECIMEN_DROP))
//                .setTangent(toRadians(135))
//                .splineToLinearHeading(new Pose2d(-2.5, -29.40001, Math.toRadians(90)), Math.toRadians(135), baseVelConstraint, baseAccelConstraint2)
//                .stopAndAdd(() -> new AutoSpecimenDropSeq(specimen, 0, 4))//0.2B
//                .afterTime(0.1, () -> new SpecimenGripCommand(specimen, SpecimenSubsystem.SpecimenGripState.GRIP_OPEN)).build();
//
//        Pose2d after3ndDrop = new Pose2d(-2.5, -29.40001, Math.toRadians(90));
//
//        Action after3ndDropPath = drive.actionBuilder(after3ndDrop)
//                .setReversed(true)
//                .afterTime(0, () -> {
//                    new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK);
//                    new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_DROP);
//                    new ViperCommand(intake, IntakeSubsystem.ViperState.INIT);
//                    new WristCommand(intake, IntakeSubsystem.WristState.SAMPLE_DROP);
//                    new XExtensionCommand(intake, IntakeSubsystem.XExtensionState.HOME);
//                })
//                .afterTime(0.8, () -> {//0.55
//                    new AutoAfterSpecimenDrop(specimen);
//                    robot.intakeShoulder.setPosition(0.3606);
//                    robot.elbow.setPosition(0.601);
//                })
//                .afterTime(1.6, () -> {//0.8
//                    robot.viper.setPosition(0.25);//0.238
//
//                })
//                .afterTime(1.8, () -> {
//                    new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN);
//                })
//                .setTangent(toRadians(-60))
//                .splineToLinearHeading(new Pose2d(32, -66.500001, Math.toRadians(90)), Math.toRadians(-45), baseVelPick, baseAccelPick)
//                .stopAndAdd(() -> {
//                            Actions.runBlocking(new ParallelAction(
//                                    new InstantAction(() -> new SpecimenGripCommand(specimen, SpecimenSubsystem.SpecimenGripState.GRIP_CLOSE)),
//                                    new InstantAction(() -> new ViperCommand(intake, IntakeSubsystem.ViperState.INIT))));
//                            new KSleep(0.05);
//                            new SpecimenArmCommand(specimen, SpecimenSubsystem.SpecimenArmState.SPECIMEN_PRE_DROP);
//                        }
//                )
//
//                //TODO DROP 1st SPECIMEN  DROP
//                .afterTime(0.1, () -> {
//                    new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_MOD_INIT);
//                    new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_MOD_INIT);//0.2089
//                    new WristCommand(intake, IntakeSubsystem.WristState.SAMPLE_PICK);//0.969
//                })
//                .afterTime(0.5, () -> new SpecimenWristCommand(specimen, SpecimenSubsystem.SpecimenWristState.SPECIMEN_DROP))
//                .setTangent(toRadians(135))
//                .splineToLinearHeading(new Pose2d(-1, -30.0001, Math.toRadians(90)), Math.toRadians(135), baseVelConstraint, baseAccelConstraint2)
//                .stopAndAdd(() -> new AutoSpecimenDropSeq(specimen, 0, 4))//0.2B
//                .afterTime(0.1, () -> new SpecimenGripCommand(specimen, SpecimenSubsystem.SpecimenGripState.GRIP_OPEN))
//                .build();
//
//        Pose2d afterLastDrop = new Pose2d(-1, -30.0001, Math.toRadians(90));
//
//        Action afterLastDropPath = drive.actionBuilder(afterLastDrop)
//                .setReversed(true)
//                .afterTime(0, () -> {
//                    new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK);
//                    new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_DROP);
//                    new ViperCommand(intake, IntakeSubsystem.ViperState.INIT);
//                    new WristCommand(intake, IntakeSubsystem.WristState.SAMPLE_DROP);
//                    new XExtensionCommand(intake, IntakeSubsystem.XExtensionState.HOME);
//                })
//                .afterTime(0.8, () -> {//0.55
//                    new AutoAfterSpecimenDrop(specimen);
//                    robot.intakeShoulder.setPosition(0.3606);
//                    robot.elbow.setPosition(0.601);
//                })
//                .afterTime(1.6, () -> {//0.8
//                    robot.viper.setPosition(0.25);//0.238
//
//                })
//                .afterTime(1.8, () -> {
//                    new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN);
//                })
//                .setTangent(toRadians(-60))
//                .splineToLinearHeading(new Pose2d(32, -66.50001, Math.toRadians(90)), Math.toRadians(-45), baseVelPick, baseAccelPick)
////
//                .stopAndAdd(() -> {
//                            Actions.runBlocking(new ParallelAction(
//                                    new InstantAction(() -> new SpecimenGripCommand(specimen, SpecimenSubsystem.SpecimenGripState.GRIP_CLOSE)),
//                                    new InstantAction(() -> new ViperCommand(intake, IntakeSubsystem.ViperState.INIT))));
//                            new KSleep(0.05);
//                            new SpecimenArmCommand(specimen, SpecimenSubsystem.SpecimenArmState.SPECIMEN_PRE_DROP);
//                        }
//                )
//
//
//                //TODO DROP 1ST SPECIMEN  DROP
//                .afterTime(0.1, () -> {
//                    new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_MOD_INIT);
//                    new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_MOD_INIT);//0.2089
//                    new WristCommand(intake, IntakeSubsystem.WristState.SAMPLE_PICK);//0.969
//                })
//                .afterTime(0.5, () -> new SpecimenWristCommand(specimen, SpecimenSubsystem.SpecimenWristState.SPECIMEN_DROP))
//                .setTangent(toRadians(135))
//                .splineToLinearHeading(new Pose2d(1, -30.001, Math.toRadians(90)), Math.toRadians(135), baseVelConstraint, baseAccelConstraint3)
//                .stopAndAdd(() -> new AutoSpecimenDropSeq(specimen, 0, 4))//0.2B
//                .afterTime(0.1, () -> new SpecimenGripCommand(specimen, SpecimenSubsystem.SpecimenGripState.GRIP_OPEN))
//                .splineToLinearHeading(new Pose2d(32, -66.50001, Math.toRadians(90)), Math.toRadians(-45), baseVelConstraint, baseAccelConstraint3)
//
//
//
//                .build();
//
//
//        if (opModeInInit()) {
//            telemetry.addLine("ROBOT INIT MODE");
//            Actions.runBlocking(new SequentialAction(
//                    new InstantAction(() -> new InitialInitSeq(intake, specimen, elevator))
//            ));
//
//        }
//
//
//        telemetry.setMsTransmissionInterval(100);
//        limeUtil.limelight3A.pipelineSwitch(0);
//        state = 1;
//        limit = 0;
//        VisionConst.x_range_min = 5;
//        sampleInRange = false;
//        isPicked = false;
//        waitForStart();
//        limeUtil.limelight3A.start();
//        limelightThread.start();
//        if (opModeIsActive() && !isStopRequested()) {
//            if (state == 1) {
//                Actions.runBlocking(new SequentialAction(
//                        trajectoryAction
//                ));
//                state = 2;
//            }
//            if (state == 2) {
//                sleep(100);
//                synchronized (this) {
//                    if (sampleInRange) {
//                        if (limit < Lpick) {
//                            limit += 1;
//                            Actions.runBlocking(
//                                    new SequentialAction(
//                                            new ParallelAction(
//                                                    new InstantAction(() -> intake.setShoulder(Globals.shoulderSamplePrePick)),
//                                                    new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN)),
//                                                    new InstantAction(() -> intake.extendXExtension(limeUtil.ext_target, 1)),
//                                                    new InstantAction(() -> intake.setWrist(limeUtil.wrist_target)),
//                                                    new InstantAction(() -> robot.elbow.setPosition(0.12)),
//                                                    new InstantAction(() -> intake.setViper(limeUtil.viper_target))
//                                            ),
//                                            new SleepAction(0.48),//0.48
//                                            new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_LIME_PICK)),
//                                            new SleepAction(0.15),
//                                            new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.CLOSE)),
//                                            new SleepAction(0.2)
//                                    ));
//                        }
//                    } else {
//                    }
//                    state = 3;
//                }
//            }
//
//            if (state == 3) {
//                Actions.runBlocking(new SequentialAction(
//                        after1stDropPath
//                ));
//                state = 4;
//            }
//
//            if (state == 4) {
//                if (!isPicked) {
//                    sleep(100);
//                }
//                synchronized (this) {
//                    if (sampleInRange) {
//                        if (limit < Lpick) {
//                            limit += 1;
//                            Actions.runBlocking(
//                                    new SequentialAction(
//                                            new ParallelAction(
//                                                    new InstantAction(() -> intake.setShoulder(Globals.shoulderSamplePrePick)),
//                                                    new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN)),
//                                                    new InstantAction(() -> intake.extendXExtension(limeUtil.ext_target, 1)),
//                                                    new InstantAction(() -> intake.setWrist(limeUtil.wrist_target)),
//                                                    new InstantAction(() -> robot.elbow.setPosition(0.12)),
//                                                    new InstantAction(() -> intake.setViper(limeUtil.viper_target))
//                                            ),
//                                            new SleepAction(0.48),//0.48
//                                            new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_LIME_PICK)),
//                                            new SleepAction(0.15),
//                                            new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.CLOSE)),
//                                            new SleepAction(0.2)
//                                            // new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK))
//                                    ));
//                            isPicked = true;
//                        }
//                    } else {
//                    }
//                    state = 5;
//                }
//            }
//
//            if (state == 5) {
//                Actions.runBlocking(new SequentialAction(
//                        after2ndDropPath
//                ));
//                state = 6;
//            }
//            if (state == 6) {
//                if (!isPicked) {
//                    sleep(100);
//                }
//                synchronized (this) {
//                    if (sampleInRange) {
//                        if (limit < Lpick) {
//                            limit += 1;
//                            Actions.runBlocking(
//                                    new SequentialAction(
//                                            new ParallelAction(
//                                                    new InstantAction(() -> intake.setShoulder(Globals.shoulderSamplePrePick)),
//                                                    new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN)),
//                                                    new InstantAction(() -> intake.extendXExtension(limeUtil.ext_target, 1)),
//                                                    new InstantAction(() -> intake.setWrist(limeUtil.wrist_target)),
//                                                    new InstantAction(() -> robot.elbow.setPosition(0.12)),
//                                                    new InstantAction(() -> intake.setViper(limeUtil.viper_target))
//                                            ),
//                                            new SleepAction(0.48),//0.48
//                                            new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_LIME_PICK)),
//                                            new SleepAction(0.15),
//                                            new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.CLOSE)),
//                                            new SleepAction(0.2)
//                                            // new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK))
//                                    ));
//                            isPicked = true;
//                        }
//                    } else {
//
//                    }
//                }
//                state = 7;
//            }
//
//
//            if (state == 7) {
//                Actions.runBlocking(new SequentialAction(
//                                after3ndDropPath
//                        )
//                );
//                state = 8;
//            }
//            if (state == 8) {
//                if (!isPicked) {
//                    sleep(100);
//                }
//                synchronized (this) {
//                    if (sampleInRange) {
//                        if (limit < Lpick) {
//                            limit += 1;
//                            Actions.runBlocking(
//                                    new SequentialAction(
//                                            new ParallelAction(
//                                                    new InstantAction(() -> intake.setShoulder(Globals.shoulderSamplePrePick)),
//                                                    new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN)),
//                                                    new InstantAction(() -> intake.extendXExtension(limeUtil.ext_target, 1)),
//                                                    new InstantAction(() -> intake.setWrist(limeUtil.wrist_target)),
//                                                    new InstantAction(() -> robot.elbow.setPosition(0.12)),
//                                                    new InstantAction(() -> intake.setViper(limeUtil.viper_target))
//                                            ),
//                                            new SleepAction(0.48),//0.48
//                                            new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_LIME_PICK)),
//                                            new SleepAction(0.15),
//                                            new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.CLOSE)),
//                                            new SleepAction(0.2)
//                                    ));
//                            isPicked = true;
//                        }
//                    } else {
//
//                    }
//                }
//                state = 9;
//            }
//            if (state == 9) {
//                Actions.runBlocking(new SequentialAction(
//                                afterLastDropPath
//                        )
//                );
//                state = 10;
//            }
//
//
//        }
//
//
//    }
//
//
//    private void update_target_sample() {
//        try {
//            if (!limeUtil.relevantSamples.isEmpty()) {
//                position = limeUtil.relevantSamples.get(0).field_pos;
//                orient = limeUtil.relevantSamples.get(0).orientation;
//                sampleInRange = true;
//            } else {
//                sampleInRange = false;
//            }
//
//        } catch (Exception e) {
//            telemetry.addData("No samples to add ", e);
//        }
//    }
//
//}
//
///* TODO WORKING
//
//            new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN)),
//                                    new InstantAction(() -> intake.extendXExtension(limeUtil.ext_target, 1)),
//                                    new SleepAction(0.1),//3
//                                    new ParallelAction(
//                                            new InstantAction(() -> robot.elbow.setPosition(0.12)),
//                                            new InstantAction(() -> intake.setWrist(limeUtil.wrist_target)),
//                                            new InstantAction(() -> intake.setViper(limeUtil.viper_target))
//                                    ),
//                                    new InstantAction(() -> intake.setShoulder(Globals.shoulderSamplePrePick)),
//                                    new SleepAction(0.25),//0.25
//                                    new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PICK)),
//                                    new SleepAction(0.25),
//                                    new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.CLOSE)),
//                                    new SleepAction(0.15)
// */
