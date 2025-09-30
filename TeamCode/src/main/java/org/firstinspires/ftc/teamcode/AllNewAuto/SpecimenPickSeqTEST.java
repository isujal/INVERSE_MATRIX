package org.firstinspires.ftc.teamcode.AllNewAuto;


import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.roadrunner.AngularVelConstraint;
import com.acmerobotics.roadrunner.InstantAction;
import com.acmerobotics.roadrunner.MinVelConstraint;
import com.acmerobotics.roadrunner.Pose2d;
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
import org.firstinspires.ftc.teamcode.TwoDeadWheelLocalizer;
import org.firstinspires.ftc.teamcode.instantcommands.BucketCommand;
import org.firstinspires.ftc.teamcode.instantcommands.BucketFlapCommand;
import org.firstinspires.ftc.teamcode.instantcommands.ElbowCommand;
import org.firstinspires.ftc.teamcode.instantcommands.ElevatorCommand;
import org.firstinspires.ftc.teamcode.instantcommands.IntakeGripperCommand;
import org.firstinspires.ftc.teamcode.instantcommands.ShoulderCommand;
import org.firstinspires.ftc.teamcode.instantcommands.ViperCommand;
import org.firstinspires.ftc.teamcode.instantcommands.WristCommand;
import org.firstinspires.ftc.teamcode.instantcommands.XExtensionCommand;
import org.firstinspires.ftc.teamcode.hardware.RobotHardware;
import org.firstinspires.ftc.teamcode.subsystem.ElevatorSubsystem;
import org.firstinspires.ftc.teamcode.subsystem.IntakeSubsystem;
import org.firstinspires.ftc.teamcode.subsystem.SpecimenSubsystem;

import java.util.Arrays;

@Config
@Autonomous
@Disabled
@Deprecated
//@Disabled
public class SpecimenPickSeqTEST extends LinearOpMode {
    private RobotHardware robot = RobotHardware.getInstance();
    //Subsystems
    IntakeSubsystem intake = null;
    SpecimenSubsystem specimen = null;
    ElevatorSubsystem elevator = null;

    //Drive
    private MecanumDrive drive = null;
    static Vector2d samplePick1 = new Vector2d(27, -42);//26, -43)


    //TODO SPECIMEN PICK
    public static double pickOffset = 4;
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


        if (opModeInInit()) {
            telemetry.addLine("ROBOT INIT MODE");
//            Actions.runBlocking(new SequentialAction(
//                     new InstantAction(() -> new InitialInitSeq(intake, specimen, elevator))
//                     new SleepAction(0.5),
//                     new InstantAction(() -> new SpecimenGripCommand(specimen, SpecimenSubsystem.SpecimenGripState.GRIP_CLOSE))
//            ));

        }


        waitForStart();
//
//        Actions.runBlocking(new SequentialAction(
//                trajectoryAction
//        ));
        while (opModeIsActive()) {
            telemetry.addData("x", drive.pose.position.x);
            telemetry.addData("y", drive.pose.position.y);
            telemetry.addData("heading (deg)", Math.toDegrees(drive.pose.heading.toDouble()));
            telemetry.addData(" Navx heading (deg)", TwoDeadWheelLocalizer.robotHeading);
            telemetry.update();

            if (gamepad1.right_bumper) {
                new SamplePickSeq(intake, SamplePickSeq.PickState.FIRST_PRE_PICK);
            }
            if (gamepad1.left_bumper) {
                Actions.runBlocking(new SequentialAction(
                        new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PICK)),
                        new SleepAction(0.1),
                        new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.CLOSE)),
                        new SleepAction(0.2),
                        new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK))
