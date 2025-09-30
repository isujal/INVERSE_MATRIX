package org.firstinspires.ftc.teamcode.VisionUtils;

import com.acmerobotics.dashboard.config.Config;

//TODO INDIA REGIONALS
@Config
public class VisionConst {
    ///////////////Perspective Solver//////////////
    public static int CAMERA_HEIGHT = 480;
    public static int CAMERA_WIDTH = 640;

    public static double camera_angle = -1.5;
    public static double x_offset = -1.3    ;//-1.5;
    public static double y_offset = -2.2;//-2.7;//-2.7;
    public static double camera_offset = 3.84 + 1.527;
    public static double cx1 = 0;
    public static double cx2 = CAMERA_HEIGHT-350;
    public static double cx3 = CAMERA_HEIGHT - 200;
    public static double fx1 = 0;
    public static double fx2 = 2.615;//2.62;
    public static double fx3 = fx2+5.505;

    public static double w1 = 4.566+4.566;//9.00;
    public static double w2 = 5.731+5.576;//11.275;
    //1.2217630853994490358126721763085
//
    //Non-Tuned Value for matrix
    public static double cy1 = 0;
    public static double cy2 = 100;
    public static double cy3 = 200;
    public static double fy1 = 0;
    public static double fy2 = 1.452;
    public static double fy3 = fy2 + 1.369;
    public static LimeLightUtils.CameraOrientation orientation = LimeLightUtils.CameraOrientation.UPRIGHT;


    ///////////////Kinematic Solver///////////////
    public static double arm_l1=5.1;
    public static double arm_l2=0;
    public static double x_offset_k=1.7;//1.8;//2.2;//TODO K
    public static double y_offset_k=-0.8;//-1.1;//-0.7;  //TODO K

    ///////////////Sample Filtering//////////////
    public static double x_range_max = 18;//OG 20 //TODO MAKE IT
    public static double x_range_min = 7;
    public static double y_range_neg = -4.18;
    public static double y_range_pos = 5.135;
    public static double offset_hor = 0.5;
    public static double offset_ver = 1.5;
    public static double wh_threshold = 1.3;

    //////////////Range Limits///////////////////
    public static double bot_ext_limit = 15;
    public static double bot_neg_yaw_limit = -50;
    public static double bot_pos_yaw_limit = 60;
    public static boolean sampleInRange = false;
    public static boolean sampleInRange2 = false;

    public static double verticalRange=0.95; //0.8 OG
    public static double HorizontalRange=1.55;// 1.4

    public static double fixHorizonatlOffset=0.5;
}
