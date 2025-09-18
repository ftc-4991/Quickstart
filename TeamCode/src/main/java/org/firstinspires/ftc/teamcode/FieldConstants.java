package org.firstinspires.ftc.teamcode;

import static edu.wpi.first.units.Units.Degree;
import static edu.wpi.first.units.Units.Degrees;
import static edu.wpi.first.units.Units.Meters;

import org.firstinspires.ftc.util.apriltag.AprilTag;
import org.firstinspires.ftc.util.apriltag.AprilTagFieldLayout;

import java.util.List;

import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.geometry.Pose3d;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.geometry.Rotation3d;
import edu.wpi.first.math.geometry.Translation2d;
import edu.wpi.first.math.geometry.Translation3d;

public final class FieldConstants {
    public static final AprilTag[] aprilTagFieldLayout = {
            new AprilTag(
                    20,
                    new Pose3d(
                            new Translation3d(
                                    Meters.of(-1.481376),
                                    Meters.of(-1.388042),
                                    Meters.of(0.616994)
                            ),
                            new Rotation3d(
                                    Degrees.zero(),
                                    Degrees.zero(),
                                    Degrees.of(-54.046000)
                            )
                    )
            ),
            new AprilTag(
                    23,
                    new Pose3d(
                        new Translation3d(
                                Meters.of(1.481376),
                                Meters.of(-1.388042),
                                Meters.of(0.616994)
                        ),
                        new Rotation3d(
                                Degrees.zero(),
                                Degrees.zero(),
                                Degrees.of(-144.046000)
                        )
                    )
            )
    };
}
