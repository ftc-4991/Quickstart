package org.firstinspires.ftc.teamcode.subsystems.vision.apriltag;

import org.firstinspires.ftc.teamcode.subsystems.vision.apriltag.AprilTagVisionConstants.ApriltagCameraConstants;
import org.firstinspires.ftc.teamcode.subsystems.vision.apriltag.AprilTagCameraIO.ApriltagCameraFrame;
import org.firstinspires.ftc.teamcode.subsystems.vision.apriltag.AprilTagCameraIO.ApriltagCameraIOInputs;
import org.firstinspires.ftc.util.logging.Logger;

public class AprilTagCamera {
    private final ApriltagCameraConstants camMeta;
    private final AprilTagCameraIO io;
    private final ApriltagCameraIOInputs inputs = new ApriltagCameraIOInputs();

    public AprilTagCamera(ApriltagCameraConstants camMeta, AprilTagCameraIO io){
        this.camMeta = camMeta;
        this.io = io;
    }
    public ApriltagCameraResult periodic(){
        io.updateInputs(inputs);
        Logger.log("Inputs/ApriltagVision/" + camMeta.hardwareName, inputs);

        return ApriltagCameraResult.from(camMeta, inputs);
    }
    public static class ApriltagCameraResult {
        public final ApriltagCameraConstants camMeta;
        public final ApriltagCameraFrame[] frames;

        private ApriltagCameraResult(ApriltagCameraConstants camMeta, ApriltagCameraFrame[] frames) {
            this.camMeta = camMeta;
            this.frames = frames;
        }

        public static ApriltagCameraResult from(ApriltagCameraConstants camMeta, ApriltagCameraIOInputs inputs) {
            if (!inputs.isConnected) {
                return new ApriltagCameraResult(camMeta, new ApriltagCameraFrame[0]);
            }
            return new ApriltagCameraResult(
                    camMeta,
                    inputs.frames
            );
        }
    }
}
