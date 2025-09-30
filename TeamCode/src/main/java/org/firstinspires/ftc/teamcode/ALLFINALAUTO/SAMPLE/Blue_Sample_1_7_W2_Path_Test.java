package org.firstinspires.ftc.teamcode.ALLFINALAUTO.SAMPLE;

import static org.firstinspires.ftc.teamcode.VisionUtils.VisionConst.sampleInRange;

import com.acmerobotics.roadrunner.AccelConstraint;
import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.AngularVelConstraint;
import com.acmerobotics.roadrunner.InstantAction;
import com.acmerobotics.roadrunner.MinVelConstraint;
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

import org.firstinspires.ftc.teamcode.MecanumDrive;
import org.firstinspires.ftc.teamcode.Sequences.KSleep;
import org.firstinspires.ftc.teamcode.Sequences2.AutoSeq.ASample_Score_PickP;
import org.firstinspires.ftc.teamcode.Sequences2.LimePick;
import org.firstinspires.ftc.teamcode.VisionUtils.LimeLightUtils;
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

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

//TODO CURRENT BEST (5-04-2025)
//AFTER TUNING CHANGE MINOR POSES.
//FIX FIRST DROPPING AND PICKING.
//SECOND PICKING POSES
//LL TRANSFER FROM PARALLEL TO SEQUENTIAL : FIX TRANSFER LL ONES
//LL DROPPING MAKE IT CONSISTENT


//CHECK TIME BACH RHA H KI NHI


//CURRENT UPDATED CODE
@Autonomous(group = "SAMPLE AUTO", name = "🔵 Sample 1+7 ")
public class Blue_Sample_1_7_W2_Path_Test extends LinearOpMode {

    //TODO PRESET POSES

    private Vector2d PRE_FIRST_PICK = new Vector2d(-58.5, -52.7);//-58.5,52.5
    private Vector2d FIRST_PICK = new Vector2d(-58, -52);//-58.5,52.5

    /*NEVER CHANGE Y POSE JUST ALTER EXTESNION FOR 2ND & 3RD */
    private int SEC_PICK_Y = 1000;
    private Vector2d SEC_PICK = new Vector2d(-63.1, -52);//-63.5, -52

    private int THIRD_PICK_Y = 1000;
    private Vector2d THIRD_PICK = new Vector2d(-67, -51);//66

    //TODO LL POSES
    //LL SUBMERSSIBLE POSES
    private Pose2d LL_Pick4 = new Pose2d(-23.1, -13, Math.toRadians(0));
    private Pose2d LL_Pick3 = new Pose2d(-22.01, -10, Math.toRadians(0));
    private Pose2d LL_Pick2 = new Pose2d(-22.001, -6.5, Math.toRadians(0));
    private Pose2d LL_Pick1 = new Pose2d(-23.0001, -4, Math.toRadians(0));


    /* OG WORKING
   private Pose2d LL_Pick4 = new Pose2d(-23.1, -10, Math.toRadians(0));
    private Pose2d LL_Pick3 = new Pose2d(-22.01, -9, Math.toRadians(0));
    private Pose2d LL_Pick2 = new Pose2d(-22.001, -7, Math.toRadians(0));
    private Pose2d LL_Pick1 = new Pose2d(-23.0001, -5.5, Math.toRadians(0));

     */

    //LL BUCKET POSES
    private Pose2d LL_score1 = new Pose2d(-53.0001, -60, Math.toRadians(50));
    private Pose2d LL_score2 = new Pose2d(-53.001, -60, Math.toRadians(50));
    private Pose2d LL_score3 = new Pose2d(-53.01, -60, Math.toRadians(50));
    private Pose2d LL_score4 = new Pose2d(-53.1, -60, Math.toRadians(50));

    private Pose2d Park = new Pose2d(-50, -56, Math.toRadians(50));


    private final RobotHardware robot = RobotHardware.getInstance();
    //Subsystems
    IntakeSubsystem intake = null;
    SpecimenSubsystem specimen = null;
    ElevatorSubsystem elevator = null;
    //Drive
    private MecanumDrive drive = null;

    //TODO  LIME-LIGHT STUFF BEGINS =========================================================================================================================

    public boolean isPicked = false;

    public int Lpick = 3;


    // TODO Lime light------------------------------------------------------------------------
    private Thread LL_TD;
    public boolean LL_Pick = false;
    public List<LimeLightUtils.Sample> pickList = new ArrayList<>();
    public List<LimeLightUtils.Sample> Removed_List = new ArrayList<>();


