package org.firstinspires.ftc.teamcode.AllTeleop.NEW;

import static org.firstinspires.ftc.teamcode.Sequences.InitSeq.InitSeqFastAction;
import static org.firstinspires.ftc.teamcode.Sequences.Sample.SamplePrePickSeq.UpdtaedSamplePrePickSeqAction;
import static org.firstinspires.ftc.teamcode.Sequences.Specimen.SpecimenDropSeq.SpecimenDropSeqAction;
import static org.firstinspires.ftc.teamcode.Sequences.Specimen.SpecimenReadyToDrop.SpecimenReadyToDrop;
import static org.firstinspires.ftc.teamcode.VisionUtils.VisionConst.sampleInRange;

import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.InstantAction;
import com.acmerobotics.roadrunner.ParallelAction;
import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.SequentialAction;
import com.acmerobotics.roadrunner.SleepAction;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.navigation.CurrentUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.teamcode.MecanumDrive;
import org.firstinspires.ftc.teamcode.Sequences.Sample.TeleSamplePickSeq;
import org.firstinspires.ftc.teamcode.Sequences.TeleInit;
import org.firstinspires.ftc.teamcode.Sequences2.LimePick;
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
import org.firstinspires.ftc.teamcode.instantcommands.SpecimenArmCommand;
import org.firstinspires.ftc.teamcode.instantcommands.SpecimenGripCommand;
import org.firstinspires.ftc.teamcode.instantcommands.SpecimenWristCommand;
import org.firstinspires.ftc.teamcode.instantcommands.ViperCommand;
import org.firstinspires.ftc.teamcode.instantcommands.WristCommand;
import org.firstinspires.ftc.teamcode.instantcommands.XExtensionCommand;
import org.firstinspires.ftc.teamcode.subsystem.ElevatorSubsystem;
import org.firstinspires.ftc.teamcode.subsystem.IntakeSubsystem;
import org.firstinspires.ftc.teamcode.subsystem.SpecimenSubsystem;
import org.opencv.core.Point;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;


//GG
@Config
@TeleOp(group = "ATELEOP", name = "SOLO LIMELIGHT W TEST COmp")
public class Solo_Limelight_NewComparator extends LinearOpMode {

    //TODO ADD CONDITION IN HIGH HANG IF LIFTER IS ALREADY UP THEN ONLYU CLUTCH AND HANG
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
    public static int lowHangUP = 3100;
    public static int lowHangSafe = 1400;
    public static int lowHangDown = 0;
    private ElapsedTime buttonDebounce;

    private boolean YFlag = false;
    private boolean colorTransferFlag = false;

    private boolean targetInRange = false;
    // TODO Limelight Calibration Values

    public static List<LimeLightUtils.Sample> pickList = new ArrayList<>();
    public static List<LimeLightUtils.Sample> F_pickList = new ArrayList<>();
    public static List<LimeLightUtils.Sample> Removed_List = new ArrayList<>();
    public static LimeLightUtils limeUtil;
    public static Point TARGET = new Point(0, 0);
    public static boolean Orien = false;
    // Todo LimeLight End

    public static double xtendllT=0.49;
    public static double dt=0.1;

