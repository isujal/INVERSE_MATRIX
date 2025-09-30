package org.firstinspires.ftc.teamcode.hardware;

import com.acmerobotics.dashboard.config.Config;

@Config
public class Globals {

    public static double autoToTeleHeading = 0;
    public static double shoulderOffset=0.01;
    //TODO======================================================== INTAKE SHOULDER =================================================


    public static double shoulderInit = 0.1189;

    public static double autoShoulderPick = 0.41;//TODO USED IN LL
    public static double autoElbowPick = 0.133;//0.3956

    public static double shoulderGripMode = 0.3844;//0.3OG TELEOP;  //0.512 //R 0.488
    public static double shoulderGripModePick = 0.33;//0.3OG TELEOP;  //0.512 //R 0.488


    public static double shoulderSamplePrePick =0.36;//0.38CB;// 0.34+0.02;
    public static double shoulderSamplePick =0.4+0.04;// 0.386;//0.38; //CB0.39;//OG0.3744;
    public static double shoulderSamplePickTele =0.41;// 0.386;//0.38; //CB0.39;//OG0.3744;

    public static double shoulderSamplePreDrop = 0.1194;
    public static double shoulderSampleDrop =0.1067; //0.1194OG;//TODO T
    public static double shoudlerSampleSideDrop = 0.3606+0.02;//0.1328; // 0.1739

    public static double shoudlerSampleModInit = 0.1567;//0.1328; // 0.1739
    //TODO LIME

    //TODO AUTO SAMPLE SIDE
    public static double autoShoudlerSampleTransfer = 0.0056;

    //TODO SIDE DROP
    public static double shoulderSideDrop =0.375 ;//0.3606+0.02;//TODO T


    // TODO AUTO
    //SPECIMEN
    public static double autoShoulder1Sample = 0.3606+0.02;//0.3667;
    public static double autoWrist1Sample = 0.374;
    public static double autoElbow1Sample = 0.095;

    public static double autoShoulder3sample = 0.3606+0.02;
    public static double autoElbow3sample = 0.073-0.04;

    //SAMPLE
    //TODO 1ST BUCKET SAMPLE
    public static double autoB1ShoulderPrePick = 0.3817;//0.3667;
    public static double autoB1ShoulderPick =0.4;//0.3956 TODo CB
    public static double autoB1Wrist = 0.466;

    public static double autoB1ElbowPrePick = 0.136;
    public static double autoB1ElbowPick = 0.16;
    public static double autoB1Viper =0.615; //OG 0.6128;
    //TODO 2ND ONE IS NORMAL METHOD
    //TODO 3RD BUCKET SAMPLE
    public static double autoB3ShoulderPrePick = 0.3667;//0.3667;
    public static double autoB3ShoulderPick = 0.41;//0.3667;

    public static double autoB3ElbowPrePick = 0.079;
    public static double autoB3ElbowPick = 0.151;
    public static double autoB3Viper = 0.7006;
    public static double autoB3Wrist = 0.617;






    //TODO======================================================== INTAKE VIPER ====================================================

    public static double viperInit = 0.5856;//0.57OG;

    public static double viperLeft = 0.565;
    public static double viperRight = 0.238; //-90 deg
    public static double viperSideDrop =0.3256 ;//0.238; //-90 deg

    //TODO======================================================== INTAKE ELBOW ====================================================

    public static double elbowInit = 0.959;//0.837 W;
    public static double elbowGripMode = 0.18;

    public static double autoElbowSamplePick = 0.035;//0.294

    public static double elbowSamplePrePick = 0.08;//0.066OG;
    public static double elbowSamplePick = 0.14;//0.12 todo auto 0.12 ;
    public static double elbowSamplePickTele = 0.16;//TODO USED IN LL ALSO
    public static double elbowSampleAfterPick = 0.40;
    public static double elbowSampleDrop =0.921; //0.969OG;//TODO T

    public static double elbowModInit=0;

    //TODO SAMPLE SIDE DROP
    public static double elbowSampleSideDrop =0.535;// 0.601-0.04;

    //ll Value
    public static double LLelbowPrePick=0.14;
    public static double LLelbowPick=0.14;

    public static double LLshoulderPrePick=0.38;
    public static double LLshoulderPick=0.38;

    //TODO NEW AUTO SAMPLE TRANSFER
    public static double autoElbowSampleTransfer = 0.656;//OG0.881;//TODO T



    //TODO======== ================================================ INTAKE WRIST ====================================================

    public static double sampleWristInit = 0.48;//0.52 Before servo change
    public static double WristSamplePick =0.48;//0.54og; //OG0.52; //0.556;
    public static double WristSampleDrop = 0.68;//0.66OG;//TODO T
    public static double WristSampleLeftDiagonal = 0.361;//AUTO ACTUAL
    public static double sampleWristVertical = 0.77;//0.824; //auto pick sample
    public static double sampleWristHorizontal = 0.48;//0.417;

    public static double WristSideDrop = 0.646;//0.66OG;//TODO T




    //0.824
    //TODO======================================================== INTAKE GRIPPER ====================================================

