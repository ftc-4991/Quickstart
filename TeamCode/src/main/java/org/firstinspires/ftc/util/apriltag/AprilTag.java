package org.firstinspires.ftc.util.apriltag;

import java.util.Objects;

import edu.wpi.first.math.geometry.Pose3d;

public class AprilTag {
    public int ID;

    public Pose3d pose;

    public AprilTag(int ID, Pose3d pose){
        this.ID = ID;
        this.pose = pose;
    }

    @Override
    public boolean equals(Object obj) {
        return obj instanceof AprilTag tag && ID == tag.ID && pose.equals(tag.pose);
    }

    @Override
    public int hashCode() {
        return Objects.hash(ID, pose);
    }
}