    @Override
    public void runOpMode() throws InterruptedException {
        robot.init(hardwareMap, telemetry);
        drive = new MecanumDrive(hardwareMap, new Pose2d(0, 0, Globals.autoToTeleHeading));

        intake = new IntakeSubsystem(robot);
        specimen = new SpecimenSubsystem(robot);
        elevator = new ElevatorSubsystem(robot);
        limeUtil = new LimeLightUtils(hardwareMap);
        buttonDebounce = new ElapsedTime();


        Gamepad CG1 = new Gamepad();
        Gamepad PG1 = new Gamepad();

        Gamepad CG2 = new Gamepad();
        Gamepad PG2 = new Gamepad();

        if (opModeInInit()) {
            new TeleInit(intake, specimen, elevator);
        }

        while (opModeInInit()) {
            AutoToInit(gamepad1, gamepad2);

        }
        ThresholdDistanceSample = 20;
        ThresholdDistance = 30;
        robot.resetEncoder();
        // Limelight
        limeUtil = new LimeLightUtils(hardwareMap);
        telemetry.setMsTransmissionInterval(100);
        limeUtil.limelight3A.pipelineSwitch(0);
        //TODO ROBOT-INIT
        targetInRange = false;
        waitForStart();
        limeUtil.limelight3A.start();

        while (opModeIsActive()) {

            PG1.copy(CG1);
            CG1.copy(gamepad1);
            PG2.copy(CG2);
            CG2.copy(gamepad2);

            scheduler = updateAction();

            //DRIVE
            if (gamepad1.left_trigger > 0.25 || autoSlowMode) {
                speed = 0.35;
                strafe = 0.35;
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

            if (targetInRange) {
                gamepad1.rumble(1, 1, 400);
            }
//TODO====================================================   LIMELIGHT  ============================================================================

            if (CG1.left_trigger > 0 && !(PG1.left_trigger > 0) && buttonDebounce.seconds() >= 0.2) {

                scheduler.add(
                        new SequentialAction(
                                new InstantAction(() ->limeUtil.getExtYawWrist(TARGET,Orien,telemetry)),
                                new ParallelAction(
                                        intake.Gripper(IntakeSubsystem.IntakeGripperState.OPEN),
                                        intake.XExtension(IntakeSubsystem.XExtensionState.LL_EXT),
                                        intake.Shoulder(IntakeSubsystem.ShoulderState.LL_SHOULDER_PRE_PICK),//
                                        intake.Elbow(IntakeSubsystem.ElbowState.LL_ELBOW_PREPICK),//0.14
                                        intake.Wrist(IntakeSubsystem.WristState.LL_WRIST), //TODO LL WRIST UPDATE
                                        intake.Viper(IntakeSubsystem.ViperState.LL_VIPER),  //TODO LL VIPER UPDATE
                                        /** Intake Pick **/
                                        new SequentialAction(
                                                new SleepAction(0.45),
                                                new ParallelAction(
                                                        new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN)),
                                                        new InstantAction(() -> new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_PICK_TELE)),
                                                        new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PICK_TELE))//SAMPLEPICK
                                                ),
                                                new SleepAction(0.15),
                                                new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.CLOSE)),
                                                new SleepAction(0.2)//0.25 CB
//                                                new InstantAction(()-> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK)),
                                        )
                                        /** Specimen Arm **/

                                                        )
                ));
            } else {
                targetInRange = false; // Reset flag if trigger is not pressed
            }

            if (CG1.back  && !(PG1.back) && buttonDebounce.seconds() >= 0.2) {

                scheduler.add(
                        new SequentialAction(
                                new InstantAction(() ->limeUtil.getExtYawWrist(TARGET,Orien,telemetry)),
                                LimePick.limePickSeqTele(xtendllT, dt, intake, specimen)
                        )
                );
            } else {
                targetInRange = false; // Reset flag if trigger is not pressed
            }

