package org.firstinspires.ftc.teamcode.AllTeleop;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotor;

import org.firstinspires.ftc.robotcore.external.navigation.CurrentUnit;

@Deprecated
@Disabled
@TeleOp(name = "MotorTelemetryTeleOp", group = "TeleOp")
public class MotorTelemetryTeleOp extends LinearOpMode {

    private DcMotorEx motor1;
    private DcMotorEx motor2;

    double power =1;
    @Override
    public void runOpMode() {
        // Initialize motors as DcMotorEx for extended functionality
        motor1 = hardwareMap.get(DcMotorEx.class, "m1");
        motor2 = hardwareMap.get(DcMotorEx.class, "m2");

        // Set motor modes
        motor1.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        motor2.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        waitForStart();

        while (opModeIsActive()) {
            // Control motors with gamepad
            if(gamepad1.a){
               power= 1;
            } else if (gamepad1.b) {
                power=-1;
            } else if (gamepad1.x) {
                power=0;
            }
            motor1.setPower(power);
            motor2.setPower(power);

            // Telemetry data
            telemetry.addData("Motor1 Position", motor1.getCurrentPosition());
            telemetry.addData("Motor2 Position", motor2.getCurrentPosition());
            telemetry.addData("Motor1 Velocity", motor1.getVelocity());
            telemetry.addData("Motor2 Velocity", motor2.getVelocity());
            telemetry.addData("Motor1 Current (Amps)", motor1.getCurrent(CurrentUnit.AMPS));
            telemetry.addData("Motor2 Current (Amps)", motor2.getCurrent(CurrentUnit.AMPS));
            telemetry.update();
        }
    }
}
