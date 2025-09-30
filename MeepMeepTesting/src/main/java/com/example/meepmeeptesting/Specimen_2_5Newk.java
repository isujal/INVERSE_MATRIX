package com.example.meepmeeptesting;

import static java.lang.Math.toRadians;

import com.acmerobotics.roadrunner.AccelConstraint;
import com.acmerobotics.roadrunner.AngularVelConstraint;
import com.acmerobotics.roadrunner.MinVelConstraint;
import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.ProfileAccelConstraint;
import com.acmerobotics.roadrunner.TranslationalVelConstraint;
import com.acmerobotics.roadrunner.Vector2d;
import com.acmerobotics.roadrunner.VelConstraint;
import com.noahbres.meepmeep.MeepMeep;
import com.noahbres.meepmeep.roadrunner.DefaultBotBuilder;
import com.noahbres.meepmeep.roadrunner.entity.RoadRunnerBotEntity;

import java.util.Arrays;

public class Specimen_2_5Newk {
    public static Vector2d preloadSpeciScore = new Vector2d(5.32, -31.5);
    public static Pose2d preloadSpeciScorePose2D = new Pose2d(5.32, -31.5, Math.toRadians(90));// new Pose2d(/*7.5*/8.25, -31.5,Math.toRadians(90));
    public static Pose2d firstSpeciScore = new Pose2d(/*3*/-3, -31.5, Math.toRadians(90));// new Pose2d(/*7.5*/8.25, -31.5,Math.toRadians(90));
    public static Pose2d secondSpeciScore = new Pose2d(/*-1.5*/ 9.5, -30 - 1.5, Math.toRadians(90));// new Pose2d(5.5, -30,Math.toRadians(90));
    public static Pose2d thirdSpeciScore = new Pose2d(7.4, -30, Math.toRadians(90));// new Pose2d(/*3*/-3, -30.5,Math.toRadians(90));
    public static Pose2d fourthSpeciScore = new Pose2d(-0.92, -30, Math.toRadians(90));// new Pose2d(2, -30,Math.toRadians(90));
    public static Pose2d fifthSpeciScore = new Pose2d(1.16, -30, Math.toRadians(90));// new Pose2d(/*-1.5*/-1, -30,Math.toRadians(90));
    public static Pose2d sixthSpeciScore = new Pose2d(3.24, -30, Math.toRadians(90));// new Pose2d(/*-1.5*/-1, -30,Math.toRadians(90));

    // TODO PICKING POSES
    public static Vector2d firstSpeciPick = new Vector2d(48.00 - 1, -63.0);
    public static Pose2d firstSpeciPickPose2D = new Pose2d(36 - 0.5 + 1, -63.0 + 0.5, Math.toRadians(90));
    public static Pose2d secondSpeciPick = new Pose2d(36 - 0.5 + 1, -63.0 + 0.5, Math.toRadians(90));

    public static Pose2d thirdSpeciPick = new Pose2d(48.00 - 1.5 + 1.5, -63.0, Math.toRadians(90));
    public static Vector2d thirdSpeciPickVector2D = new Vector2d(48.00 - 1.5 + 1.5, -63.0);

    public static Pose2d fourthSpeciPick = new Pose2d(36 - 0.5 + 1, -63.0 + 0.5, Math.toRadians(90));
    public static Pose2d fifthSpeciPick = new Pose2d(36 - 0.5 + 1, -63.0 + 0.5, Math.toRadians(90));
    public static Pose2d sixthSpeciPick = new Pose2d(36 - 0.5 + 1, -63.0 + 0.5, Math.toRadians(90));


    //TODO SPECIMEN PICK
    public static Pose2d preLoad = new Pose2d(5.85, -31, toRadians(90)); //3     pose 5.5
    //TODO  PRESET 1 PICK AND DROP
    public static Pose2d spikeOne = new Pose2d(35.5, -47, toRadians(48));
    public static Vector2d spikeOneDrop = new Vector2d(39, -46.001);

    //TODO  PRESET 2 PICK AND DROP
    public static Vector2d spikeTwo = new Vector2d(42 /*+ 0.2*/, -(43.5)/*45.2*/);
    public static Vector2d spikeTwoDrop = new Vector2d(42 + 4, -45.01);//42.5, -43.5
    public static Vector2d spikeThree = new Vector2d(54.9, -43.2);//54.5+1.75, -45


    public static Vector2d specimenPick1 = new Vector2d(41, -66.50001);
    public static Pose2d firstScore = new Pose2d(0.5, -31.01, toRadians(90));//4
    public static Pose2d secondScore = new Pose2d(4.25, -31.2001, Math.toRadians(90));
    public static Pose2d thirdScore = new Pose2d(-4.1, -31.20001, Math.toRadians(90));//2
    public static Pose2d fourScore = new Pose2d(-1, -31.50001, Math.toRadians(90));//1
    public static Vector2d fourScoreVec = new Vector2d(-1, -31.50001);//1
    public static Pose2d fifthScore = new Pose2d(5, -31.001, Math.toRadians(90));//5
    public static Pose2d sixthScore = new Pose2d(2, -31.001, Math.toRadians(90));//6