//TODO=================================================== DRIVER CONTROL ===============================================================================================

            //TODO ROBOT INIT
            if (CG1.dpad_up && !PG1.dpad_up && buttonDebounce.seconds() >= 0.2) {          /* - TO ADD SAFE KILL CODE  */
                scheduler.add(new SequentialAction(
//                        InitSeqFastAction(intake, specimen, elevator)
                        new InstantAction(() -> new XExtensionCommand(intake, IntakeSubsystem.XExtensionState.HOME)),
                        new InstantAction(()-> new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.OPEN)),
                        new InstantAction(() -> new BucketCommand(specimen, SpecimenSubsystem.BucketState.INIT)),
                        new InstantAction(() -> new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HOME)),
                        new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN)),
                        new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_MOD_INIT)),
                        new InstantAction(() -> new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_MOD_INIT)),
                        new InstantAction(() -> new WristCommand(intake, IntakeSubsystem.WristState.INIT)),
                        new InstantAction(() -> new ViperCommand(intake, IntakeSubsystem.ViperState.INIT))
                ));
                buttonDebounce.reset();
            }

            //TODO SAMPLE PRE-PICK
            if (CG1.right_bumper && !PG1.right_bumper && elevator.elevateState.equals(ElevatorSubsystem.ElevatorState.HOME)) {
                if (intake.xextensionState.equals(IntakeSubsystem.XExtensionState.INIT) || intake.xextensionState.equals(IntakeSubsystem.XExtensionState.EXTREME) || intake.xextensionState.equals(IntakeSubsystem.XExtensionState.HOME) || intake.xextensionState.equals(IntakeSubsystem.XExtensionState.LOW) || intake.xextensionState.equals(IntakeSubsystem.XExtensionState.HIGH)) {
                    scheduler.add(new SequentialAction(
                            UpdtaedSamplePrePickSeqAction(intake, X_EXTENSION_PRESETS[xExtenCounter - 1], 0.3),
                            new InstantAction(() -> autoSlowMode = true)
                    ));
                }

            }

            //TODO======================================= SAMPLE ========================================================


            //TODO======================================= SAMPLE PICK =================================================

            /* BACK- Kills color sensor and make it as manual controlled.
               X-
             */
            if (gamepad1.back) {
                ThresholdDistanceSample = 250;
            }

            if (gamepad1.x && elevator.elevateState.equals(ElevatorSubsystem.ElevatorState.HOME)) {

                scheduler.add(new SequentialAction(
                        TeleSamplePickSeq.PickSequence(intake, "k"),       //TODO TUNE TIME
                        new InstantAction(() -> colorTransferFlag = true)
                ));
            }

            if (colorTransferFlag && robot.colorSensor.getDistance(DistanceUnit.MM) < ThresholdDistanceSample) {
                scheduler.add(new SequentialAction(
                        new InstantAction(() -> new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_DROP)),
                        new InstantAction(() -> new WristCommand(intake, IntakeSubsystem.WristState.SAMPLE_DROP)),
                        new InstantAction(() -> new XExtensionCommand(intake, IntakeSubsystem.XExtensionState.HOME)),
                        new SleepAction(0.25),
                        new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_DROP)),
                        new SleepAction(0.1),
                        new InstantAction(() -> colorTransferFlag = false),
                        new InstantAction(() -> autoSlowMode = false)
                ));
            } else if (colorTransferFlag && robot.xExtension.getCurrentPosition() > 10) {
                scheduler.add(new SequentialAction(
                        new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN)),
                        new InstantAction(() -> colorTransferFlag = false)
                ));

            }


            //TODO GRIPPER MODE
            if (!intake.xextensionState.equals(IntakeSubsystem.XExtensionState.HOME)) {

                if (gamepad1.y && !YFlag) {
                    if (intake.wristState.equals(IntakeSubsystem.WristState.SAMPLE_PICK) || intake.wristState.equals(IntakeSubsystem.WristState.SAMPLE_DROP)) {
                        scheduler.add(new SequentialAction(new InstantAction(() -> new WristCommand(intake, IntakeSubsystem.WristState.VERTICAL)),
                                new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN))));

                    } else if (intake.wristState.equals(IntakeSubsystem.WristState.VERTICAL)) {
                        scheduler.add(new SequentialAction(new InstantAction(() -> new WristCommand(intake, IntakeSubsystem.WristState.SAMPLE_PICK)),
                                new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN))));

                    }
                    YFlag = true;
                } else if (!gamepad1.y) {
                    YFlag = false;
                }
            }


            //TODO======================================= SAMPLE TRANSFER =================================================


