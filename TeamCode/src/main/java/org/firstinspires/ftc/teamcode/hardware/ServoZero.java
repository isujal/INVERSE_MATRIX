package org.firstinspires.ftc.teamcode.hardware;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;


@TeleOp
@Config
@Deprecated
@Disabled
public class ServoZero extends LinearOpMode {
    Servo s1,s2;
    public static double spos1=0.5;
    public static double spos2=0.5;
    @Override
    public void runOpMode() throws InterruptedException {
        s1=hardwareMap.get(Servo.class,"s1");
        s2=hardwareMap.get(Servo.class,"s2");
        s1.setPosition(spos1);
        s2.setPosition(spos2);
        waitForStart();
        while (opModeIsActive()){
            if(gamepad1.a){
                spos1+=0.0001;
                s1.setPosition(spos1);
            }
            if(gamepad1.y){
                spos1-=0.0001;
                s1.setPosition(spos1);
            }
            if(gamepad1.x){
                spos2+=0.0001;
                s2.setPosition(spos2);
            }
            if(gamepad1.b){
                spos2-=0.0001;
                s2.setPosition(spos2);
            }

            if(gamepad1.back){
                s1.setPosition(0.5);
                s2.setPosition(0.5);
            }

            ///SLow
            if(gamepad1.dpad_left){
                spos1+=0.001;
                s1.setPosition(spos1);
            }
            if(gamepad1.dpad_right){
                spos1-=0.001;
                s1.setPosition(spos1);
            }
            if(gamepad1.dpad_up){
                spos2+=0.001;
                s2.setPosition(spos2);
            }
            if(gamepad1.dpad_down){
                spos2-=0.001;
                s2.setPosition(spos2);
            }

            telemetry.addData("S! POS",s1.getPosition());
            telemetry.addData("S2 POS",s2.getPosition());
            telemetry.update();


        }


    }
}
