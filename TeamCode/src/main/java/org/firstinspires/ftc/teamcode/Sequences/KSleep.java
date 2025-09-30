package org.firstinspires.ftc.teamcode.Sequences;

import com.acmerobotics.roadrunner.SleepAction;
import com.acmerobotics.roadrunner.ftc.Actions;

public class KSleep {
    public KSleep(double sleep) {Actions.runBlocking(new SleepAction(sleep));}
}
