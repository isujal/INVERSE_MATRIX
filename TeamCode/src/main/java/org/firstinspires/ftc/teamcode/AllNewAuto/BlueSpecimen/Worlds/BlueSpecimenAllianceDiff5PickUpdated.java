//package org.firstinspires.ftc.teamcode.AllNewAuto.BlueSpecimen.Worlds;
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
//import org.firstinspires.ftc.teamcode.Sequences.Specimen.SpecimenReadyToDrop;
//import org.firstinspires.ftc.teamcode.Sequences.autoseq.AutoAfterSpecimenDrop;
//import org.firstinspires.ftc.teamcode.Sequences.autoseq.AutoSpecimenDropSeq;
//import org.firstinspires.ftc.teamcode.Sequences.autoseq.InitialInitSeq;
//import org.firstinspires.ftc.teamcode.Sequences2.AutoSeq.ASamplePickSeq;
//import org.firstinspires.ftc.teamcode.Sequences2.AutoSeq.ASamplePrePick;
//import org.firstinspires.ftc.teamcode.Sequences2.LimePick;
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
//import java.util.ArrayList;
//import java.util.Arrays;
//import java.util.Comparator;
//import java.util.List;
//
////ISKO FINAL BANANA H
//@Config
//@Autonomous(group = "SPECIMEN AUTO", name = "🔷 SPECIMEN 2+4 Diff 5")
//public class BlueSpecimenAllianceDiff5PickUpdated extends LinearOpMode {
//
//    private static boolean pickStop = false;
//    //TODO SPECIMEN PICK
//    public static Pose2d preLoad = new Pose2d(5.25, -32.2, toRadians(90)); //3     pose 5.5    //5.85
//    //TODO  PRESET 1 PICK AND DROP
//    public static Pose2d spikeOne = new Pose2d(35.5, -46.5, toRadians(48));//35.5, -47
//    public static Vector2d spikeOneDrop = new Vector2d(39, -46.001);
//
//    //TODO  PRESET 2 PICK AND DROP
//    public static Vector2d spikeTwo = new Vector2d(41.5 /*+ 0.2*/, -(42.5)/*45.2*/);
//    public static Vector2d spikeTwoDrop = new Vector2d(42 + 4, -45.01);//42.5, -43.5
//    public static Vector2d spikeThree = new Vector2d(54.5, -43.2);//54.9, -43.2
//
//
//    public static Vector2d specimenPick1 = new Vector2d(41, -66.50001);
//    public static Pose2d firstScore = new Pose2d(-0.1, -31.201, toRadians(90));//4
//    public static Pose2d secondScore = new Pose2d(4.25, -31.5001, Math.toRadians(90));
//    public static Pose2d thirdScore = new Pose2d(-4.1, -32.0001, Math.toRadians(90));//2
//    public static Pose2d fourScore = new Pose2d(-1, -32.00001, Math.toRadians(90));//1
//    public static Vector2d fourScoreVec = new Vector2d(-1, -32.20001);//1
//    public static Pose2d fifthScore = new Pose2d(2.15, -31.8001, Math.toRadians(90));//5
//    public static Pose2d sixthScore = new Pose2d(1, -31.5001, Math.toRadians(90));//6
//
//    //TODO TESTING PROFILE ACCELERATION
//    VelConstraint baseVelConstraint = new MinVelConstraint(Arrays.asList(
//            new TranslationalVelConstraint(90),
//            new AngularVelConstraint(Math.PI / 2)
//    ));
//    AccelConstraint baseAccelConstraint2 = new ProfileAccelConstraint(-45, 90);//100
//    AccelConstraint baseAccelConstraint3 = new ProfileAccelConstraint(-45, 90);//100
//    AccelConstraint baseAccelConstraint4 = new ProfileAccelConstraint(-45, 100);//100
//
//    VelConstraint baseVelPick = new TranslationalVelConstraint(90);
//    VelConstraint baseVelPick85 = new TranslationalVelConstraint(85);
//    VelConstraint baseVelPick95 = new TranslationalVelConstraint(95);
//    VelConstraint baseVelPick100 = new TranslationalVelConstraint(100);
//    AccelConstraint baseAccelPick = new ProfileAccelConstraint(-45, 90);
//
//
//    //TODO  LIME-LIGHT STUFF BEGINS =========================================================================================================================
//
//    public static boolean isPicked = false;
//
//    public static int Lpick = 3;
//
//
//    // TODO Lime light------------------------------------------------------------------------
//    private Thread LL_TD;
//    public static boolean LL_Pick = false;
//    public static List<LimeLightUtils.Sample> pickList = new ArrayList<>();
//    public static List<LimeLightUtils.Sample> Removed_List = new ArrayList<>();
//
//
//    public static LimeLightUtils limeUtils;
//    public static Point TARGET = new Point(0, 0);
//    public static boolean Orien = false;
//    public static int state = 1;
//    public static double limit = 0;
//    //TODO------------------------------------------------------------------------------------
//
//    //Subsystems
//    private RobotHardware robot = RobotHardware.getInstance();
//    IntakeSubsystem intake = null;
//    SpecimenSubsystem specimen = null;
//    ElevatorSubsystem elevator = null;
//    private static MecanumDrive drive = null;
//
//    private double llXtendDelay = 0.4;
//
//    private static boolean scoreSpeci = false;
//
//    @Override
//    public void runOpMode() throws InterruptedException {
//        // Limelight
//        limeUtils = new LimeLightUtils(hardwareMap);
//        telemetry.setMsTransmissionInterval(100);
//        limeUtils.limelight3A.pipelineSwitch(0);
//
//        robot.init(hardwareMap, telemetry);
//
//        intake = new IntakeSubsystem(robot);
//        specimen = new SpecimenSubsystem(robot);
//        elevator = new ElevatorSubsystem(robot);
//
//        Pose2d startPose = new Pose2d(17.5 - 11.29921, -64, toRadians(90));
//        drive = new MecanumDrive(hardwareMap, startPose);
//
//        //TODO LL THREAD
//        LL_TD = new Thread(() -> {
//            while (!Thread.currentThread().isInterrupted()) {
//                try {
//                    if (opModeIsActive()) {
//                        // TODO Limelight
//                        try {
//                            if (drive.pose.position.y > -33.2 && drive.pose.position.x < 11.5 && scoreSpeci) {
//                                new AutoSpecimenDropSeq(specimen, 0, 4);
//                                telemetry.addData("SCORE SPECI", scoreSpeci);
//                            }
//
//                            limeUtils.clear_samples();
//                            limeUtils.filter(limeUtils.limelight3A.getLatestResult(), telemetry);
//                            update_target_position();
//                        } catch (Exception e) {
//                            telemetry.addLine("Sample not found");
//                        }
//                        telemetry.update();
//                    }
//                    Thread.sleep(10);
//                } catch (InterruptedException e) {
//                    Thread.currentThread().interrupt();
//                }
//                telemetry.update();
//            }
//        });
//
//        //TODO ===============================================TRAJECTORIES =============================================================
//        Action PreloadPlusLL = drive.actionBuilder(drive.pose)
//                .afterTime(0, () -> {
//                    new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_MOD_INIT);
//                    new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_PICK);
//                })
//                .afterTime(0, () -> new SpecimenReadyToDrop(specimen, 3))//3rd mode better
//                //PRELOAD  and 1st ll
//                //TODO 1
//                .splineToConstantHeading(fourScoreVec, Math.toRadians(90), baseVelPick, baseAccelPick)
//                .build();
//
//        Action LL_DROP_AND_PICK = drive.actionBuilder(fourScore)
//                .afterTime(0.1, () -> new SpecimenGripCommand(specimen, SpecimenSubsystem.SpecimenGripState.A_GRIP_OPEN))
//                .setReversed(true)
//                .afterTime(0.1, () -> {
//                    new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK);
//
//                    new XExtensionCommand(intake, IntakeSubsystem.XExtensionState.HOME);
//                })
//                .afterTime(0.2,()->{
//                    new ViperCommand(intake, IntakeSubsystem.ViperState.INIT);
//                    new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_DROP);
//                    new WristCommand(intake, IntakeSubsystem.WristState.SAMPLE_PICK);
//                })
//                .afterTime(0.55, () -> {//0.55
//
//                    new AutoAfterSpecimenDrop(specimen);
//                })
//                .afterTime(0.4, () -> {
//                    new WristCommand(intake, IntakeSubsystem.WristState.SAMPLE_PICK);
//                    robot.intakeShoulder.setPosition(Globals.shoulderSideDrop);
//                    robot.elbow.setPosition(Globals.elbowSampleSideDrop);
//                })
//                .afterTime(1.5, () -> {
//                    robot.viper.setPosition(Globals.viperSideDrop);
//                })
//                .afterTime(1.6, () -> { //1.
//                    new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN);
//                })
//                //TODO DROP 1ST LL AND PICK 2ND PRELOAD
//                .setTangent(toRadians(-45))
//                .splineToLinearHeading(new Pose2d(32, -66.50001, Math.toRadians(90)), Math.toRadians(-45), baseVelPick, baseAccelPick)//null ,acc
//
//                .stopAndAdd(() -> {
//                    new SpecimenGripCommand(specimen, SpecimenSubsystem.SpecimenGripState.GRIP_CLOSE);
//                })
//
//                .afterTime(0, () -> new ViperCommand(intake, IntakeSubsystem.ViperState.INIT))
//                .afterTime(0.03, () -> new SpecimenArmCommand(specimen, SpecimenSubsystem.SpecimenArmState.SPECIMEN_PRE_DROP))
//                .afterTime(0.1, () -> {
//                    new SpecimenArmCommand(specimen, SpecimenSubsystem.SpecimenArmState.SPECIMEN_PRE_DROP);
//                    new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_MOD_INIT);
//                    new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_MOD_INIT);//0.2089
//                    new WristCommand(intake, IntakeSubsystem.WristState.SAMPLE_PICK);//0.969
//                })
//                .afterTime(0.5, () -> new SpecimenWristCommand(specimen, SpecimenSubsystem.SpecimenWristState.SPECIMEN_DROP))
//
//                //TODO 2ND LL PICK POSE
//                .setTangent(toRadians(135))
//                //TODO 2
//                .splineToLinearHeading(thirdScore, toRadians(135), baseVelPick, baseAccelConstraint2)
////                .stopAndAdd(() -> new AutoSpecimenDropSeq(specimen, 0, 4))
//                .build();
//
//        Action secondLL_Pick = drive.actionBuilder(thirdScore)
//                .setReversed(true)
//                .afterTime(0.1, () -> new SpecimenGripCommand(specimen, SpecimenSubsystem.SpecimenGripState.A_GRIP_OPEN))
//                .afterTime(0.1, () -> {
//                    new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK);
//                    new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_DROP);
//                    new ViperCommand(intake, IntakeSubsystem.ViperState.INIT);
//                    new WristCommand(intake, IntakeSubsystem.WristState.SAMPLE_DROP);
//                    new XExtensionCommand(intake, IntakeSubsystem.XExtensionState.HOME);
//                })
//                .afterTime(0.8, () -> {
//                    new AutoAfterSpecimenDrop(specimen);
//                    robot.intakeShoulder.setPosition(0.3606);
//                    robot.elbow.setPosition(0.601);
//                })
//                .afterTime(1.6, () -> {//0.8
//                    robot.viper.setPosition(0.25);//0.238
//                })
//                .afterTime(1.7, () -> {
//                    new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN);
//                })
//                //TODO DROP 2ND LIMELIGHT SAMPLE
//                .setTangent(toRadians(-45))
//                .splineToLinearHeading(new Pose2d(32, -66.50001, Math.toRadians(90)), Math.toRadians(-45), baseVelPick85, baseAccelPick)
//                .stopAndAdd(() -> {
//                    new SpecimenGripCommand(specimen, SpecimenSubsystem.SpecimenGripState.GRIP_CLOSE);
//                })
//
//                .afterTime(0, () -> new ViperCommand(intake, IntakeSubsystem.ViperState.INIT))
//                .afterTime(0.03, () -> new SpecimenArmCommand(specimen, SpecimenSubsystem.SpecimenArmState.SPECIMEN_PRE_DROP))
//                .afterTime(0.1, () -> {
//                    new SpecimenArmCommand(specimen, SpecimenSubsystem.SpecimenArmState.SPECIMEN_PRE_DROP);
//                    new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_MOD_INIT);
//                    new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_MOD_INIT);//0.2089
//                    new WristCommand(intake, IntakeSubsystem.WristState.SAMPLE_PICK);//0.969
//                })
//                .afterTime(0.5, () -> new SpecimenWristCommand(specimen, SpecimenSubsystem.SpecimenWristState.SPECIMEN_DROP))
//
//                //TODO 3RD SPECIMEN DROP POSE
//                .setTangent(toRadians(135))
//                //TODO 3
//                .splineToLinearHeading(preLoad, toRadians(135), null, baseAccelConstraint2)
//                .stopAndAdd(() -> new AutoSpecimenDropSeq(specimen, 0, 4))//0.2B
//                .afterTime(0.1, () -> new SpecimenGripCommand(specimen, SpecimenSubsystem.SpecimenGripState.A_GRIP_OPEN))
//                .afterTime(0.6, () -> new AutoAfterSpecimenDrop(specimen)) //0.8
//
//
//                .setReversed(true)
//                .afterTime(1, () -> new ASamplePrePick(intake, "FIRST_PRE_PICK"))
//                .splineToLinearHeading(spikeOne, toRadians(-10), null, baseAccelConstraint2)
//                //TODO 1ST SAMPLE PICK
//                //PICKING SEQ
//                .stopAndAdd(() -> {
//                    new ASamplePickSeq(intake, 0.1);
//                    new KSleep(0.1);//0.15
//                    new ASamplePrePick(intake, "AFTER_PICK");
//                })
//                //TODO 1ST SAMPLE DROP
//                .afterTime(0.5, () -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN))
//                .strafeToLinearHeading(spikeOneDrop, toRadians((-40)))//34, -43.0001
//
//                //TODO  2ND SAMPLE PICK
//                .afterTime(0, () -> new ASamplePrePick(intake, "FIRST_PRE_PICK"))//1.2
//                .strafeToLinearHeading(spikeTwo, toRadians(48))//42.5, -43
//                //PICKING SEQ
//                .stopAndAdd(() -> {
//                    new ASamplePickSeq(intake, 0.1);
//                    new KSleep(0.15);
//                    new ASamplePrePick(intake, "AFTER_PICK");
//                })
//
//                //TODO 2ND SAMPLE DROP
//                .afterTime(0.5, () -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN))
//                .strafeToLinearHeading(spikeTwoDrop, toRadians((-40)))
//
//                //TODO  3RD SAMPLE PICK
//                .afterTime(0.01, () -> intake.extendXtend(550, 1))
//                .afterTime(0.45, () -> new ASamplePrePick(intake, "FIRST_PRE_PICK"))
//                .strafeToLinearHeading(spikeThree, toRadians(48))
//                //PICKING SEQ
//                .stopAndAdd(() -> {
//                    new ASamplePickSeq(intake, 0.1);
//                    new KSleep(0.1);
////                    new ASamplePrePick(intake, "AFTER_PICK");
//                })
//                .afterTime(0, () -> {
//                    new ASamplePrePick(intake, "AFTER_PICK");
//                })
//                .afterTime(0.4, () -> {
//                    new XExtensionCommand(intake, IntakeSubsystem.XExtensionState.HOME);
//                    robot.elbow.setPosition(Globals.elbowSampleSideDrop);
//                    new WristCommand(intake, IntakeSubsystem.WristState.VERTICAL);
//                    robot.intakeShoulder.setPosition(Globals.shoulderSideDrop);
//                })
//
//                //TODO 3RD SAMPLE DROP
//                .afterTime(0.8, () -> {
//                    robot.viper.setPosition(0.25);
//                })
//                .afterTime(1, () -> {
//                    new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN);
//                })
//                .strafeToLinearHeading(specimenPick1, toRadians(90), baseVelPick, baseAccelConstraint2)
//                .stopAndAdd(() -> {
//                    new SpecimenGripCommand(specimen, SpecimenSubsystem.SpecimenGripState.GRIP_CLOSE);
//                })
//                .build();
//
//        //TODO ISKE UPAR HAT NHI LAGA EXCEPT FOR PICK TIME
//        //AFTER POSE STARTS HERE
//        Action after1stDropPath = drive.actionBuilder(new Pose2d(41, -66.5001, Math.toRadians(90)))
//
//                .afterTime(0, () -> new ViperCommand(intake, IntakeSubsystem.ViperState.INIT))
//                .afterTime(0.03, () -> new SpecimenArmCommand(specimen, SpecimenSubsystem.SpecimenArmState.SPECIMEN_PRE_DROP))
//                .afterTime(0.1, () -> {
//                    new SpecimenArmCommand(specimen, SpecimenSubsystem.SpecimenArmState.SPECIMEN_PRE_DROP);
//                    new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_MOD_INIT);
//                    new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_MOD_INIT);//0.2089
//                    new WristCommand(intake, IntakeSubsystem.WristState.SAMPLE_PICK);//0.969
//                })
//                .afterTime(0.5, () -> new SpecimenWristCommand(specimen, SpecimenSubsystem.SpecimenWristState.SPECIMEN_DROP))
//                .setReversed(false)
//                .setTangent(toRadians(135))
//                //TODO 4
//                .splineToLinearHeading(firstScore, toRadians(135), baseVelPick, baseAccelPick) //2
//                //SCORING SEQ
////                .stopAndAdd(() -> new AutoSpecimenDropSeq(specimen, 0, 4))//0.2B
//                .afterTime(0.1, () -> new SpecimenGripCommand(specimen, SpecimenSubsystem.SpecimenGripState.A_GRIP_OPEN))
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
//                })
//                .afterTime(1, () -> {
//                    robot.intakeShoulder.setPosition(Globals.shoulderSideDrop);
//                    robot.elbow.setPosition(Globals.elbowSampleSideDrop);
//                })
//                .afterTime(1.5, () -> {//0.8
//                    robot.viper.setPosition(Globals.viperSideDrop);//0.238
//                })
//                .afterTime(1.6, () -> { //1.
//                    new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN);
//                })
//                .setTangent(toRadians(-45))
//                .splineToLinearHeading(new Pose2d(32, -66.50001, Math.toRadians(90)), Math.toRadians(-45), baseVelPick, baseAccelPick)
//                .stopAndAdd(() -> {
//                    new SpecimenGripCommand(specimen, SpecimenSubsystem.SpecimenGripState.GRIP_CLOSE);
//                })
//
////                .afterTime(0, () -> new ViperCommand(intake, IntakeSubsystem.ViperState.INIT))
////                .afterTime(0.03, () -> new SpecimenArmCommand(specimen, SpecimenSubsystem.SpecimenArmState.SPECIMEN_PRE_DROP))
////                .afterTime(0.1, () -> {
////                    new SpecimenArmCommand(specimen, SpecimenSubsystem.SpecimenArmState.SPECIMEN_PRE_DROP);
////                    new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_MOD_INIT);
////                    new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_MOD_INIT);//0.2089
////                    new WristCommand(intake, IntakeSubsystem.WristState.SAMPLE_PICK);//0.969
////                })
////                .afterTime(0.5, () -> new SpecimenWristCommand(specimen, SpecimenSubsystem.SpecimenWristState.SPECIMEN_DROP))
////                .setTangent(toRadians(135)) //how it should start 145
////                // TDO 5
////                .splineToLinearHeading(sixthScore, Math.toRadians(135), baseVelPick, baseAccelConstraint2)
////                .stopAndAdd(() -> new AutoSpecimenDropSeq(specimen, 0, 4))//0.2B
//                .build();
//
//        Action after2ndDropPath = drive.actionBuilder(new Pose2d(32, -66.50001, Math.toRadians(90)))
//
//                .afterTime(0, () -> new ViperCommand(intake, IntakeSubsystem.ViperState.INIT))
//                .afterTime(0.03, () -> new SpecimenArmCommand(specimen, SpecimenSubsystem.SpecimenArmState.SPECIMEN_PRE_DROP))
//                .afterTime(0.1, () -> {
//                    new SpecimenArmCommand(specimen, SpecimenSubsystem.SpecimenArmState.SPECIMEN_PRE_DROP);
//                    new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_MOD_INIT);
//                    new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_MOD_INIT);//0.2089
//                    new WristCommand(intake, IntakeSubsystem.WristState.SAMPLE_PICK);//0.969
//                })
//                .afterTime(0.5, () -> new SpecimenWristCommand(specimen, SpecimenSubsystem.SpecimenWristState.SPECIMEN_DROP))
//                .setReversed(false)
//                .setTangent(toRadians(135))
//                //TODO 5
//                .splineToLinearHeading(sixthScore, toRadians(135), baseVelPick, baseAccelPick) //2
//                //SCORING SEQ
//                .build();
//
//
//        Action afterLastDropPath = drive.actionBuilder(sixthScore)//thirdScore
//                .afterTime(0.1, () -> new SpecimenGripCommand(specimen, SpecimenSubsystem.SpecimenGripState.A_GRIP_OPEN))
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
//                })
//                .afterTime(1, () -> {
//                    robot.intakeShoulder.setPosition(Globals.shoulderSideDrop);
//                    robot.elbow.setPosition(Globals.elbowSampleSideDrop);
//                })
//                .afterTime(1.5, () -> {//0.8
//                    robot.viper.setPosition(Globals.viperSideDrop);//0.238
//                })
//                .afterTime(1.6, () -> { //1.
//                    new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN);
//                })
//                .setTangent(toRadians(-45))
//                .splineToLinearHeading(new Pose2d(32, -66.50001, Math.toRadians(90)), Math.toRadians(-45), baseVelPick, baseAccelConstraint4)
//
//                .stopAndAdd(() -> {
//                    new SpecimenGripCommand(specimen, SpecimenSubsystem.SpecimenGripState.GRIP_CLOSE);
//                })
//
//                .afterTime(0, () -> new ViperCommand(intake, IntakeSubsystem.ViperState.INIT))
//                .afterTime(0.03, () -> new SpecimenArmCommand(specimen, SpecimenSubsystem.SpecimenArmState.SPECIMEN_PRE_DROP))
//                .afterTime(0.1, () -> {
//                    new SpecimenArmCommand(specimen, SpecimenSubsystem.SpecimenArmState.SPECIMEN_PRE_DROP);
//                    new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_MOD_INIT);
//                    new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_MOD_INIT);//0.2089
//                    new WristCommand(intake, IntakeSubsystem.WristState.SAMPLE_PICK);//0.969
//                })
//                .afterTime(0.5, () -> new SpecimenWristCommand(specimen, SpecimenSubsystem.SpecimenWristState.SPECIMEN_DROP))
//
//                .setTangent(toRadians(135))
//                //TODO 6
//                .splineToLinearHeading(fifthScore, Math.toRadians(135), baseVelPick, baseAccelConstraint4)
////                .stopAndAdd(() -> new AutoSpecimenDropSeq(specimen, 0, 4))//0.2B
//                .build();
//
//        Action afterPose = drive.actionBuilder(fifthScore)
//                .afterTime(0.1, () -> new SpecimenGripCommand(specimen, SpecimenSubsystem.SpecimenGripState.A_GRIP_OPEN))
//                .setReversed(true)
//                .afterTime(0, () -> {
//                    new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK);
//                    new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_DROP);
//                    new ViperCommand(intake, IntakeSubsystem.ViperState.INIT);
//                    new WristCommand(intake, IntakeSubsystem.WristState.SAMPLE_DROP);
//                    new XExtensionCommand(intake, IntakeSubsystem.XExtensionState.HOME);
//                })
//                .afterTime(0.8, () -> {
//                    new AutoAfterSpecimenDrop(specimen);
//                })
//
//                .splineToLinearHeading(new Pose2d(32, -66.50001, Math.toRadians(90)), Math.toRadians(-45), baseVelPick95, baseAccelConstraint4)
//                .stopAndAdd(() -> {
//                    new SpecimenGripCommand(specimen, SpecimenSubsystem.SpecimenGripState.GRIP_CLOSE);
//                })
//
//                .afterTime(0, () -> new ViperCommand(intake, IntakeSubsystem.ViperState.INIT))
//                .afterTime(0.03, () -> new SpecimenArmCommand(specimen, SpecimenSubsystem.SpecimenArmState.SPECIMEN_PRE_DROP))
//                .afterTime(0.1, () -> {
//                    new SpecimenArmCommand(specimen, SpecimenSubsystem.SpecimenArmState.SPECIMEN_PRE_DROP);
//                    new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_MOD_INIT);
//                    new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_MOD_INIT);//0.2089
//                    new WristCommand(intake, IntakeSubsystem.WristState.SAMPLE_PICK);//0.969
//                })
//                .afterTime(0.5, () -> new SpecimenWristCommand(specimen, SpecimenSubsystem.SpecimenWristState.SPECIMEN_DROP))
//                .setTangent(toRadians(135))
//                //TODO 7
//                .splineToLinearHeading(secondScore, Math.toRadians(135), baseVelPick95, baseAccelConstraint4)
//
////                .stopAndAdd(() -> new SpecimenGripCommand(specimen, SpecimenSubsystem.SpecimenGripState.GRIP_OPEN))
//////                .stopAndAdd(()->new AutoSpecimenDropSeq(specimen,0,4))
//                .afterTime(0.1, () -> new SpecimenGripCommand(specimen, SpecimenSubsystem.SpecimenGripState.GRIP_OPEN))
//                .splineToLinearHeading(new Pose2d(32, -66.50001, Math.toRadians(90)), Math.toRadians(-45), baseVelPick100, baseAccelConstraint4)
//
//                .build();
//
//
//        if (opModeInInit()) {
//            telemetry.addLine("ROBOT INIT MODE");
//            Actions.runBlocking(new SequentialAction(
//                    new InstantAction(() -> new InitialInitSeq(intake, specimen, elevator))
////                    new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_MOD_INIT)),
////                    new InstantAction(() -> new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_PICK))
//            ));
//            drive.navxMicro.initialize();
//
//        }
//        state = 1;
//        limit = 0;
//        VisionConst.x_range_min = 5;
//        sampleInRange = false;
//        scoreSpeci = false;
//        isPicked = false;
//        waitForStart();
//        limeUtils.limelight3A.start();
//        if (opModeIsActive()) {
//            LL_TD.start();
//            drive.navxMicro.initialize();
//
//            if (state == 1) {
//                Actions.runBlocking(new SequentialAction(
//                        new InstantAction(() -> scoreSpeci = true),
//                        PreloadPlusLL
//                ));
//                state = 2;
//            }
//            if (state == 2 && !limeUtils.blue_samples.isEmpty()) {
////                if (limit < Lpick) {
////                    limit += 1;
//                try {
//                    Actions.runBlocking(new SequentialAction(
//                            new SleepAction(0.1),
//                            new InstantAction(() -> limeUtils.getExtYawWrist(TARGET, Orien, telemetry)),
//                            LimePick.limePickSeqUpdated(llXtendDelay, 0.1, intake, specimen)
//                    ));
//                } catch (Exception e) {
//                }
//                state = 3;
////                }
//            } else {
//                new AutoSpecimenDropSeq(specimen, 0, 4);
//                state = 3;
//            }
//
//            if (state == 3) {
//                Actions.runBlocking(new SequentialAction(
//                        LL_DROP_AND_PICK
//                ));
//                state = 4;
//            }
//
//            if (state == 4 && !limeUtils.blue_samples.isEmpty()) {
//
//                try {
//                    Actions.runBlocking(new SequentialAction(
//                            new SleepAction(0.1),
//                            new InstantAction(() -> limeUtils.getExtYawWrist(TARGET, Orien, telemetry)),
//                            LimePick.limePickSeqUpdated(llXtendDelay, 0.1, intake, specimen)
//                    ));
//                } catch (Exception e) {
//                }
//                state = 5;
//
//            } else {
//                new AutoSpecimenDropSeq(specimen, 0, 4);
//                state = 5;
//            }
//
//            if (state == 5) {
//                Actions.runBlocking(new SequentialAction(
//                        secondLL_Pick,
//                        new InstantAction(() -> scoreSpeci = true)
//                ));
//                state = 6;
//            }
//
//            if (state == 6) {
//                Actions.runBlocking(new SequentialAction(
//                                after1stDropPath
//                        )
//                );
//                state = 7;
//            }
//            if (state == 7) {
//                Actions.runBlocking(new SequentialAction(
//                                after2ndDropPath
//                        )
//                );
//                state = 8;
//            }
//
//            if (state == 8 && !limeUtils.blue_samples.isEmpty()) {
////
//                try {
//                    Actions.runBlocking(new SequentialAction(
//                            new SleepAction(0.1),
//                            new InstantAction(() -> limeUtils.getExtYawWrist(TARGET, Orien, telemetry)),
//                            LimePick.limePickSeqUpdated(llXtendDelay, 0.1, intake, specimen)
//                    ));
//                } catch (Exception e) {
//                }
//                state = 9;
//
//            } else {
//                new AutoSpecimenDropSeq(specimen, 0, 4);
//                state = 9;
//            }
//
//            if (state == 9) {
//                Actions.runBlocking(new SequentialAction(
//                                afterLastDropPath
//                        )
//                );
//                state = 10;
//            }
//            if (state == 10) {
//                Actions.runBlocking(new SequentialAction(
//                        afterPose)
//                );
//                state = 11;
//            }
////            if (state == 9 && !limeUtils.blue_samples.isEmpty()) {
////
////                try {
////                    Actions.runBlocking(new SequentialAction(
////                            new SleepAction(0.1),
////                            new InstantAction(() -> limeUtils.getExtYawWrist(TARGET, Orien, telemetry)),
////                            LimePick.limePickSeqUpdated(llXtendDelay, 0.1, intake, specimen)
////                    ));
////                } catch (Exception e) {
////                }
////                state = 10;
////
////            } else {
////                new AutoSpecimenDropSeq(specimen, 0, 4);
////                state = 10;
////            }
//
//            LL_TD.interrupt();
//        }
//
//
//    }
//
//
//    public synchronized void update_target_position() {
//        try {
//            pickList = limeUtils.blue_samples;
//            Comparator<LimeLightUtils.Sample> comparatorX = Comparator
//                    .comparingDouble((LimeLightUtils.Sample sample) -> {
//                        double W_H = sample.preference;
//                        return W_H;
//                    })
//                    .thenComparingDouble((LimeLightUtils.Sample sample) -> {
//                        double y = sample.field_pos.y;
//                        return (y <= 3.25 && y >= -2.5) ? 0 : 1;
//                    })
//                    .thenComparingDouble((LimeLightUtils.Sample sample) -> {
//                        double x = sample.field_pos.x;
//                        return (x <= 17.25 && x >= 9.5) ? 0 : 1;
//                    })
//                    .thenComparingDouble((LimeLightUtils.Sample sample) -> {
//                        return (sample.field_pos.x);
//                    })
//                    .thenComparingDouble((LimeLightUtils.Sample sample) -> {
//                        return sample.field_pos.y;
//                    });
//
//            pickList.sort(comparatorX);//
//            TARGET = pickList.get(0).field_pos;
//            Orien = pickList.get(0).orientation;
//
//        } catch (Exception e) {
//        }
//
//        if (!pickList.isEmpty()) {//picklist =relevant same
//            sampleInRange = true;
//        } else {
//            sampleInRange = false;
//        }
//    }
//}