    public LimeLightUtils limeUtils;
    public Point TARGET = new Point(0, 0);
    public boolean Orien = false;
    public int state = 1;
    public double limit = 0;
    //TODO------------------------------------------------------------------------------------


    AccelConstraint baseAccelConstraint2 = new ProfileAccelConstraint(-45, 90);
    AccelConstraint baseAccelConstraint3 = new ProfileAccelConstraint(-45, 100);
    VelConstraint baseVelConstraint = new MinVelConstraint(Arrays.asList(new TranslationalVelConstraint(90), new AngularVelConstraint(Math.PI / 2)));


    @Override
    public void runOpMode() throws InterruptedException {
        limeUtils = new LimeLightUtils(hardwareMap);
        telemetry.setMsTransmissionInterval(100);
        limeUtils.limelight3A.pipelineSwitch(0);

        robot.init(hardwareMap, telemetry);

        intake = new IntakeSubsystem(robot);
        specimen = new SpecimenSubsystem(robot);
        elevator = new ElevatorSubsystem(robot);

        Pose2d startPose = new Pose2d(-41, -64, Math.toRadians(90));
        drive = new MecanumDrive(hardwareMap, startPose);

        //TODO LL THREAD
        LL_TD = new Thread(() -> {
            while (!Thread.currentThread().isInterrupted()) {
                try {
                    if (opModeIsActive()) {
                        // TODO Limelight

                        try {
                            limeUtils.clear_samples();
                            limeUtils.filter(limeUtils.limelight3A.getLatestResult(), telemetry);
                            update_target_position();
                        } catch (Exception e) {
                            telemetry.addLine("Sample not found");
                        }
//                        telemetry.addData("Auto Heading",Globals.autoToTeleHeading);
//                        telemetry.addData("IN RANGE", sampleInRange);
                        telemetry.update();

                    }
                    Thread.sleep(10);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                telemetry.update();
            }
        });


        //TODO ===============================================TRAJECTORIES =============================================================
        Action trajectoryAction = drive.actionBuilder(startPose)
                .afterTime(0, () -> {
                            new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.A_B1_SAMPLE_PREPICK);
                            new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.AUTO_HIGH_BASKET);//ext
                            new ElbowCommand(intake, IntakeSubsystem.ElbowState.A_B1_SAMPLE_PREPICK);
                            new WristCommand(intake, IntakeSubsystem.WristState.A_B1_SAMPLE_PREPICK);
                            new ViperCommand(intake, IntakeSubsystem.ViperState.INIT);
                        }
                )
                //BUCKET STARTS MOVING **TIMING IS IMP**
                .afterTime(0.1, () -> new BucketCommand(specimen, SpecimenSubsystem.BucketState.AUTO_DROP_XTRA_SAFE))
                .afterTime(0.3, () -> {
                    new XExtensionCommand(intake, IntakeSubsystem.XExtensionState.EXTREME);
                })
                .afterTime(0.8, () -> {
                    new ViperCommand(intake, IntakeSubsystem.ViperState.AUTOB1VIPER);
                }) //1


                //TODO PRELOAD DROP AND 1ST SAMPLE PICK    (Note AVOID CHANGING y MIGHT EFFECT DROPPING)
                .strafeToLinearHeading(PRE_FIRST_PICK, Math.toRadians(68))
                .waitSeconds(0.1)
                .strafeToLinearHeading(FIRST_PICK, Math.toRadians(68))

