package org.firstinspires.ftc.teamcode.AllTeleop;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.acmerobotics.roadrunner.Action;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.VisionUtils.LimeLightUtils;
import org.firstinspires.ftc.teamcode.hardware.RobotHardware;
import org.opencv.core.Point;

import java.util.ArrayList;
import java.util.List;

//TODO CAN BE USED AS LIMELIGHT VALUES CHECK
@Disabled
@Config
@TeleOp(group = "AAAA" ,name = "Limelight Test Srikant")
//@Disabled
public class KKUpdatedTeleop extends LinearOpMode {

    private RobotHardware robot = RobotHardware.getInstance();
    static List<Action> scheduler = new ArrayList<>();
    FtcDashboard dashboard;

    //Subsystems
    //
    // TODO LimeLight Variables

    LimeLightUtils limeUtil;
    Point red_pos = new Point(0,-1);
    Point blue_pos = new Point(0,-1);
    Point yellow_pos = new Point(0,-1);
    boolean red_orient = false;
    boolean blue_orient = false;
    boolean yellow_orient = false;


    @Override
    public void runOpMode() throws InterruptedException {
        robot.init(hardwareMap, telemetry);
        limeUtil=new LimeLightUtils(hardwareMap);
        dashboard = FtcDashboard.getInstance();
robot.resetEncoder();
        //TODO ROBOT-INIT
        // Limelight
        telemetry.setMsTransmissionInterval(100);
        limeUtil.limelight3A.pipelineSwitch(0);
        waitForStart();
        limeUtil.limelight3A.start();
        telemetry = new MultipleTelemetry(telemetry,dashboard.getTelemetry());

        while (opModeIsActive()) {

            //LIMELIGHT
            limeUtil.clear_samples();
            limeUtil.filter(limeUtil.limelight3A.getLatestResult(),telemetry);
//            update_target_sample();
            limeUtil.print_samples(telemetry);
            telemetry.update();
        }


    }

    public void update_target_sample(){
        try{
            if (!limeUtil.red_samples.isEmpty()) {
                red_pos = limeUtil.red_samples.get(0).field_pos;
                red_orient = limeUtil.red_samples.get(0).orientation;
            }
            if (!limeUtil.blue_samples.isEmpty()) {
                blue_pos = limeUtil.blue_samples.get(0).field_pos;
                blue_orient = limeUtil.blue_samples.get(0).orientation;
            }
            if (!limeUtil.yellow_samples.isEmpty()) {
                yellow_pos = limeUtil.yellow_samples.get(0).field_pos;
                yellow_orient = limeUtil.yellow_samples.get(0).orientation;
            }
        }
        catch (Exception e){
            telemetry.addData("No samples to add ",e);
        }
    }

}

