package org.firstinspires.ftc.teamcode.subsystems.vision.apriltag;

import static edu.wpi.first.units.Units.Degrees;

import com.seattlesolvers.solverslib.command.SubsystemBase;

import java.util.Arrays;

import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.units.measure.Angle;

import org.firstinspires.ftc.teamcode.subsystems.vision.apriltag.AprilTagCamera.ApriltagCameraResult;

public class AprilTagVision extends SubsystemBase {
    private final AprilTagCamera[] cameras;

    private static final Angle gyroTolerance = Degrees.of(10);
    private static final double xyStdDevCoef = 0.4;
    private static final double thetaStdDevCoef = Double.POSITIVE_INFINITY;

    private AprilTagResultPose robotPose = new AprilTagResultPose(Pose2d.kZero, Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY);

    public AprilTagVision(AprilTagCamera... cameras){
        this.cameras = cameras;
    }

    @Override
    public void periodic(){
        var results = Arrays.stream(cameras).map(AprilTagCamera::periodic).toArray(ApriltagCameraResult[]::new);
        for (var result : results){
            var loggingKey = "Vision/Apriltags/Results/" + result.camMeta.hardwareName;
            for (var frame: result.frames){

            }
        }
    }

    public static record AprilTagResultPose(
        Pose2d robotPose,
        double xyStdDev,
        double thetaStdDev

    ){}
}