                .stopAndAdd(() -> {
                    //Pick
                    new ASample_Score_PickP(intake, elevator, specimen, 0.1, 0.3, "PRELOAD_FIRST");//0.3
                })
                .waitSeconds(0.5)
                .stopAndAdd(() -> {
                    new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN);
                    new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK);
                    new KSleep(0.025);
                    new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.CLOSE);
                    new KSleep(0.025);
                    new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.AUTO_HIGH_BASKET);
                })
                .afterTime(0.1, () -> {
                    new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_PREPICK);
                    new WristCommand(intake, IntakeSubsystem.WristState.SAMPLE_PICK);
                    new BucketCommand(specimen, SpecimenSubsystem.BucketState.AUTO_DROP_XTRA_SAFE);
                    new ViperCommand(intake, IntakeSubsystem.ViperState.INIT);
                    Actions.runBlocking(new InstantAction(() -> intake.extendXtend(SEC_PICK_Y, 1)));
                })
                //TODO 1ST SAMPLE SCORE AND 2ND SAMPLE PICK
                .strafeToLinearHeading(SEC_PICK, Math.toRadians(83.5))//-61, -52.5b //83.5
                .waitSeconds(0.4)//0.4
                .stopAndAdd(() -> {
                    new ASample_Score_PickP(intake, elevator, specimen, 0.1, 0.3, "SECOND");
                })
                .waitSeconds(0.5)
                .stopAndAdd(() -> {
                    new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN);
                    new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.A_B3_SAMPLE_PREPICK);//3rd
                    new KSleep(0.05);
                    new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.CLOSE);
                    new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.AUTO_HIGH_BASKET);
                })
                .afterTime(0.1, () -> {
                    new ElbowCommand(intake, IntakeSubsystem.ElbowState.A_B3_SAMPLE_PREPICK);//3rd
                    new BucketCommand(specimen, SpecimenSubsystem.BucketState.AUTO_DROP_XTRA_SAFE);
                    new WristCommand(intake, IntakeSubsystem.WristState.A_B3_SAMPLE_PICK);
                    Actions.runBlocking(new InstantAction(() -> intake.extendXtend(THIRD_PICK_Y, 1)));//TODO 3RD SAMPLE PICK Y
                })
                .afterTime(0.2, () -> {
                    Actions.runBlocking(
                            new SequentialAction(
                                    new InstantAction(() -> new ViperCommand(intake, IntakeSubsystem.ViperState.AUTOB3VIPER))//0.7339
//                                    new InstantAction(() -> intake.setWristWithViper(0.7, 0.7339)))
                            ));
                })
//               TODO 2ST SAMPLE SCORE AND 3ND SAMPLE PICK AND SCORE

                .strafeToLinearHeading(THIRD_PICK, Math.toRadians(95))
                .waitSeconds(0.45)
                .stopAndAdd(() -> {
                    //b3 pick
                    new ASample_Score_PickP(intake, elevator, specimen, 0.1, 0.3, "THIRD_SEQ");
                })
                .waitSeconds(0.5)
                .stopAndAdd(() -> {
                    new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN);
                    new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK);
                    new KSleep(0.05);
                    new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.CLOSE);
                    new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.AUTO_HIGH_BASKET);
                    new KSleep(0.05);
                    new BucketCommand(specimen, SpecimenSubsystem.BucketState.AUTO_DROP_XTRA_SAFE);
                    new KSleep(0.8);//0.75
                    new ASample_Score_PickP(intake, elevator, specimen, 0, 0, "THIRD");
                })
                .afterTime(0.25, () -> {
                    new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HOME);
                    new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.OPEN);
                    new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK);
                    new XExtensionCommand(intake, IntakeSubsystem.XExtensionState.HOME);
                    new WristCommand(intake, IntakeSubsystem.WristState.SAMPLE_PICK);
                })
                .afterTime(0.35, () -> new BucketCommand(specimen, SpecimenSubsystem.BucketState.INIT))
                .afterTime(0.85, () -> {
                    new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.AUTO_SAMPLE_TRANSFER);//TODO CANT BE THIS NEED TO TAKE VALUE ELSE IT WILL PUSH BUCKET.
                    new XExtensionCommand(intake, IntakeSubsystem.XExtensionState.HOME);
                    new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_PICK);
                })
                .setReversed(true)
                .setTangent(Math.toRadians(0))
                .splineToLinearHeading(LL_Pick1, Math.toRadians(0))//10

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

        state = 1;
        limit = 0;
        sampleInRange = false;
        isPicked = false;
        waitForStart();
        limeUtils.limelight3A.start();
        if (opModeIsActive() && !isStopRequested()) {
            LL_TD.start();

            if (state == 1) {
                Actions.runBlocking(new SequentialAction(
                        trajectoryAction,
                        new InstantAction(() -> state = 2)
                ));

            }

            // TODO First LL Pick
            if (state == 2) {
                try {
                    Actions.runBlocking(new SequentialAction(
                            new SleepAction(0.15),
                            new InstantAction(() -> limeUtils.getExtYawWrist(TARGET, Orien, telemetry)),
                            LimePick.limeSamplePickSeq(0.49, 0.1, intake, specimen),
                            new InstantAction(() -> state = 3)

                    ));
                } catch (Exception e) {
                }
            }
            //TODO GOING TO SCORE 1ST LLSAMPLE AND RETURN TO PICK 2ND LLSAMPLE
            Action LLbucketDrop1 = drive.actionBuilder(drive.pose)
                    .afterTime(0.1, () -> {
                        new ViperCommand(intake, IntakeSubsystem.ViperState.INIT);
                        new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK);
                        Actions.runBlocking(
                                new SequentialAction(
                                        new InstantAction(() -> new WristCommand(intake, IntakeSubsystem.WristState.SAMPLE_DROP)),
                                        new InstantAction(() -> new XExtensionCommand(intake, IntakeSubsystem.XExtensionState.HOME)),
                                        new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_DROP)),
                                        new InstantAction(() -> new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_DROP))
                                ));
                    })
                    .afterTime(0.7, () -> {
                        new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN);
                        new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK);

                    })

                    .afterTime(0.625, () -> {new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.CLOSE);})

