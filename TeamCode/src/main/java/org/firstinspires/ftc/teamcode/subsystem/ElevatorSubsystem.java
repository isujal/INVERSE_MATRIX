package org.firstinspires.ftc.teamcode.subsystem;

import androidx.annotation.NonNull;

import com.qualcomm.robotcore.hardware.DcMotor;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.robotcore.external.navigation.CurrentUnit;
import org.firstinspires.ftc.teamcode.hardware.Globals;
import org.firstinspires.ftc.teamcode.hardware.RobotHardware;

public class ElevatorSubsystem {
    public static RobotHardware robot = RobotHardware.getInstance();

    public ElevatorState elevateState = ElevatorState.HOME;

    public static CLutchState cluctchState = CLutchState.INIT;
    public static HangerState lowHanger = HangerState.INIT;

    public enum ElevatorState {
        GOTO_HANG,
        PRE_GOTO_HANG,
        HANG,
        EXTRA_HANG,
        HIGH_BASKET,
        AUTO_HIGH_BASKET,
        HIGH_BASKET_EXT,
        HOME,
        LOW_BASKET,
    }

    public enum CLutchState {
        INIT,
        LIFTER,
        HANG,
    }

    public enum HangerState {
        INIT,
        PRE_HANG,
        HANG,

    }


    public ElevatorSubsystem(RobotHardware robot) {
        this.robot = robot;
    }


    public void updateState(@NonNull ElevatorState state) {
        this.elevateState = state;
        int currentPosition = Globals.home;
        switch (state) {
            case HOME:
                currentPosition = Globals.home;
                break;
            case HIGH_BASKET:
                currentPosition = Globals.highBasket;
                break;
            case AUTO_HIGH_BASKET:
                currentPosition = Globals.autoHighBasket;
                break;
            case HIGH_BASKET_EXT:
                currentPosition = Globals.highBasketEXT;
                break;
            case LOW_BASKET:
                currentPosition = Globals.lowBasket;
                break;
            case GOTO_HANG:
                currentPosition = Globals.goto_hangerpos;
                break;
            case HANG:
                currentPosition = Globals.hang;
                break;
            case EXTRA_HANG:
                currentPosition = Globals.extrahang;
                break;
            case PRE_GOTO_HANG:
                currentPosition = 1800;
                break;

        }

        if (currentPosition == Globals.home || currentPosition == Globals.hang) {//|| currentPosition == Globals.autoHighBasket
            extendToUsingVelo(currentPosition, Globals.lifterVelocity);
        } else {
            extendTo(currentPosition, 1);
        }
//        extendToUsingVelo(currentPosition,Globals.lifterVelocity);
    }

    public void updateState(@NonNull CLutchState state) {
        this.cluctchState = state;
        double currentClutchPos = Globals.CLUTCH_INIT;
        switch (state) {
            case INIT:
                currentClutchPos = Globals.CLUTCH_INIT;
                break;
            case LIFTER:
                currentClutchPos = Globals.CLUTCH_LIFTER;
                break;
            case HANG:
                currentClutchPos = Globals.CLUTCH_HANG;
                break;
        }
        setClutchPos(currentClutchPos);
    }

    public void updateState(@NonNull HangerState state) {
        this.lowHanger = state;
        int currentLowHangerPos = Globals.LOW_HANGER_INIT;
        switch (state) {
            case INIT:
                currentLowHangerPos = Globals.LOW_HANGER_INIT;
                break;
            case PRE_HANG:
                currentLowHangerPos = Globals.PRE_HANG;
                break;
            case HANG:
                currentLowHangerPos = Globals.LOW_HANGER_HANG;
                break;
        }
        extendLowerHanger(currentLowHangerPos, 1);
    }

    public static void extendLowerHanger(int currentLowHangerPos, double power) {
        robot.lowHanger.setTargetPosition(currentLowHangerPos);
        robot.lowHanger.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        robot.lowHanger.setPower(power);

    }

    public void setClutchPos(double pos) {
        robot.clutch.setPosition(pos);
    }

    public static void extendTo(int targetPosition, double power) {
        robot.leftLifter.setTargetPosition(targetPosition);
        robot.leftLifter.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        robot.leftLifter.setPower(power);

        robot.rightLifter.setTargetPosition(targetPosition);
        robot.rightLifter.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        robot.rightLifter.setPower(power);
//
//        robot.rightLifter.setTargetPositionTolerance(10);
//        robot.leftLifter.setTargetPositionTolerance(10);

    }

    public void extendToUsingVelo(int targetPosition, double velocity) {
        robot.leftLifter.setTargetPosition(targetPosition);
        robot.leftLifter.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        robot.leftLifter.setVelocity(velocity);

        robot.rightLifter.setTargetPosition(targetPosition);
        robot.rightLifter.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        robot.rightLifter.setVelocity(velocity);

        robot.rightLifter.setTargetPositionTolerance(10);
        robot.leftLifter.setTargetPositionTolerance(10);
    }

    public void resetInternal() {
        robot.leftLifter.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        robot.rightLifter.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
    }

    //TODO============================= JUST PRINTING STUFF ========================================

    public void getTelemetry(Telemetry telemetry) {
        getCurrentTelemetry(telemetry);
        getPositionTelemetry(telemetry);
    }

    private void getCurrentTelemetry(Telemetry telemetry) {
        telemetry.addLine("Elevator Current");
        telemetry.addData("Left Elevator Current", getElevatorCurrent("l"));
        telemetry.addData("Right Elevator Current", getElevatorCurrent("r"));
    }

    public void getPositionTelemetry(Telemetry telemetry) {
        telemetry.addLine("Elevator Position");
        telemetry.addData("Left Elevator Pos", robot.leftLifter.getCurrentPosition());
        telemetry.addData("Right Elevator Pos", robot.rightLifter.getCurrentPosition());
    }

    private void getElevatorStateTelemetry(Telemetry telemetry) {
        telemetry.addLine("Elevator State");
        telemetry.addData("Current State", elevateState);
    }

    private double getElevatorCurrent(String side) {
        if (side.equals("l")) {
            return robot.leftLifter.getCurrent(CurrentUnit.AMPS);
        } else if (side.equals("r")) {
            return robot.rightLifter.getCurrent(CurrentUnit.AMPS);
        }
        return 0.0;
    }

}
