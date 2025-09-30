package org.firstinspires.ftc.teamcode.AllTeleop;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.acmerobotics.roadrunner.Action;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Gamepad;

import org.firstinspires.ftc.teamcode.VisionUtils.LimeLightUtils;
import org.firstinspires.ftc.teamcode.VisionUtils.LimeLightUtils_Updated;
import org.firstinspires.ftc.teamcode.hardware.RobotHardware;
import org.opencv.core.Point;

import java.util.ArrayList;
import java.util.List;

//TODO CAN BE USED IN TELEOP
@Config
@TeleOp(group = "AAAA" ,name = "Limelight Test Srikant with Angle")
public class LimeTeleOpSrikant extends LinearOpMode {

    private RobotHardware robot = RobotHardware.getInstance();
    static List<Action> scheduler = new ArrayList<>();
    FtcDashboard dashboard;

    //Subsystems
    //
    // TODO LimeLight Variables

    LimeLightUtils_Updated limeUtil;
    Point red_pos = new Point(0,-1);
    Point blue_pos = new Point(0,-1);
    Point yellow_pos = new Point(0,-1);
    boolean red_orient = false;
    boolean blue_orient = false;
    boolean yellow_orient = false;


    @Override
    public void runOpMode() throws InterruptedException {
        robot.init(hardwareMap, telemetry);
        limeUtil=new LimeLightUtils_Updated(hardwareMap);
        dashboard = FtcDashboard.getInstance();
robot.resetEncoder();
        //TODO ROBOT-INIT
        // Limelight
        telemetry.setMsTransmissionInterval(100);
        limeUtil.limelight3A.pipelineSwitch(0);
        waitForStart();
        limeUtil.limelight3A.start();
        telemetry = new MultipleTelemetry(telemetry,dashboard.getTelemetry());

        Gamepad C = new Gamepad();
        Gamepad P = new Gamepad();

        while (opModeIsActive()) {
            P.copy(C);
            C.copy(gamepad1);

            //LIMELIGHT
            limeUtil.clear_samples();
            limeUtil.filter(limeUtil.limelight3A.getLatestResult(),telemetry);

            if(C.a && !P.a) update_target_sample();

            limeUtil.print_samples(telemetry);
            telemetry.update();
        }


    }

    public void update_target_sample(){
        try{
            if (!limeUtil.red_samples.isEmpty()) {
                limeUtil.update_angle_pipeline_switch(limeUtil.red_samples.get(0));
                limeUtil.set_target(limeUtil.red_samples.get(0).field_pos);
            }
            if (!limeUtil.blue_samples.isEmpty()) {
                limeUtil.update_angle_pipeline_switch(limeUtil.blue_samples.get(0));
                limeUtil.set_target(limeUtil.blue_samples.get(0).field_pos);
            }
            if (!limeUtil.yellow_samples.isEmpty()) {
                limeUtil.update_angle_pipeline_switch(limeUtil.yellow_samples.get(0));
                limeUtil.set_target(limeUtil.yellow_samples.get(0).field_pos);
            }
        }
        catch (Exception e){
            telemetry.addData("No samples to add ",e);
        }
    }

}