//

            if (CG1.right_trigger > 0.3 && PG1.right_trigger > 0.3 && elevator.elevateState.equals(ElevatorSubsystem.ElevatorState.HOME)) {
                scheduler.add(
                        new SequentialAction(
                                new InstantAction(() -> new XExtensionCommand(intake, IntakeSubsystem.XExtensionState.HIGH)),
//                                new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK)),

//                                new InstantAction(() -> new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_PICK)),
                                new InstantAction(() -> robot.intakeShoulder.setPosition(0.3978)),

                                new InstantAction(() -> robot.elbow.setPosition(0.772)),
                                new InstantAction(() -> new WristCommand(intake, IntakeSubsystem.WristState.INIT)),
                                new SleepAction(0.4),
                                new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN)),
                                new SleepAction(0.15),//25
                                new InstantAction(() -> new XExtensionCommand(intake, IntakeSubsystem.XExtensionState.HOME)),
                                new InstantAction(() -> new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_PICK)),
                                new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.INIT)),
                                new InstantAction(() -> autoSlowMode = false)

                        )
                );

            }

            if (gamepad1.left_stick_button) {
                autoSlowMode = false;
            }

            if (gamepad1.a && elevator.elevateState.equals(ElevatorSubsystem.ElevatorState.HOME)) {
                scheduler.add(
                        new SequentialAction(
                                new InstantAction(() -> new XExtensionCommand(intake, IntakeSubsystem.XExtensionState.INIT)),
                                new InstantAction(() -> {
                                    robot.intakeShoulder.setPosition(Globals.shoudlerSampleSideDrop); //shoudlerSampleSideDrop
                                    robot.elbow.setPosition(Globals.elbowSampleSideDrop); //elbowSampleSideDrop
                                }),
                                new SleepAction(0.1),
                                new InstantAction(() -> {
                                    robot.viper.setPosition(Globals.viperSideDrop); //viperSideDrop
                                }),
                                new SleepAction(0.2),
                                new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN)),
                                new SleepAction(0.25),
                                new InstantAction(() -> new ViperCommand(intake, IntakeSubsystem.ViperState.INIT)),
                                new SleepAction(0.15),
                                new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_DROP)),
                                new InstantAction(() -> new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_DROP)),
                                new InstantAction(() -> new WristCommand(intake, IntakeSubsystem.WristState.INIT))

                        )
                );
            }


            //TODO======================================= SAMPLE DROP =================================================
            if (specimen.armState.equals(SpecimenSubsystem.SpecimenArmState.SPECIMEN_PICK)) {

//                int extensionPose=robot.xExtension.getCurrentPosition();
                //TODO MANUAL LIFTER UP
                if (gamepad1.b && robot.xExtension.getCurrentPosition() <= 10) {
                    scheduler.add(new SequentialAction(
                            new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN)),
                            new SleepAction(0.15),
                            new InstantAction(() -> new WristCommand(intake, IntakeSubsystem.WristState.SAMPLE_PICK)),
                            new InstantAction(() -> new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_PREPICK)),
                            new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.INIT)),
                            new SleepAction(0.1),
                            new InstantAction(() -> new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.CLOSE)),
                            new InstantAction(() -> new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HIGH_BASKET)),
                            new InstantAction(() -> new BucketCommand(specimen, SpecimenSubsystem.BucketState.DROP)),
                            new InstantAction(() -> autoSlowMode = false)
                    ));
                }

                //TODO MANUAL LIFTER DOWN
                if (gamepad1.dpad_down && !elevator.elevateState.equals(ElevatorSubsystem.ElevatorState.HOME)) {
//                    slowMode(false);
                    scheduler.add(new SequentialAction(
                            new InstantAction(() -> autoSlowMode = false),
                            new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK)),
                            new InstantAction(() -> new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.OPEN)),
                            new SleepAction(0.45),
                            new InstantAction(() -> new BucketCommand(specimen, SpecimenSubsystem.BucketState.INIT)),
                            new SleepAction(0.5),
                            new InstantAction(() -> new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HOME))

                    ));
                    gamepad1.rumble(1, 1, 300);
                }


            }


