package org.firstinspires.ftc.teamcode.subsystems.drive;
import static org.firstinspires.ftc.teamcode.PortConstants.hwMap;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.IMU;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.drivebase.MecanumDrive;
import com.seattlesolvers.solverslib.hardware.GyroEx;
import com.seattlesolvers.solverslib.hardware.RevIMU;
import com.seattlesolvers.solverslib.hardware.motors.Motor;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;

import org.firstinspires.ftc.teamcode.PortConstants;

public class Drive extends SubsystemBase {
    MotorEx fl;
    MotorEx fr;
    MotorEx bl;
    MotorEx br;

    IMU gyro;

    MecanumDrive drivebase;

    public Drive() {
        fl = new MotorEx(hwMap, PortConstants.flDriveMotor.motorName, PortConstants.flDriveMotor.goBILDA);
        fr = new MotorEx(hwMap, PortConstants.frDriveMotor.motorName, PortConstants.frDriveMotor.goBILDA);
        bl = new MotorEx(hwMap, PortConstants.blDriveMotor.motorName, PortConstants.blDriveMotor.goBILDA);
        br = new MotorEx(hwMap, PortConstants.brDriveMotor.motorName, PortConstants.brDriveMotor.goBILDA);
        drivebase = new MecanumDrive(fl, fr, bl, br);

        gyro = hwMap.get(IMU.class, PortConstants.imu);
        gyro.initialize(PortConstants.imuParameters);
    }

    void drive(double forward, double strafe, double rotation, boolean fieldCentric){
        if (fieldCentric) {
            drivebase.driveFieldCentric(strafe, forward, rotation, gyro.getRobotYawPitchRollAngles().getYaw());
        } else {
            drivebase.driveRobotCentric(strafe, forward, rotation);
        }
    }

    void drive(double forward, double strafe, double rotation){
        drivebase.driveFieldCentric(strafe, forward, rotation, gyro.getRobotYawPitchRollAngles().getYaw());
    }

    void resetIMU() {
        gyro.resetYaw();
    }

    @Override
    public void periodic() {
        // This method will be called once per scheduler run
    }
}