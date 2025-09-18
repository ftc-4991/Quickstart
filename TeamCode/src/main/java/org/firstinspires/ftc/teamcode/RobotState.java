package org.firstinspires.ftc.teamcode;

import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.estimator.MecanumDrivePoseEstimator;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.kinematics.MecanumDriveWheelPositions;
import edu.wpi.first.math.kinematics.MecanumDriveWheelSpeeds;

public class RobotState {
    private static RobotState instance;
    public static RobotState getInstance() { return instance; }

    private MecanumDrivePoseEstimator poseEstimator;

    public RobotState(MecanumDrivePoseEstimator poseEstimator){
        instance = this;
        this.poseEstimator = poseEstimator;
    }

    public void addVisionMeasurement(Pose2d pose2d){
        poseEstimator.addVisionMeasurement(pose2d, System.currentTimeMillis() / 1000.0);
    }

    public void addOdometryMeasurement(Rotation2d rotation, MecanumDriveWheelPositions positions){
        poseEstimator.update(
                rotation,
                positions
        );
    }
    public Pose2d getEstimatedFieldPose() {
        return poseEstimator.getEstimatedPosition();
    }

}
