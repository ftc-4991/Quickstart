package org.firstinspires.ftc.teamcode;

import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.IMU;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.hardware.motors.Motor;

import org.firstinspires.ftc.util.resugar.Record;

public final class PortConstants {
    public static HardwareMap hwMap;
    public static GamepadEx gamepadOne;
    public static GamepadEx gamepadTwo;

    public static final MotorMeta flDriveMotor = new MotorMeta("flDrive", Motor.GoBILDA.RPM_312);
    public static final MotorMeta frDriveMotor = new MotorMeta("frDrive", Motor.GoBILDA.RPM_312);
    public static final MotorMeta blDriveMotor = new MotorMeta("blDrive", Motor.GoBILDA.RPM_312);
    public static final MotorMeta brDriveMotor = new MotorMeta("brDrive", Motor.GoBILDA.RPM_312);

    public static final String webcam1 = "Webcam 1";
    public static final String imu = "imu";
    public static final IMU.Parameters imuParameters = new IMU.Parameters(
            new RevHubOrientationOnRobot(
                    RevHubOrientationOnRobot.LogoFacingDirection.UP,
                    RevHubOrientationOnRobot.UsbFacingDirection.FORWARD
            )
    );

    public static final class MotorMeta extends Record{
        public String motorName;
        public Motor.GoBILDA goBILDA;

        public MotorMeta(String motorName, Motor.GoBILDA goBILDA) {
            this.motorName = motorName;
            this.goBILDA = goBILDA;
        }
    }
}
