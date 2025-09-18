package org.firstinspires.ftc.teamcode.subsystems.vision.apriltag;

import static edu.wpi.first.units.Units.Meters;

import org.firstinspires.ftc.teamcode.subsystems.vision.VisionConstants;
import org.firstinspires.ftc.teamcode.subsystems.vision.VisionConstants.CameraConstants;
import org.firstinspires.ftc.util.robotStructure.CameraMount;

import edu.wpi.first.units.measure.Distance;

public class AprilTagVisionConstants {
    public static class ApriltagCameraConstants extends CameraConstants {
        public final double cameraStdCoef;
        public final Distance trustDistance;
        public ApriltagCameraConstants(String hardwareName, CameraMount mount, double cameraStdCoef, Distance trustDistance) {
            super(hardwareName, mount);
            this.cameraStdCoef = cameraStdCoef;
            this.trustDistance = trustDistance;
        }
    }

    public static final ApriltagCameraConstants frontApriltagCamera = new ApriltagCameraConstants(
            "Front",
            VisionConstants.front,
            1.0,
            Meters.of(2)
    );
}
