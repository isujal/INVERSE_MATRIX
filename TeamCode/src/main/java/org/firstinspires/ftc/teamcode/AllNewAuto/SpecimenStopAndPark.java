package org.firstinspires.ftc.teamcode.AllNewAuto;


import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.AngularVelConstraint;
import com.acmerobotics.roadrunner.InstantAction;
import com.acmerobotics.roadrunner.MinVelConstraint;
import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.SequentialAction;
import com.acmerobotics.roadrunner.TranslationalVelConstraint;
import com.acmerobotics.roadrunner.Vector2d;
import com.acmerobotics.roadrunner.VelConstraint;
import com.acmerobotics.roadrunner.ftc.Actions;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.MecanumDrive;
import org.firstinspires.ftc.teamcode.Sequences.InitSeq;
import org.firstinspires.ftc.teamcode.Sequences.Sample.SamplePickSeq;
import org.firstinspires.ftc.teamcode.Sequences.Specimen.SpecimenReadyToDrop;
import org.firstinspires.ftc.teamcode.Sequences.autoseq.AutoAfterSpecimenDrop;
import org.firstinspires.ftc.teamcode.Sequences.autoseq.AutoSpecimenDropSeq;
import org.firstinspires.ftc.teamcode.Sequences.autoseq.InitialInitSeq;
import org.firstinspires.ftc.teamcode.TwoDeadWheelLocalizer;
import org.firstinspires.ftc.teamcode.instantcommands.IntakeGripperCommand;
import org.firstinspires.ftc.teamcode.instantcommands.XExtensionCommand;
import org.firstinspires.ftc.teamcode.hardware.Globals;
import org.firstinspires.ftc.teamcode.hardware.RobotHardware;
import org.firstinspires.ftc.teamcode.subsystem.ElevatorSubsystem;
import org.firstinspires.ftc.teamcode.subsystem.IntakeSubsystem;
import org.firstinspires.ftc.teamcode.subsystem.SpecimenSubsystem;

import java.util.Arrays;


@Autonomous
@Disabled
@Deprecated
public class SpecimenStopAndPark extends LinearOpMode {
    private RobotHardware robot = RobotHardware.getInstance();
    //Subsystems
    IntakeSubsystem intake = null;
    SpecimenSubsystem specimen = null;
    ElevatorSubsystem elevator = null;

    //Drive
    private MecanumDrive drive = null;
    static Vector2d samplePick1 = new Vector2d(27, -42);//26, -43)


    //TODO SPECIMEN PICK
    public static Vector2d specimenPick1 = new Vector2d(30.5, -66);
    public static Vector2d specimenPick2 = new Vector2d(27 + 5, -66);
    public static Vector2d specimenPick3 = new Vector2d(27 + 5, -66);

    //TODO TESTING PROFILE ACCELERATION
    VelConstraint baseVelConstraint = new MinVelConstraint(Arrays.asList(
            new TranslationalVelConstraint(90.0),
            new AngularVelConstraint(Math.PI / 2)
    ));


    @Override
    public void runOpMode() throws InterruptedException {
        robot.init(hardwareMap, telemetry);

        intake = new IntakeSubsystem(robot);
        specimen = new SpecimenSubsystem(robot);
        elevator = new ElevatorSubsystem(robot);

        Pose2d startPose = new Pose2d(17.5, -64, Math.toRadians(90));
        drive = new MecanumDrive(hardwareMap, startPose);


        //TODO ===============================================TRAJECTORIES =============================================================


        Action trajectoryAction = drive.actionBuilder(drive.pose)
                //TODO -SPECIMEN DROP

                .stopAndAdd(() -> new SpecimenReadyToDrop(specimen, 2))//fast mode 2
                .strafeToConstantHeading((new Vector2d(3, -30.5)))

//                .stopAndAdd(() -> new AutoSpecimenDropSeq(specimen, 0.2, 1))
                .stopAndAdd(() -> new AutoSpecimenDropSeq(specimen, 0.15, 2))
                .waitSeconds(0.1)
                .afterTime(0.3, () -> new AutoAfterSpecimenDrop(specimen))
                .strafeToConstantHeading((new Vector2d(3, -38)))

                //TODO -GOTO SAMPLE PICK
                .afterTime(1, () -> new SamplePickSeq(intake, 1))
                .strafeToLinearHeading(samplePick1, Math.toRadians(30))
                .waitSeconds(0.15)//0.5
                .stopAndAdd(() -> {
                    new XExtensionCommand(intake, IntakeSubsystem.XExtensionState.MID, 1);
                    new InstantAction(() -> robot.viper.setPosition(0.3539));
                })
                .waitSeconds(0.15)
                .stopAndAdd(() -> new XExtensionCommand(intake, IntakeSubsystem.XExtensionState.HIGH, 0.8))
                .waitSeconds(0.15)
                .stopAndAdd(() -> robot.elbow.setPosition(Globals.elbowSampleAfterPick))
                .waitSeconds(0.25)


//                //TODO  1 SAMPLE DROPPED
                .afterTime(0.8, () -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN))//0.7
                .strafeToLinearHeading(new Vector2d(35, -49), Math.toRadians(-30))//34, -49
                .waitSeconds(0.2)//0.5
                .stopAndAdd(() -> new XExtensionCommand(intake, IntakeSubsystem.XExtensionState.MID, 0.8))

//                //TODO 2 SAMPLE PICK
                .strafeToLinearHeading(new Vector2d(35, -38), Math.toRadians(30))//new Vector2d(34, -40)
                .stopAndAdd(() -> {
                    new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.CLOSE);
                })
                .waitSeconds(0.15)
                .stopAndAdd(() -> new XExtensionCommand(intake, IntakeSubsystem.XExtensionState.HIGH, 0.8))
                .waitSeconds(0.15)
                .stopAndAdd(() -> robot.elbow.setPosition(Globals.elbowSampleAfterPick))
                .waitSeconds(0.15)
                //TODO  2 SAMPLE DROPPED
                .afterTime(0.9, () -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN))
                .strafeToLinearHeading(new Vector2d(40, -50), Math.toRadians(-30))
                .waitSeconds(0.2)//0.5
                .stopAndAdd(() -> new XExtensionCommand(intake, IntakeSubsystem.XExtensionState.MID, 0.8))

                //TODO 3 SAMPLE PICK
                .strafeToLinearHeading(new Vector2d(46, -38), Math.toRadians(30))//new Vector2d(35, -38)
                .stopAndAdd(() -> {
                    new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.CLOSE);
                })
                .waitSeconds(0.15)
                .stopAndAdd(() -> new XExtensionCommand(intake, IntakeSubsystem.XExtensionState.HIGH, 0.8))
                .waitSeconds(0.15)
                .stopAndAdd(() -> robot.elbow.setPosition(Globals.elbowSampleAfterPick))
                .waitSeconds(0.15)//0.25
                //TODO  3 SAMPLE DROPPED
                .afterTime(0.9, () -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN))
                .strafeToLinearHeading(new Vector2d(34, -50), Math.toRadians(-30))
                .waitSeconds(0.2)//0.2
                .stopAndAdd(() -> new InitSeq(intake, specimen, elevator))

                //TODO GOTO PICK SPECIEMEN 1
                .strafeToLinearHeading(new Vector2d(30.5, -63), Math.toRadians(90))//new Vector2d(43, -45.01)
                //TODO PICK SPECIEMEN 1
                .strafeToLinearHeading(specimenPick1, Math.toRadians(90))//new Vector2d(27, -64.5)
                .stopAndAdd(() -> new SpecimenReadyToDrop(specimen))
                .waitSeconds(0.2)
                //TODO SPECIMEN DROP 1
