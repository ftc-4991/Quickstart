package org.firstinspires.ftc.util.apriltag;

import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

import edu.wpi.first.math.geometry.Translation2d;

public class AprilTagFieldLayout {
    /** Origin position for the AprilTag coordinate system, relative to center of the field with audience side being positive x, the blue side being positive y, and up being positive z. */
    public Translation2d originPosition;

    /** Provides field dimensions **/
    public Translation2d fieldDimensions;

    private final Map<Integer, AprilTag> m_apriltags = new HashMap<>();
}
