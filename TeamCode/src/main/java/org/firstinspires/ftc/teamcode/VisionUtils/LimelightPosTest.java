package org.firstinspires.ftc.teamcode.VisionUtils;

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
@TeleOp(group = "AAAA" ,name = "Limelight Pos Test")
public class LimelightPosTest extends LinearOpMode {
    FtcDashboard dashboard;
    LimeLightUtils_Test_Copy limeUtil;

    @Override
    public void runOpMode() throws InterruptedException {
        limeUtil=new LimeLightUtils_Test_Copy(hardwareMap);
        dashboard = FtcDashboard.getInstance();
        telemetry.setMsTransmissionInterval(100);
        limeUtil.limelight3A.pipelineSwitch(0);
        waitForStart();
        limeUtil.limelight3A.start();
        telemetry = new MultipleTelemetry(telemetry,dashboard.getTelemetry());

        while (opModeIsActive()) {
            //LIMELIGHT
            limeUtil.clear_samples();
            limeUtil.filter(limeUtil.limelight3A.getLatestResult(),telemetry);

            limeUtil.print_samples(telemetry);
            telemetry.update();
        }
    }
}

