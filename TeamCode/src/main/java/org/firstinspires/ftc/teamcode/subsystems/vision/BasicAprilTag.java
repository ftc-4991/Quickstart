package org.firstinspires.ftc.teamcode.subsystems.vision;

import static org.firstinspires.ftc.teamcode.FieldConstants.aprilTagFieldLayout;
import static org.firstinspires.ftc.teamcode.PortConstants.hwMap;
import static org.firstinspires.ftc.teamcode.PortConstants.webcam1;
import static org.firstinspires.ftc.util.conversions.Geometry.pose3DtoTransform3d;
import com.seattlesolvers.solverslib.command.SubsystemBase;

import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;
import org.firstinspires.ftc.teamcode.RobotState;
import org.firstinspires.ftc.util.apriltag.AprilTag;
import org.firstinspires.ftc.util.rust.iter.Iterator;
import org.firstinspires.ftc.vision.VisionPortal;
import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagProcessor;

import java.util.List;
import edu.wpi.first.math.geometry.Pose3d;

public class BasicAprilTag extends SubsystemBase {
    AprilTagProcessor aprilTagProcessor;
    VisionPortal visionPortal;

    public BasicAprilTag(){
        aprilTagProcessor = AprilTagProcessor.easyCreateWithDefaults();
        visionPortal = VisionPortal.easyCreateWithDefaults(hwMap.get(WebcamName.class, webcam1), aprilTagProcessor);
    }

    @Override
    public void periodic(){
        List<AprilTagDetection> aprilTagDetections = aprilTagProcessor.getDetections();

        Iterator.of(aprilTagDetections)
                .filter((detection) -> detection.metadata != null)
                .filter((detection) -> getTagFieldPose(detection.id) != null)
                .map((detection) -> findPoseFromTag(detection))
                .for_each((pose) -> RobotState.getInstance().addVisionMeasurement(pose.toPose2d()));
    }

    private Pose3d findPoseFromTag(AprilTagDetection detection){
        var cameraPoseTagSpace = pose3DtoTransform3d(detection.robotPose);
        var cameraPoseFieldSpace = getTagFieldPose(detection.id).transformBy(cameraPoseTagSpace);
        var cameraPoseRobotSpace = VisionConstants.front.getRobotRelative();
        return cameraPoseFieldSpace.transformBy(cameraPoseRobotSpace.inverse());
    }

    private Pose3d getTagFieldPose(int id){
        for (AprilTag tag : aprilTagFieldLayout){
            if(tag.ID == id){
                return tag.pose;
            }
        }
        return null;
    }
}
