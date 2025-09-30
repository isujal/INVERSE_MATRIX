package org.firstinspires.ftc.teamcode.hardware;

import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.hardware.rev.RevColorSensorV3;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.DigitalChannel;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.ServoImplEx;

import org.firstinspires.ftc.robotcore.external.Telemetry;

public class RobotHardware {

    //TODO ----------------------------INTAKE ACTUATORS--------------------------------

    public ServoImplEx intakeRoller=null;
    public ServoImplEx wrist=null;
    public ServoImplEx elbow=null;
    public ServoImplEx intakeShoulder=null;
    public ServoImplEx viper=null;

    public DcMotorEx xExtension=null;

    //TODO -----------------------------OUTAKE ACTUATORS--------------------------------

    public ServoImplEx specimenLeftArm =null;
    public ServoImplEx specimenRightArm =null;
    public ServoImplEx specimenWrist =null;
    public ServoImplEx specimenGripper =null;

    public ServoImplEx bucket=null;
    public ServoImplEx bucketFlap=null;



    //TODO -----------------------------LIFTER ACTUATORS--------------------------------

    public DcMotorEx leftLifter=null;
    public DcMotorEx rightLifter=null;
    //    public Motor.Encoder lifterEncoder=null;
    public ServoImplEx clutch=null;

    public DcMotorEx lowHanger=null;

    //TODO -----------------------------SENSORS--------------------------------

    public RevColorSensorV3 colorSensor=null;
    public RevColorSensorV3 specimenColor=null;
    public DigitalChannel bucketBeam=null;
    public  Limelight3A limelight = null;
    public DigitalChannel led = null;



    // Static instance to be used across all instances
    private static RobotHardware instance;
    public boolean enabled;
    private HardwareMap hardwareMap;  // Linking to hardware map with robot hardware.


    public static RobotHardware getInstance() {
        if (instance == null) {
            instance = new RobotHardware();
        }
        instance.enabled = true;
        return instance;
    }

    public void init(HardwareMap hardwareMap, Telemetry telemetry) {
        this.hardwareMap = hardwareMap;


        //TODO============================= MAPPING INTAKE ACTUATORS ===============================
        intakeRoller=hardwareMap.get(ServoImplEx.class,"roller");
        wrist=hardwareMap.get(ServoImplEx.class,"wrist");
        elbow=hardwareMap.get(ServoImplEx.class,"elbow");
        intakeShoulder=hardwareMap.get(ServoImplEx.class,"LShoulder");
        viper=hardwareMap.get(ServoImplEx.class,"viper");

        //TODO============================= MAPPING OUTTAKE ACTUATORS ===============================
        specimenLeftArm=hardwareMap.get(ServoImplEx.class ,"leftArm");
        specimenRightArm=hardwareMap.get(ServoImplEx.class,"rightArm");
        specimenWrist=hardwareMap.get(ServoImplEx.class,"spWrist");
        specimenGripper=hardwareMap.get(ServoImplEx.class,"grip");

        bucket=hardwareMap.get(ServoImplEx.class,"buck");
        bucketFlap=hardwareMap.get(ServoImplEx.class,"buckFlap");

        //TODO============================= MAPPING LIFTER ACTUATORS ===============================
        leftLifter=hardwareMap.get(DcMotorEx.class,"LLifter");
        rightLifter=hardwareMap.get(DcMotorEx.class,"RLifter");

        lowHanger=hardwareMap.get(DcMotorEx.class,"lowHang");

//        lifterEncoder=new Motor(hardwareMap,"LLifter").encoder;
        clutch=hardwareMap.get(ServoImplEx.class,"clutch");

        //TODO============================= MAPPING SENSORS ===============================
        colorSensor=hardwareMap.get(RevColorSensorV3.class,"color");
        specimenColor=hardwareMap.get(RevColorSensorV3.class,"spColor");
        bucketBeam=hardwareMap.get(DigitalChannel.class,"bucketBeam");
        led = hardwareMap.get(DigitalChannel.class,"led");


        specimenColor.setGain(50);
        bucketBeam.setMode(DigitalChannel.Mode.INPUT);
        led.setMode(DigitalChannel.Mode.OUTPUT);

        //TODO============================= OTHER INITIALIZATION ===============================
        xExtension=hardwareMap.get(DcMotorEx.class,"xExtension");

        leftLifter.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightLifter.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        leftLifter.setTargetPositionTolerance(10);
        rightLifter.setTargetPositionTolerance(10);

        xExtension.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        lowHanger.setDirection(DcMotorSimple.Direction.REVERSE);

        //TODO============================= LIMELIGHT ===============================
        limelight = hardwareMap.get(Limelight3A.class, "limelight");

        // Add any other initialization code here if needed.
    }

    public void resetEncoder() {
        //LIFTER
        leftLifter.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        rightLifter.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        //X-EXTENSION
        xExtension.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        //LOW HANGER
        lowHanger.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
    }



}
