package org.firstinspires.ftc.teamcode.subsystems.vision.apriltag;
import static org.firstinspires.ftc.teamcode.PortConstants.hwMap;
import static org.firstinspires.ftc.util.conversions.Geometry.pose3DtoPose3d;
import static org.firstinspires.ftc.util.conversions.Geometry.pose3DtoTransform3d;

import static edu.wpi.first.units.Units.Degrees;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.LLResultTypes;
import com.qualcomm.hardware.limelightvision.Limelight3A;

import org.firstinspires.ftc.teamcode.subsystems.vision.apriltag.AprilTagVisionConstants.ApriltagCameraConstants;
import org.firstinspires.ftc.util.rust.iter.Iterator;

import edu.wpi.first.math.geometry.Pose3d;
import edu.wpi.first.math.geometry.Transform3d;
import edu.wpi.first.math.geometry.Translation2d;

public class AprilTagCameraIOLimelight implements AprilTagCameraIO {
    private final String cameraName;
    private final Limelight3A limelight;

    public AprilTagCameraIOLimelight(ApriltagCameraConstants cameraData){
        this.cameraName = cameraData.hardwareName;
        this.limelight = hwMap.get(Limelight3A.class, cameraName);
    }

    @Override
    public void updateInputs(ApriltagCameraIOInputs inputs){
        inputs.isConnected = limelight.isConnected();

        if(!inputs.isConnected) return;
        LLResult result = limelight.getLatestResult();

        inputs.frames = new ApriltagCameraFrame[]{frameFromResult(result)};
    }

    private ApriltagCameraFrame frameFromResult(LLResult result){
        double timestamp = result.getTimestamp() / 1000;
        Pose3d estimatedPose = pose3DtoPose3d(result.getBotpose());
        return new ApriltagCameraFrame(
                timestamp,
                estimatedPose,
                Iterator.of(result.getFiducialResults()).map(this::targetFromLimelightTarget).collect_array(ApriltagCameraTarget[]::new)
        );
    }
    private ApriltagCameraTarget targetFromLimelightTarget(LLResultTypes.FiducialResult target){
        Transform3d converted = pose3DtoTransform3d(target.getCameraPoseTargetSpace());
        return new ApriltagCameraTarget(
                target.getFiducialId(),
                converted,
                converted,
                target.getSkew(),
                Iterator.of(target.getTargetCorners()).map((corner) -> new Translation2d(corner.get(0), corner.get(1))).collect_array(Translation2d[]::new),
                Degrees.of(target.getTargetXDegrees()),
                Degrees.of(target.getTargetYDegrees())
        );
    }
}