//                    .afterTime(0.7, () -> {
//                        new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK);
//                        new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_PICK);
//                    })
                    .afterTime(0.8, () -> {
                        new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HIGH_BASKET_EXT);

                    })
                    .afterTime(0.9, () -> {
                        new BucketCommand(specimen, SpecimenSubsystem.BucketState.AUTO_DROP_SAFE);
                    })
                    .setTangent(Math.toRadians(-170))
                    .splineToLinearHeading(LL_score1, Math.toRadians(-120), null, baseAccelConstraint2)//-53.2001, -55
                    .stopAndAdd(() -> {
                        new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.SAFE);
                        new BucketCommand(specimen, SpecimenSubsystem.BucketState.AUTO_DROP_QUICK);
                        new KSleep(0.05);
                        new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.OPEN);
                        new BucketCommand(specimen, SpecimenSubsystem.BucketState.INIT);
                    })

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
                                LLbucketDrop1,
                                new InstantAction(() -> state = 4)


                        )
                );
//                state = 4;
            }
            if (state == 4) {
                try {
                    Actions.runBlocking(new SequentialAction(
                            new SleepAction(0.15),
                            new InstantAction(() -> limeUtils.getExtYawWrist(TARGET, Orien, telemetry)),
                            LimePick.limeSamplePickSeq(0.49, 0.1, intake, specimen),
                            new InstantAction(() -> state = 5)

                    ));
                } catch (Exception e) {
                }
            }

            //TODO GOING TO SCORE 2ND LLSAMPLE AND RETURN TO PICK 3RD LLSAMPLE
            Action LLbucketDrop2 = drive.actionBuilder(drive.pose)
                    .afterTime(0.1, () -> {
                        new ViperCommand(intake, IntakeSubsystem.ViperState.INIT);
                        Actions.runBlocking(
                                new SequentialAction(
                                        new InstantAction(() -> new WristCommand(intake, IntakeSubsystem.WristState.SAMPLE_DROP)),
                                        new InstantAction(() -> new XExtensionCommand(intake, IntakeSubsystem.XExtensionState.HOME)),
                                        new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_DROP)),
                                        new InstantAction(() -> new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_DROP))
                                ));
                    })
                    .afterTime(0.55, () -> {
                        new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN);
                        new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.CLOSE);
                    })
                    .afterTime(0.7, () -> {
                        new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK);
                        new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_PICK);
                    })
                    .afterTime(0.8, () -> {
                        new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HIGH_BASKET_EXT);

                    })
                    .afterTime(0.9, () -> {
                        new BucketCommand(specimen, SpecimenSubsystem.BucketState.AUTO_DROP_SAFE);
                    })
                    .setTangent(Math.toRadians(-170))
                    .splineToLinearHeading(LL_score2, Math.toRadians(-120), null, baseAccelConstraint2)//-53.2001, -55
                    .stopAndAdd(() -> {
                        new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.SAFE);
                        new BucketCommand(specimen, SpecimenSubsystem.BucketState.AUTO_DROP_QUICK);
                        new KSleep(0.05);
                        new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.OPEN);
                        new BucketCommand(specimen, SpecimenSubsystem.BucketState.INIT);
                    })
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
                                LLbucketDrop2,
                                new InstantAction(() -> state = 6)
                        )
                );
            }
            if (state == 6) {
                try {
                    Actions.runBlocking(new SequentialAction(
                            new SleepAction(0.15),
                            new InstantAction(() -> limeUtils.getExtYawWrist(TARGET, Orien, telemetry)),
                            LimePick.limeSamplePickSeq(0.49, 0.1, intake, specimen),
                            new InstantAction(() -> state = 7)

                    ));
                } catch (Exception e) {
                }
            }

            //TODO GOING TO SCORE 2ND LLSAMPLE AND RETURN TO PICK 3RD LLSAMPLE
            Action LLbucketDrop3 = drive.actionBuilder(drive.pose)
                    .afterTime(0.1, () -> {
                        new ViperCommand(intake, IntakeSubsystem.ViperState.INIT);
                        Actions.runBlocking(
                                new SequentialAction(
                                        new InstantAction(() -> new WristCommand(intake, IntakeSubsystem.WristState.SAMPLE_DROP)),
                                        new InstantAction(() -> new XExtensionCommand(intake, IntakeSubsystem.XExtensionState.HOME)),
                                        new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_DROP)),
                                        new InstantAction(() -> new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_DROP))
                                ));
                    })
                    .afterTime(0.55, () -> {
                        new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN);
                        new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.CLOSE);
                    })
                    .afterTime(0.7, () -> {
                        new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK);
                        new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_PICK);
                    })
                    .afterTime(0.8, () -> {
                        new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HIGH_BASKET_EXT);

                    })
                    .afterTime(0.9, () -> {
                        new BucketCommand(specimen, SpecimenSubsystem.BucketState.AUTO_DROP_SAFE);
                    })
                    .setTangent(Math.toRadians(-170))
                    .splineToLinearHeading(LL_score3, Math.toRadians(-120), baseVelConstraint, baseAccelConstraint3)//-53.2001, -55
                    .stopAndAdd(() -> {
                        new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.SAFE);
                        new BucketCommand(specimen, SpecimenSubsystem.BucketState.AUTO_DROP_QUICK);
                        new KSleep(0.1);
                        new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.OPEN);
                        new BucketCommand(specimen, SpecimenSubsystem.BucketState.INIT);
                    })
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
                Actions.runBlocking(new SequentialAction(LLbucketDrop3,
                        new InstantAction(() -> state = 8)
                ));
            }
            if (state == 8) {
                try {
                    Actions.runBlocking(new SequentialAction(
                            new SleepAction(0.15),
                            new InstantAction(() -> limeUtils.getExtYawWrist(TARGET, Orien, telemetry)),
                            LimePick.limeSamplePickSeq(0.49, 0.1, intake, specimen),
                            new InstantAction(() -> state = 9)

                    ));
                } catch (Exception e) {

                }
                state = 9;
            }
            //TODO GOING TO SCORE 2ND LLSAMPLE AND RETURN TO PICK 3RD LLSAMPLE KKK
            Action LL_Drop_4_PARK = drive.actionBuilder(drive.pose)
                    .afterTime(0.1, () -> {
                        new ViperCommand(intake, IntakeSubsystem.ViperState.INIT);
                        Actions.runBlocking(
                                new SequentialAction(
                                        new InstantAction(() -> new WristCommand(intake, IntakeSubsystem.WristState.SAMPLE_DROP)),
                                        new InstantAction(() -> new XExtensionCommand(intake, IntakeSubsystem.XExtensionState.HOME)),
                                        new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_DROP)),
                                        new InstantAction(() -> new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_DROP))
                                ));
                    })
                    .afterTime(0.55, () -> {
                        new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN);
                        new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.CLOSE);
                    })
                    .afterTime(0.7, () -> {
                        new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK);
                        new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_PICK);
                    })
                    .afterTime(0.8, () -> {
                        new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HIGH_BASKET_EXT);

                    })
                    .afterTime(0.9, () -> {
                        new BucketCommand(specimen, SpecimenSubsystem.BucketState.AUTO_DROP_SAFE);
                    })
                    .setTangent(Math.toRadians(-170))
                    .splineToLinearHeading(LL_score4, Math.toRadians(-120), baseVelConstraint, baseAccelConstraint3)//-53.2001, -55
                    .stopAndAdd(() -> {
                        new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.SAFE);
                        new BucketCommand(specimen, SpecimenSubsystem.BucketState.AUTO_DROP_QUICK);
                        new KSleep(0.1);//0.05
                        new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.OPEN);
                        new BucketCommand(specimen, SpecimenSubsystem.BucketState.INIT);
                    })
                    //TODO SUBMERSSIBLE TRAJECTORY FOR 3RD LLSAMPLE PICK
                    .setReversed(false)
                    .afterTime(0.2, () -> {//0.1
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
                    //PARK
                    .setTangent(Math.toRadians(80))
                    .splineToLinearHeading(Park, Math.toRadians(10), baseVelConstraint, baseAccelConstraint3)//10
                    .build();

            if (state == 9) {
                Actions.runBlocking(new SequentialAction(
                                LL_Drop_4_PARK,
                                new InstantAction(() -> state = 10)

                        )
                );
            }

            LL_TD.interrupt();
            state = 11;

        }
    }


    public synchronized void update_target_position() {
        try {
            pickList = limeUtils.yellow_samples;
            Comparator<LimeLightUtils.Sample> comparatorX = Comparator
//                    .comparingDouble((LimeLightUtils.Sample sample) -> {
//                        double W_H = sample.preference;
//                        return W_H;
//                    })
                    .comparingDouble((LimeLightUtils.Sample sample) -> {
                        double y = sample.field_pos.y;
                        return (y <= 3.25 && y >= -2.5) ? 0 : 1;
                    })
                    .thenComparingDouble((LimeLightUtils.Sample sample) -> {
                        double x = sample.field_pos.x;
                        return (x <= 17.25 && x >= 9.5) ? 0 : 1;
                    })
                    .thenComparingDouble((LimeLightUtils.Sample sample) -> {
                        return (sample.field_pos.x);
                    })
                    .thenComparingDouble((LimeLightUtils.Sample sample) -> {
                        return sample.field_pos.y;
                    });

            pickList.sort(comparatorX);//
            TARGET = pickList.get(0).field_pos;
            Orien = pickList.get(0).orientation;

        } catch (Exception e) {
        }
    }
}

