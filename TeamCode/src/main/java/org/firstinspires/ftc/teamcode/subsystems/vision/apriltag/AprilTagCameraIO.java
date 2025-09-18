package org.firstinspires.ftc.teamcode.subsystems.vision.apriltag;
import edu.wpi.first.math.geometry.Pose3d;
import edu.wpi.first.math.geometry.Transform3d;
import edu.wpi.first.math.geometry.Translation2d;
import edu.wpi.first.units.measure.Angle;
public interface AprilTagCameraIO {

    public class ApriltagCameraIOInputs{
        public boolean isConnected;
        public ApriltagCameraFrame[] frames = new ApriltagCameraFrame[0];
    }

    public default void updateInputs(ApriltagCameraIOInputs inputs) {}

    public static class ApriltagCameraFrame {
        public final double timestamp;
        public final Pose3d estimatedCameraPose;
        public final ApriltagCameraTarget[] targets;

        public ApriltagCameraFrame(double timestamp, Pose3d estimatedCameraPose, ApriltagCameraTarget[] targets) {
            this.timestamp = timestamp;
            this.estimatedCameraPose = estimatedCameraPose;
            this.targets = targets;
        }
    }

    public static class ApriltagCameraTarget {
        public final int tagID;
        public final Transform3d bestCameraToTag;
        public final Transform3d altCameraToTag;
        public final double poseAmbiguity;
        public final Translation2d[] corners;
        public final Angle tx;
        public final Angle ty;

        public ApriltagCameraTarget(int tagID, Transform3d bestCameraToTag, Transform3d altCameraToTag, double poseAmbiguity, Translation2d[] corners, Angle tx, Angle ty) {
            this.tagID = tagID;
            this.bestCameraToTag = bestCameraToTag;
            this.altCameraToTag = altCameraToTag;
            this.poseAmbiguity = poseAmbiguity;
            this.corners = corners;
            this.tx = tx;
            this.ty = ty;
        }
    }
}