    public static double INTAKE_CLOSE = 0.5;
    public static double INTAKE_OPEN = 0.18;
    public static double INTAKE_OPEN_SAFE = 0.261;

    //TODO======================================================== INTAKE X-EXTENSIONS ========================================
    public static int xExtensionHome = 0;
    public static int xExtensionMid = 500;
    public static int xExtensionLow = 150;
    public static int xExtensionSafeHigh = 600;
    public static int xExtensionHigh = 950;//850    //950 AUTO WORKING
    public static int xExtensionExtreme = 1130;   //50 counts se  0.25inch vary horaha h

    //TODO NEW AUTO SAMPLE TRANSFER
    public static int autoXTensionTransfer=408;



    //TODO*********************************************************    SPECIMEN    **********************************************


    //TODO=========================================================   SPECIMEN ARM  ==============================================

    public static double specimenArmInit = 0.5;


    public static double specimenArmPrePick = 0.5;
    public static double specimenArmPick = 0.03;  //should be same as arm init

    public static double specimenArmPreDrop = 0.43;//og0.4;
    public static double A_Minor_SpecimenArmPreDrop = 0.1;//0.1;
    public static double specimenArmDrop = 0.575;//0.547 TELE;
    public static double specimenArmAfterDrop = 0.68;//

    public static double autoSpecimenArmPreDrop = 0.3;
    public static double autoSpecimenArmInit = 0.123;


    //TODO========================================================  SPECIMEN WRIST ================================================

    public static double specimenWristInit = 0.15;


    public static double specimenWristPrePick = 0.5;
    public static double specimenWristPick = 0.15;

    public static double specimenWristAfterDrop = 0.5;
    public static double specimenWristDrop = 0.858;
    public static double specimenWristAdjust = 0.547;

    //TODO========================================================  SPECIMEN GRIPPER ==============================================

    public static double specimenGripperOpen =0.9;//0.9 TODO OG 0.9
    public static double AspecimenGripperOpen =0.66;//0.9 TODO OG 0.9
    public static double specimenGripperOpenTel =0.85;//0.85;//0.65 suggested// 0.505;  //change it
    public static double specimenGripperClose = 0.27;//0.22;
    public static double specimenGripperSafe = 0.45;

    //TODO========================================================  BUCKET  ==========================================================

    public static double bucketInit = 0.2;//0.18;//TODO T

    public static double bucketTransfer = 0.731;
    public static double bucketDrop = 0.731+0.02; //0.24

    //TODO NEW AUTO SAMPLE TRANSFER
    public static double autoBucketDropSafe = 0.75+0.02;;    //
    public static double autoBucketDropXtraSafe = 0.643+0.02;   //
    public static double autoBucketSampleTransfer = 0.244+0.02;
    public static double autoBucketQuick = 0.82;


    //TODO FLAP
    public static double bucketFlapOpen = 0.286;//0.35;//TODO T
    public static double bucketFlapClose = 0.678;//1
    public static double bucketFlapSafe = 0.4;


    //TODO********************************************************    ELEVATOR    **********************************************

    //CLUTCH
    public static double CLUTCH_INIT = 0.48;//TODO T
    public static double CLUTCH_LIFTER = 0.48;
    public static double CLUTCH_HANG = 0.622;

    public static int home = 0;
    public static int highBasket =1484;// CB1484;//1500; //1400 mai kam current kha rha h
    public static int highBasketEXT =1515;// CB1484;//1500;
    public static int lowBasket = 585;
    public static int lifterVelocity = 3000;
    public static int xVelocity = 3000;

    public static int autoHighBasket =1380;//  1st and 3rd sample drop


    //HANGER
    public static int goto_hangerpos = 1450;//1450;//
    public static int hang = -6600;//-6200;//-5900;//-5900;//-6500;
    public static int extrahang = -7500;//-6200;//-5900;//-5900;//-6500;

    public static double errorOffset = 1;
    public static double horizontal = 0.48;
    public static double vertical = 0.21;//0.25 B
    public static int LOW_HANGER_INIT = 0;
    public static int PRE_HANG = -980;
    public static int LOW_HANGER_HANG = -3150;


    //SIMPLE BUT IMP STUFF

    /*

    grip close -0.22
    specimenArmPreDrop-0.43
     */

    //TODO -------------------------------- LIMELIGHT PICKING SEQUENCE--------------------------------
    public static double wristLime = 0.545;
    public static double elbowLime = 0.253;
    public static double shoulderLime = 0.3756;
    public static double shoulderLimePrePick = 0.35;

    public static boolean colorTransferFlag = false;


    //TODO -------------------------------- AUTO GLOBALS ----------------------------------
    //SAMPLE
    //PICK
    /*
    sh-0.4206
    el-0.169
    wr-0.489
    vip-0.5767
     */
    //TRANSFER
    //DROP

    public static  double exponent = 3.0;
    public static  double minOutput = 0.05;
    public static  double deadzone = 0.05;
    public static  double slowLeft = 0.3;
    public static  double slowRight = 0.7;


    /*
    el-0.535
    vp-0.3256
    sh-0.375
     */


}