//                .setReversed(false)
//                .splineToLinearHeading(new Pose2d(0,-30.5, Math.toRadians(90)),Math.toRadians(90)) //spline
                .strafeToLinearHeading(new Vector2d(2, -30.5), Math.toRadians(90))
                .stopAndAdd(() -> new AutoSpecimenDropSeq(specimen, 0.5, 2))
                .waitSeconds(0.1)
                .afterTime(0.3, () -> new AutoAfterSpecimenDrop(specimen))
                //TODO SPECIMEN PICK2
                .strafeToLinearHeading(specimenPick2, Math.toRadians(90))//new Vector2d(27+pickOffset, -65.01)
                .stopAndAdd(() -> new SpecimenReadyToDrop(specimen))
                .waitSeconds(0.1)
                //TODO SPECIMEN DROP 2
//                .setReversed(false)
//                .splineToLinearHeading(new Pose2d(2,-30.5, Math.toRadians(90)),Math.toRadians(90))
                .strafeToLinearHeading(new Vector2d(0, -30.5), Math.toRadians(90))
                .stopAndAdd(() -> new AutoSpecimenDropSeq(specimen, 0.15, 2))
                .waitSeconds(0.1)
                .afterTime(0.3, () -> new AutoAfterSpecimenDrop(specimen))                //TODO PICK SPECIEMEN 3
                .strafeToLinearHeading(specimenPick3, Math.toRadians(90))//new Vector2d(27, -64.5)
                .stopAndAdd(() -> new SpecimenReadyToDrop(specimen))
                .waitSeconds(0.1)
                //TODO SPECIMEN DROP 3
//                .setReversed(false)
                .splineToLinearHeading(new Pose2d(-1, -30.5, Math.toRadians(90)), Math.toRadians(90), baseVelConstraint)
                .stopAndAdd(() -> new AutoSpecimenDropSeq(specimen, 0.15, 2))
                .build();


        if (opModeInInit()) {
            telemetry.addLine("ROBOT INIT MODE");
            Actions.runBlocking(new SequentialAction(
                    new InstantAction(() -> new InitialInitSeq(intake, specimen, elevator))
//                    new SleepAction(0.5),
//                    new InstantAction(() -> new SpecimenGripCommand(specimen, SpecimenSubsystem.SpecimenGripState.GRIP_CLOSE))

                    //TODO PRELOAD DIFF
//            new InstantAction(() -> new SpecimenArmCommand(specimen, SpecimenSubsystem.SpecimenArmState.SPECIMEN_AUTO_INIT)),
//                    new SleepAction(0.5),
//            new InstantAction(() -> new SpecimenWristCommand(specimen, SpecimenSubsystem.SpecimenWristState.SPECIMEN_DROP))

            ));

        }


        waitForStart();

        Actions.runBlocking(new SequentialAction(
                trajectoryAction
        ));
        while (opModeIsActive()) {
            telemetry.addData("x", drive.pose.position.x);
            telemetry.addData("y", drive.pose.position.y);
            telemetry.addData("heading (deg)", Math.toDegrees(drive.pose.heading.toDouble()));
            telemetry.addData(" Navx heading (deg)", TwoDeadWheelLocalizer.robotHeading);
            telemetry.update();
        }


    }
}
