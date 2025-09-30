package org.firstinspires.ftc.teamcode;

import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.Time;
import com.acmerobotics.roadrunner.Twist2dDual;

public interface Localizer {
    void setPose(Pose2d pose);

    Pose2d getPose();

    Twist2dDual<Time> update();
}