//                        new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PICK),
//                    new KSleep(0.1),
//                    new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.CLOSE),
//                    new KSleep(0.2),
//                    new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK)
                ));
            }

            if (gamepad1.a) {
                Actions.runBlocking(new SequentialAction(
                        new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN)),
                        new SleepAction(0.15),
                        new InstantAction(() -> new WristCommand(intake, IntakeSubsystem.WristState.SAMPLE_PICK)),
                        new InstantAction(() -> new ElbowCommand(intake, IntakeSubsystem.ElbowState.GRIP_MODE)),
                        new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.INIT)),
                        new SleepAction(0.1),
                        new InstantAction(() -> new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.CLOSE)),
                        new InstantAction(() -> new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HIGH_BASKET)),
                        new InstantAction(() -> new BucketCommand(specimen, SpecimenSubsystem.BucketState.DROP))
                ));
            }

            if (gamepad1.b) {
                Actions.runBlocking(new SequentialAction(
                        new InstantAction(() -> new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.SAFE)),
                        new SleepAction(0.2),
                        new InstantAction(() -> new BucketCommand(specimen, SpecimenSubsystem.BucketState.INIT)),
                        new InstantAction(() -> new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HOME)),
                        new InstantAction(() -> new XExtensionCommand(intake, IntakeSubsystem.XExtensionState.HIGH)),
                        new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK)),
                        new InstantAction(() -> new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.OPEN))
                ));

            }

            if (gamepad1.back) {
                Actions.runBlocking(new SequentialAction(
                        new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN))

                ));

            }


        }


    }
}
/*
 .stopAndAdd(() -> new SamplePickSeq(intake, 1))
                .waitSeconds(0.1)
                .stopAndAdd(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PICK))
                .waitSeconds(0.2)
                .stopAndAdd(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.CLOSE))
//                .stopAndAdd(() ->new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_AFTER_PICK))
                .waitSeconds(0.1)
                //TODO DROP 1
                .afterTime(0.1, () -> {
                    new WristCommand(intake, IntakeSubsystem.WristState.VERTICAL);

                    new XExtensionCommand(intake, IntakeSubsystem.XExtensionState.HOME);
                    new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.INIT);
                    new ElbowCommand(intake, IntakeSubsystem.ElbowState.INIT);
                })
                .strafeToLinearHeading(new Vector2d(-54.2001, -54.5), Math.toRadians(45))

//                .waitSeconds(0.15)
                .stopAndAdd(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN))
                .waitSeconds(0.15)
                .stopAndAdd(() -> {
                    new WristCommand(intake, IntakeSubsystem.WristState.SAMPLE_PICK);
                    new ElbowCommand(intake, IntakeSubsystem.ElbowState.GRIP_MODE);
                    new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.INIT);
                })
 */


/*
Specimen

            if(gamepad1.a ) {
                Actions.runBlocking(
                        new SequentialAction(
                                new InstantAction(() -> new SamplePickSeq(intake, 1)),
                                new SleepAction(0.6)
                                , new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PICK))
                                ,new SleepAction(0.2)
                                , new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.CLOSE))
                                , new SleepAction(0.4)
                        )
//                                ,new InstantAction(()->new ElbowCommand(intake, IntakeSubsystem.ElbowState.SAMPLE_PICK)))
                );
            }

                if(gamepad1.left_bumper){
                    Actions.runBlocking(new SequentialAction(
                            new InstantAction(() -> new InitialInitSeq(intake, specimen, elevator))

                    ));
                }

                if(gamepad1.right_bumper){
                   Actions.runBlocking(
                           new SequentialAction(
                                   new InstantAction(()->new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.SAMPLE_PRE_PICK))
                           )
                   );
                }
                if(gamepad1.dpad_up){
                    Actions.runBlocking(new SequentialAction(
                            new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.INIT)),
                            new InstantAction(() -> new ElbowCommand(intake, IntakeSubsystem.ElbowState.INIT)),
                            new SleepAction(0.3),
                            new InstantAction(() -> new IntakeGripperCommand(intake, IntakeSubsystem.IntakeGripperState.OPEN)),
                            new SleepAction(0.1),
                            new InstantAction(() -> new ElbowCommand(intake, IntakeSubsystem.ElbowState.GRIP_MODE)),
                            new InstantAction(() -> new ShoulderCommand(intake, IntakeSubsystem.ShoulderState.INIT)),
                            new SleepAction(0.2),
                            new InstantAction(() -> new BucketFlapCommand(specimen, SpecimenSubsystem.BuckFlapState.CLOSE)),
                            new SleepAction(0.15),
                            new InstantAction(() -> new ElevatorCommand(elevator, ElevatorSubsystem.ElevatorState.HIGH_BASKET)),
                            new SleepAction(0.15),
                            new InstantAction(() -> new BucketCommand(specimen, SpecimenSubsystem.BucketState.DROP))

                    ));
                }

 */