//TODO=================================================== OPERATOR CONTROL ===============================================================================================

            //LB RB A
            //TODO======================================= SPECIMEN ======================================================

            if (elevator.elevateState.equals(ElevatorSubsystem.ElevatorState.HOME)) {

                //TODO AUTO PICK
                if ((robot.specimenColor.getDistance(DistanceUnit.MM) < ThresholdDistance) && (specimen.armState.equals(SpecimenSubsystem.SpecimenArmState.INIT) || specimen.armState.equals(SpecimenSubsystem.SpecimenArmState.SPECIMEN_PICK))) {

                    scheduler.add(
//                            SpecimenReadyToDrop(intake, specimen, robot)
                            SpecimenReadyToDrop(specimen)

                    );
                }

                //TODO MANUAL PICK
                if (CG2.right_bumper && !PG2.right_bumper && (specimen.armState.equals(SpecimenSubsystem.SpecimenArmState.INIT) || specimen.armState.equals(SpecimenSubsystem.SpecimenArmState.SPECIMEN_PICK))) {
                    scheduler.add(
                            SpecimenReadyToDrop(specimen)
                    );
                }

                //TODO MANUAL DROP
                if (CG1.left_bumper && !PG1.left_bumper && specimen.armState.equals(SpecimenSubsystem.SpecimenArmState.SPECIMEN_PRE_DROP)) {
                    scheduler.add(new SequentialAction(
                            SpecimenDropSeqAction(specimen, intake, 0.25),
                            new InstantAction(() -> specimenDone = true)
                    ));
                }

                //TODO AUTO SPECIMEN ARM INIT
//                if ((specimenDone && -gamepad1.left_stick_y > -0.2)) {
//                    scheduler.add(new SequentialAction(                                             /*SPECIMEN ARM AUTO INIT=PICK-POS*/
//                            new SleepAction(timerSpecimenDrop),
//                            new InstantAction(() -> new SpecimenGripCommand(specimen, SpecimenSubsystem.SpecimenGripState.GRIP_OPEN)),
//                            new InstantAction(() -> new SpecimenWristCommand(specimen, SpecimenSubsystem.SpecimenWristState.SPECIMEN_PICK)),
//                            new InstantAction(() -> new SpecimenArmCommand(specimen, SpecimenSubsystem.SpecimenArmState.SPECIMEN_PICK)),
//                            new InstantAction(() -> {
//                                specimenDone = false;
//                            })
//                    ));
//                }


                //TODO MANUAL SPECIMEN ARM INIT
                if ((specimenDone && gamepad2.a)) {
                    scheduler.add(new SequentialAction(                                             //FOR FAST INIT
                            new InstantAction(() -> new SpecimenGripCommand(specimen, SpecimenSubsystem.SpecimenGripState.GRIP_OPEN)),
                            new InstantAction(() -> new SpecimenWristCommand(specimen, SpecimenSubsystem.SpecimenWristState.SPECIMEN_PICK)),
                            new InstantAction(() -> new SpecimenArmCommand(specimen, SpecimenSubsystem.SpecimenArmState.SPECIMEN_PICK)),
                            new InstantAction(() -> {
                                specimenDone = false;
                            })
                    ));
                    slowMode(false);
                }

            }

            //TODO=================================================== X-EXTENSION  ======================================================

            if (CG2.right_trigger > 0.3 && !(PG2.right_trigger > 0.3)) {
                if (xtendDebounce.seconds() >= xtendDebounceDelay) {
                    xExtenCounter++;
                }
                if (intake.shoulderState.equals(IntakeSubsystem.ShoulderState.SAMPLE_PICK) || intake.shoulderState.equals(IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK)) {
                    scheduler.add(new SequentialAction(
                            new InstantAction(() -> new XExtensionCommand(intake, X_EXTENSION_PRESETS[xExtenCounter - 1]))
                    ));
                }

            } else if (CG2.left_trigger > 0.3 && !(PG2.left_trigger > 0.3)) {
                if (xtendDebounce.seconds() >= xtendDebounceDelay) {
                    xExtenCounter--;
                }
                if (intake.shoulderState.equals(IntakeSubsystem.ShoulderState.SAMPLE_PICK) || intake.shoulderState.equals(IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK)) {
                    scheduler.add(new SequentialAction(
                            new InstantAction(() -> new XExtensionCommand(intake, X_EXTENSION_PRESETS[xExtenCounter - 1]))
                    ));
                }
            }


            if (xExtenCounter >= 4) {
                xExtenCounter = 4;
            }
            if (xExtenCounter <= 1) {
                xExtenCounter = 1;
            }


            //TODO==================================================== DRIVE ======================================================

            if (gamepad1.right_stick_button) {                                                                      //Reset IMU
                drive.navxMicro.initialize();
            }

            //TODO =============================== HANGER ===============================
            if (gamepad2.dpad_up) {  //add if specimen arm-state pick else if sp drop follow diff seq
                extendLowHangWithVelocity(lowHangUP, 3000);
                scheduler.add(
                        new SequentialAction(
                                new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PICK)),
                                new InstantAction(() -> new SpecimenArmCommand(specimen, SpecimenSubsystem.SpecimenArmState.SPECIMEN_DROP)),
                                new SleepAction(0.3),
                                new InstantAction(() -> new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HIGH_BASKET))//SAME VALUE AS BASKET
                        ));
