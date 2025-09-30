package com.example.meepmeeptesting;

import static java.lang.Math.toRadians;

import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.Vector2d;
import com.noahbres.meepmeep.MeepMeep;
import com.noahbres.meepmeep.roadrunner.DefaultBotBuilder;
import com.noahbres.meepmeep.roadrunner.entity.RoadRunnerBotEntity;

public class Specimen_test {
    public static void main(String[] args) {
        MeepMeep meepMeep = new MeepMeep(600);

        RoadRunnerBotEntity myBot = new DefaultBotBuilder(meepMeep)
                // Set Dimensions
                .setDimensions(11.5, 16)
                // Set bot constraints: maxVel, maxAccel, maxAngVel, maxAngAccel, track width
                .setConstraints(60, 60, Math.toRadians(180), Math.toRadians(180), 15)
                .build();

        myBot.runAction(myBot.getDrive().actionBuilder(new Pose2d(17.5, -64, Math.toRadians(90)))
//

                .splineToLinearHeading(new Pose2d(5, -31, toRadians(90)), toRadians(110)) //34.5, -45.5

//                        .setTangent(toRadians(110))
//                .strafeToLinearHeading(new Vector2d(5, -31), toRadians(90)) //34.5, -45.5
//                .setReversed(true)
//                //sample 1
//                .splineToLinearHeading(new Pose2d(36, -44, toRadians(48)), toRadians(-10)) //34.5, -45.5
//
//                .strafeToLinearHeading(new Vector2d(34, -44.0001), toRadians((-48)))//34, -43.0001
//                .strafeToLinearHeading(new Vector2d(43.5, -43.5), toRadians(48))//42.5, -43
//                .strafeToLinearHeading(new Vector2d(40.00, -46), toRadians((-48)))//new Vector2d(40.00, -44), Math.toRadians((-48))
//                .strafeToLinearHeading(new Vector2d(54, -40), toRadians(48))
//
//                .strafeToLinearHeading(new Vector2d(41, -67), toRadians(90))
//
////                .splineToLinearHeading(new Pose2d(33, -67.0001, Math.toRadians(90)), Math.toRadians(135))
//                .setReversed(false)
//                .setTangent(toRadians(145)) //how it should start
//
//                .splineToLinearHeading(new Pose2d(3, -31.40, toRadians(90)),toRadians(135)) //135 how it should end
//                .splineToLinearHeading(new Pose2d(0.5, -31.40, toRadians(90)),toRadians(145))


//                .strafeToLinearHeading(new Vector2d(30, -67), toRadians(90)) //34.5, -45.5
//
//                .splineToLinearHeading(new Pose2d(43.5, -43.5, toRadians(48)), toRadians(-10)) //34.5, -45.5
//
//                .splineToLinearHeading(new Pose2d(43.5, -43.5, toRadians(-48)), toRadians(-10)) //34.5, -45.5
//                .splineToLinearHeading(new Pose2d(54, -40, toRadians(48)), toRadians(-90)) //34.5, -45.5

//                .strafeToLinearHeading(new Vector2d(36, -44.001), toRadians(-(48)))//34, -43.0001
//                .strafeToLinearHeading(new Vector2d(43.5, -43.5), toRadians(48))//42.5, -43

//                .strafeToLinearHeading(new Vector2d(3, -44.0001), toRadians((-48)))//34, -43.0001

//                .splineToLinearHeading(new Pose2d(36, -44, toRadians(-48)), toRadians(60)) //34.5, -45.5
//                .splineToLinearHeading(new Pose2d(49.5, -43.5, toRadians(48)), toRadians(0)) //34.5, -45.5
//                .splineToConstantHeading(new Vector2d(36, -44),toRadians(-48)) //34.5, -45.5

//                .splineToConstantHeading(new Vector2d(36, -44),toRadians(48)) //34.5, -45.5

//                .splineToConstantHeading(new Vector2d(43.5, -43.5), toRadians(48)) //34.5, -45.5


//                .strafeToLinearHeading(new Vector2d(34, -44.0001), toRadians((-48)))//34, -43.0001
//                .strafeToLinearHeading(new Vector2d(43.5, -43.5), toRadians(48))//42.5, -43

//                .strafeToLinearHeading(new Vector2d(43.5, -43.5), toRadians(48))//42.5, -43


//                .strafeToLinearHeading(new Vector2d(34, -44.0001), toRadians((-48)))//34, -43.0001
//                .strafeToLinearHeading(new Vector2d(43.5, -43.5), toRadians(48))//42.5, -43

                .build());

        meepMeep.setBackground(MeepMeep.Background.FIELD_INTO_THE_DEEP_OFFICIAL)
                .setDarkMode(true)
                .setBackgroundAlpha(0.95f)
                .addEntity(myBot)
                .start();
    }
}