//        public synchronized void update_target_position() {
//            try {
//                pickList = limeUtils.yellow_and_blue_samples;
//                Comparator<LimeLightUtils.Sample> comparatorX = Comparator
//                        .comparingDouble((LimeLightUtils.Sample sample) -> {
//                            double W_H = sample.preference;
//                            return W_H;
//                        })
//                        .thenComparingDouble((LimeLightUtils.Sample sample) -> {
//                            double y = sample.field_pos.y;
//                            return (y <= 3.25 && y >= -2.5) ? 0 : 1;
//                        })
//                        .thenComparingDouble((LimeLightUtils.Sample sample) -> {
//                            double x = sample.field_pos.x;
//                            return (x <= 17.25 && x >= 9.5) ? 0 : 1;
//                        })
//                        .thenComparingDouble((LimeLightUtils.Sample sample) -> {
//                            return (sample.field_pos.x);
//                        })
//                        .thenComparingDouble((LimeLightUtils.Sample sample) -> {
//                            return sample.field_pos.y;
//                        });
//
//                pickList.sort(comparatorX);//
//                TARGET = pickList.get(0).field_pos;
//                Orien = pickList.get(0).orientation;
//
//            } catch (Exception e) {
//            }
//        }


/*
.afterTime(0.1, () -> {
                        new ViperCommand(intake, IntakeSubsystem.ViperState.INIT);
                        Actions.runBlocking(
                                new SequentialAction(
                                        new InstantAction(() -> new WristCommand(intake, IntakeSubsystem.WristState.SAMPLE_DROP)),
                                        new InstantAction(() -> new XExtensionCommand(intake, IntakeSubsystem.XExtensionState.HOME)),
                                        new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_DROP)),
                                        new InstantAction(() -> new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_DROP))
                                ));
                    })
                    .afterTime(0.55, () -> {
                        new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN);
                        new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.CLOSE);
                    })
                    .afterTime(0.7, () -> {
                        new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK);
                        new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_PICK);
                    })
                    .afterTime(0.8, () -> {
                        new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HIGH_BASKET_EXT);

                    })
                    .afterTime(0.9, () -> {
                        new BucketCommand(specimen, SpecimenSubsystem.BucketState.AUTO_DROP_SAFE);
                    })
                    .setTangent(Math.toRadians(-170))
                    .splineToLinearHeading(LL_score2, Math.toRadians(-120), null, baseAccelConstraint2)//-53.2001, -55
                    .stopAndAdd(() -> {
                        new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.SAFE);
                        new BucketCommand(specimen, SpecimenSubsystem.BucketState.AUTO_DROP_QUICK);
                        new KSleep(0.05);
                        new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.OPEN);
                        new BucketCommand(specimen, SpecimenSubsystem.BucketState.INIT);
                    })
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
 */