//                slowMode(false);
            }
//            else if (gamepad2.back) { // reset Hanger
//                extendLowHangWithVelocity(lowHangDown, 3000);
//                scheduler.add(
//                        new SequentialAction(
//                                new InstantAction(() -> new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HIGH_BASKET)),//SAME VALUE AS BASKET
//                                new SleepAction(0.9),
//                                new InstantAction(() -> new SpecimenArmCommand(specimen, SpecimenSubsystem.SpecimenArmState.SPECIMEN_DROP))
////
//                        ));
//            }
            else if (gamepad2.dpad_down) {
                scheduler.add(new SequentialAction(
                        new InstantAction(() -> extendLowHangWithVelocity(lowHangSafe, 3000)),
                        new InstantAction(() -> new ClutchCommand(elevator, ElevatorSubsystem.CLutchState.HANG)),
                        new InstantAction(() -> new BucketCommand(specimen, SpecimenSubsystem.BucketState.INIT)),
                        new SleepAction(1),
                        new InstantAction(() -> new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HANG))
                ));
            }


            //LIMELIGHT
//            limeUtil.clear_samples();
//
//            limeUtil.filter_color(limeUtil.limelight3A.getLatestResult(), telemetry, "Blue");

            limeUtil.filter(limeUtil.limelight3A.getLatestResult(),telemetry);
            update_target_position();
            limeUtil.print_samples(telemetry);
            limeUtil.clear_samples();

            if (sampleInRange) {
//                robot.led.setMode();
                robot.led.setState(false);
            } else {
                robot.led.setState(true);
            }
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


    private void slowMode(boolean slowMode) {
        speed = slowMode ? 0.35 : 1;
        strafe = slowMode ? 0.35 : 1;
        turn = slowMode ? 0.3 : 0.75;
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
        telemetry.addData("LED STATE", robot.led.getState());
        telemetry.addData("SAMPLE IN RANGE", sampleInRange);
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

    // TODO Limelight Target set method +++++++++++++++++++++++++++++++++
    public static void update_target_position(){
        try{
//                pickList = limeUtil.yellow_and_blue_samples;
//                pickList = limeUtil.yellow_and_blue_samples;

                pickList = limeUtil.blue_samples;

            Comparator<LimeLightUtils.Sample> comparatorX = Comparator
//                    .comparingDouble((LimeLightUtils.Sample sample) -> {
//                        double W_H = sample.preference;
////                        return (W_H <= 1.4 && W_H >=0.8) ? 1 : 0;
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
                        double xPos=(sample.field_pos.x);
                        return xPos;
                    })
                    .thenComparingDouble((LimeLightUtils.Sample sample) -> {
                        double yPos=sample.field_pos.y;
                        return yPos;
                    });



            pickList.sort(comparatorX);//
            TARGET = pickList.get(0).field_pos;
            Orien = pickList.get(0).orientation;
        }
        catch (Exception e){
        }
    }

}