    //TODO TESTING PROFILE ACCELERATION
    static VelConstraint baseVelConstraint = new MinVelConstraint(Arrays.asList(
            new TranslationalVelConstraint(90),
            new AngularVelConstraint(Math.PI / 2)
    ));
    static AccelConstraint baseAccelConstraint2 = new ProfileAccelConstraint(-45, 90);//100
    static AccelConstraint baseAccelConstraint3 = new ProfileAccelConstraint(-45, 90);//100
    static AccelConstraint baseAccelConstraint4 = new ProfileAccelConstraint(-45, 100);//100

    static VelConstraint baseVelPick = new TranslationalVelConstraint(90);
    static VelConstraint baseVelPick85 = new TranslationalVelConstraint(85);
    static AccelConstraint baseAccelPick = new ProfileAccelConstraint(-45, 90);


    public static void main(String[] args) {
        MeepMeep meepMeep = new MeepMeep(600);


        RoadRunnerBotEntity myBot = new DefaultBotBuilder(meepMeep)
                .setDimensions(14, 16)
                .setConstraints(80, 80, Math.toRadians(180), Math.toRadians(180), 13)
                .build();

        myBot.runAction(myBot.getDrive().actionBuilder(new Pose2d(17.5 - 11.29921, -64, Math.toRadians(90)))

                .splineToConstantHeading(fourScoreVec, Math.toRadians(90), baseVelPick, baseAccelPick)
                .setReversed(true)
                .setTangent(toRadians(-45))
                .splineToLinearHeading(new Pose2d(32, -66.50001, Math.toRadians(90)), Math.toRadians(-45), baseVelPick, baseAccelPick)//null ,acc

                .setTangent(-155)
                //TODO 2
                .splineToLinearHeading(thirdScore, toRadians(135), baseVelPick, baseAccelConstraint2)
                .setReversed(true)
                .setTangent(toRadians(-60))
                .splineToLinearHeading(new Pose2d(32, -66.50001, Math.toRadians(90)), Math.toRadians(-45), baseVelPick85, baseAccelPick)
                .setTangent(-155)
                //TODO 3
                .splineToLinearHeading(preLoad, toRadians(135), null, baseAccelConstraint2)
                .setReversed(true)
                .splineToLinearHeading(spikeOne, toRadians(-10), null, baseAccelConstraint2)
                .strafeToLinearHeading(spikeOneDrop, toRadians((-40)))//34, -43.0001
                .strafeToLinearHeading(spikeTwo, toRadians(48))//42.5, -43
                .strafeToLinearHeading(spikeTwoDrop, toRadians((-40)))
                .strafeToLinearHeading(spikeThree, toRadians(48))
                .strafeToLinearHeading(specimenPick1, toRadians(90), baseVelPick, baseAccelConstraint2)
                .setReversed(false)
                .setTangent(toRadians(135))
                //TODO 4
                .splineToLinearHeading(firstScore, toRadians(135), baseVelPick, baseAccelPick) //2
                .setReversed(true)
                .setTangent(toRadians(-60))
                .splineToLinearHeading(new Pose2d(32, -66.50001, Math.toRadians(90)), Math.toRadians(-45), baseVelPick, baseAccelPick)
                .setTangent(toRadians(135)) //how it should start 145
                //TODO 5
                .splineToLinearHeading(sixthScore, Math.toRadians(135), baseVelPick, baseAccelConstraint2)
                .setReversed(true)
                .setTangent(toRadians(-60))
                .splineToLinearHeading(new Pose2d(32, -66.50001, Math.toRadians(90)), Math.toRadians(-45), baseVelPick, baseAccelPick)
                .setTangent(toRadians(135))
                //TODO 6
                .splineToLinearHeading(fifthScore, Math.toRadians(135), baseVelPick, baseAccelConstraint3)
                .setReversed(true)
                .splineToLinearHeading(new Pose2d(32, -66.50001, Math.toRadians(90)), Math.toRadians(-45), baseVelPick, baseAccelConstraint4)
                .setTangent(toRadians(135))
                //TODO 7
                .splineToLinearHeading(secondScore, Math.toRadians(135), baseVelConstraint, baseAccelConstraint4)



//                .splineToConstantHeading(preloadSpeciScore, Math.toRadians(90))
//                .setReversed(true)
//                .setTangent(Math.toRadians(-45))
//                .splineToLinearHeading(firstSpeciPickPose2D,Math.toRadians(-45))
//                .setTangent(Math.toRadians(135)) /// 110
//                .splineToLinearHeading((firstSpeciScore),Math.toRadians(135))  /// 90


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