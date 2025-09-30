package com.example.meepmeeptesting;

import static java.lang.Math.toRadians;

import com.acmerobotics.roadrunner.AccelConstraint;
import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.ProfileAccelConstraint;
import com.acmerobotics.roadrunner.Vector2d;
import com.noahbres.meepmeep.MeepMeep;
import com.noahbres.meepmeep.roadrunner.DefaultBotBuilder;
import com.noahbres.meepmeep.roadrunner.entity.RoadRunnerBotEntity;

public class Specimen_2_5 {
    public static Pose2d firstSamplePick = new Pose2d(32 - 0.5, -47, Math.toRadians(48));
    public static Vector2d secondSamplePick = new Vector2d(41 - 0.999 - 0.5 + 1.5 + 0.5, /*-47.5*/-46.5 - 0.5);
    public static Vector2d thirdSamplePick = new Vector2d(50.5, -46.5);


//    static AccelConstraint baseAccelConstraintSpeci = new ProfileAccelConstraint(-45, 90);

    public static Vector2d preloadSpeciScore = new Vector2d(11, -31.6);
    public static Pose2d firstSpeciScore = new Pose2d(/*7.5*/8.25, -31.5, Math.toRadians(90));
    ///  ond score --> LL pick 1
//    public static  Vector2d firstSpeciPick = new Vector2d(48.00, -63.0);
    public static Pose2d firstSpeciPick = new Pose2d(48.00, -63.0, Math.toRadians(90));

    public static Pose2d secondSpeciScore = new Pose2d(5.5, -30, Math.toRadians(90));
    public static Pose2d thirdSpeciScore = new Pose2d(/*3*/-3, -30.5, Math.toRadians(90));
    public static Pose2d fourthSpeciScore = new Pose2d(2, -30, Math.toRadians(90));
    public static Pose2d fifthSpeciScore = new Pose2d(/*-1.5*/-1, -30, Math.toRadians(90));

    public static Vector2d firstSampleDrop = new Vector2d(32.0001, -46.80001);
    public static Vector2d secondSampleDrop = new Vector2d(40.00, -47.0);


    //TODO M
    public static Pose2d preLoad = new Pose2d(5, -31, toRadians(90));
    public static Pose2d spikeOne = new Pose2d(36, -46.8, toRadians(48));
    public static Vector2d spikeTwo = new Vector2d(42.2, -43.5);//42.5, -43.5
    public static Vector2d spikeThree = new Vector2d(54.5, -43.7);//54.5, -43.5
    public static Pose2d spikeOneDrop = new Pose2d(36, -46.8, toRadians(-40));
    public static Vector2d spikeTwoDrop = new Vector2d(42.2, -43.5);//42.5, -43.5
    public static Vector2d spikeThreeDrop = new Vector2d(54.5, -43.7);//54.5, -43.5


    public static Vector2d specimenPick1 = new Vector2d(41, -66.50001);
    public static Pose2d firstScore = new Pose2d(3.5, -31.01, toRadians(90));
    public static Pose2d secondScore = new Pose2d(-4.5, -31.001, Math.toRadians(90));
    public static Pose2d thirdScore = new Pose2d(-2.5, -29.40001, Math.toRadians(90));
    public static Pose2d fourScore = new Pose2d(-1, -30.0001, Math.toRadians(90));
    public static Pose2d fifthScore = new Pose2d(1, -30.001, Math.toRadians(90));


    public static void main(String[] args) {
        MeepMeep meepMeep = new MeepMeep(600);


        RoadRunnerBotEntity myBot = new DefaultBotBuilder(meepMeep)
                .setDimensions(14, 16)
                .setConstraints(80, 80, Math.toRadians(180), Math.toRadians(180), 13)
                .build();

        myBot.runAction(myBot.getDrive().actionBuilder(new Pose2d(17.5-11.29921, -64, Math.toRadians(90)))

//                .setTangent(-80)
                .splineToLinearHeading(thirdScore, toRadians(90))//toRadians(110)
                .setReversed(true)
                //TODO  1ST LL DROP AND PICK 2ND PRELOAD
                .setTangent(toRadians(-60))
                .splineToLinearHeading(new Pose2d(32, -66.50001, Math.toRadians(90)), Math.toRadians(-45))

                //TODO 2ND LL PICK
                .setTangent(135)
                .splineToLinearHeading(firstScore, toRadians(135))//toRadians(110)

                .setReversed(true)
                .setTangent(toRadians(-60))
                .splineToLinearHeading(new Pose2d(32, -66.50001, Math.toRadians(90)), Math.toRadians(-45))

                .setTangent(135)
                .splineToLinearHeading(preLoad, toRadians(135))//toRadians(110)

                .setReversed(true)
                .splineToLinearHeading(spikeOne, toRadians(-10))


//                .splineToLinearHeading(preLoad, toRadians(110))
//                .setReversed(true)
//                .splineToLinearHeading(spikeOne, toRadians(-10))
//                .strafeToLinearHeading(firstSampleDrop, Math.toRadians((-40)))
//                .strafeToLinearHeading(secondSamplePick, Math.toRadians(48))
//                .strafeToLinearHeading(secondSampleDrop, Math.toRadians((-40)))
//                .strafeToLinearHeading(thirdSamplePick, Math.toRadians(48))
//                .strafeToLinearHeading(firstSpeciPick, Math.toRadians((90)))

//                .splineToLinearHeading(preLoad, toRadians(110))
//                .setReversed(true)
//                .splineToLinearHeading(spikeOne, toRadians(-10))
//                //iske upar take same  rakhsakta h
//                .strafeToLinearHeading(new Vector2d(34, -44.0001), toRadians((-48)))//34, -43.0001
//                .strafeToLinearHeading(spikeTwo, toRadians(48))//42.5, -43
//                .strafeToLinearHeading(new Vector2d(40.00, -46), toRadians((-48)))
//                .strafeToLinearHeading(spikeThree, toRadians(48))
//                .strafeToLinearHeading(specimenPick1, toRadians(90))


                //TODO NEW PATH
//                .splineToConstantHeading(new Vector2d(5,-31), Math.toRadians(90))
//                        .setReversed(true)
//                .splineToLinearHeading((firstSamplePick),Math.toRadians(35))
//
//                .strafeToLinearHeading(firstSampleDrop, Math.toRadians((-40)))
//                .strafeToLinearHeading(secondSamplePick, Math.toRadians(48))
//                .strafeToLinearHeading(secondSampleDrop, Math.toRadians((-40)))
//                .strafeToLinearHeading(thirdSamplePick, Math.toRadians(48))
//                .strafeToLinearHeading(firstSpeciPick, Math.toRadians((90)))

                .build());

        meepMeep.setBackground(MeepMeep.Background.FIELD_INTO_THE_DEEP_OFFICIAL)
                .setDarkMode(true)
                .setBackgroundAlpha(0.95f)
                .addEntity(myBot)
                .start();
    }
}