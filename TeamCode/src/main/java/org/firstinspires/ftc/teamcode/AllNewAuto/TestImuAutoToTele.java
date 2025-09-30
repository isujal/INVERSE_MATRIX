package org.firstinspires.ftc.teamcode.AllNewAuto;


import static org.firstinspires.ftc.teamcode.VisionUtils.VisionConst.sampleInRange;
import static java.lang.Math.toRadians;

import com.acmerobotics.dashboard.config.Config;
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
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.MecanumDrive;
import org.firstinspires.ftc.teamcode.Sequences.KSleep;
import org.firstinspires.ftc.teamcode.Sequences.Sample.SamplePickSeq;
import org.firstinspires.ftc.teamcode.Sequences.Specimen.SpecimenReadyToDrop;
import org.firstinspires.ftc.teamcode.Sequences.autoseq.AutoAfterSpecimenDrop;
import org.firstinspires.ftc.teamcode.Sequences.autoseq.AutoSpecimenDropSeq;
import org.firstinspires.ftc.teamcode.Sequences.autoseq.InitialInitSeq;
import org.firstinspires.ftc.teamcode.VisionUtils.LimeLightUtils;
import org.firstinspires.ftc.teamcode.VisionUtils.VisionConst;
import org.firstinspires.ftc.teamcode.hardware.Globals;
import org.firstinspires.ftc.teamcode.hardware.RobotHardware;
import org.firstinspires.ftc.teamcode.instantcommands.ElbowCommand;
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

import java.util.Arrays;

@Config
@Disabled
@Deprecated
//TODO BLUE KA CODE H  WORKINNG BEST
@Autonomous
public class TestImuAutoToTele extends LinearOpMode {
    private RobotHardware robot = RobotHardware.getInstance();
    //Subsystems
    IntakeSubsystem intake = null;
    SpecimenSubsystem specimen = null;
    ElevatorSubsystem elevator = null;

    //Drive
    private static MecanumDrive drive = null;
    static Vector2d samplePick1 = new Vector2d(27, -42);//26, -43)

    //TODO SPECIMEN PICK
    public static double pickOffset = 4;
    public static Vector2d specimenPick1 = new Vector2d(30.5, -66);
    public static Vector2d specimenPick2 = new Vector2d(27 + 5, -66);
    public static Vector2d specimenPick3 = new Vector2d(27 + 5, -66);

    //TODO LIMELIGHT VARIABLES

    public boolean rotation = false;
    //TODO TESTING PROFILE ACCELERATION
    VelConstraint baseVelConstraint = new MinVelConstraint(Arrays.asList(
            new TranslationalVelConstraint(90),
            new AngularVelConstraint(Math.PI / 2)
    ));
    AccelConstraint baseAccelConstraint2 = new ProfileAccelConstraint(-45, 80);//90
    AccelConstraint baseAccelConstraint3 = new ProfileAccelConstraint(-45, 100);//90

    VelConstraint baseVelPick = new TranslationalVelConstraint(80);
    AccelConstraint baseAccelPick = new ProfileAccelConstraint(-45, 80);
    private Action dropSample, Specimen3and4;
    static double y_strafe = 0;
    private static Action strafeY = null;
    //TODO  LIME-LIGHT STUFF BEGINS =========================================================================================================================
    private boolean orient = false;
    private Point position = new Point(0, -1);
    public LimeLightUtils limeUtil = null;
    public static double state = 1;
    public static double limit = 0;
    public static boolean isPicked = false;

    @Override
    public void runOpMode() throws InterruptedException {
        robot.init(hardwareMap, telemetry);

        intake = new IntakeSubsystem(robot);
        specimen = new SpecimenSubsystem(robot);
        elevator = new ElevatorSubsystem(robot);

        limeUtil = new LimeLightUtils(hardwareMap);


//        Pose2d startPose = new Pose2d(0, 0, toRadians(90));
        Pose2d startPose = new Pose2d(0, 0, toRadians(90));

        drive = new MecanumDrive(hardwareMap, startPose);


        Thread limelightThread = new Thread(() -> {
            while (opModeIsActive()) {
                Globals.autoToTeleHeading=drive.pose.heading.toDouble();
                limeUtil.clear_samples();
                limeUtil.filter_color(limeUtil.limelight3A.getLatestResult(), telemetry, "Red");
                synchronized (this) {
                    update_target_sample();
                    limeUtil.getExtYawWrist(position, orient, telemetry);
                    telemetry.addData("In range ", sampleInRange);
                    telemetry.addData("limit ", limit);
                }
                limeUtil.print_samples(telemetry);
                telemetry.update();
            }
        });
        //TODO ===============================================TRAJECTORIES =============================================================




        if (opModeInInit()) {
            telemetry.addLine("ROBOT INIT MODE");
            Actions.runBlocking(new SequentialAction(
                    new InstantAction(() -> new InitialInitSeq(intake, specimen, elevator))
            ));

        }

        Action path=drive.actionBuilder(startPose)
                        .strafeToLinearHeading(new Vector2d(0,10),toRadians(60))
                                .build();


        telemetry.setMsTransmissionInterval(100);
        limeUtil.limelight3A.pipelineSwitch(0);
        state = 1;
        limit = 0;
        VisionConst.x_range_min = 5;
        sampleInRange = false;
        isPicked = false;
        waitForStart();
        limeUtil.limelight3A.start();
        limelightThread.start();
        if (opModeIsActive() && !isStopRequested()) {
            Actions.runBlocking(
                    new SequentialAction(
                            path
                    )
            );

        }


    }



    private void update_target_sample() {
        try {
            if (!limeUtil.relevantSamples.isEmpty()) {
                position = limeUtil.relevantSamples.get(0).field_pos;
                orient = limeUtil.relevantSamples.get(0).orientation;
                sampleInRange = true;
//                pos = orient ? Globals.vertical : Globals.horizontal;
            } else {
                sampleInRange = false;
            }

        } catch (Exception e) {
            telemetry.addData("No samples to add ", e);
        }
    }

}

/*
wrist -0.436
shoulder-0.3628
elbow-0.27

 */
