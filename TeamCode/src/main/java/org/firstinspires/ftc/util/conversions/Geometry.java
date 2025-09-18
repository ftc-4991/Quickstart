package org.firstinspires.ftc.util.conversions;

import static edu.wpi.first.units.Units.Degrees;
import static edu.wpi.first.units.Units.Inches;
import static edu.wpi.first.units.Units.Meters;

import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;
import org.firstinspires.ftc.robotcore.external.navigation.Position;
import org.firstinspires.ftc.robotcore.external.navigation.YawPitchRollAngles;

import edu.wpi.first.math.geometry.Pose3d;
import edu.wpi.first.math.geometry.Rotation3d;
import edu.wpi.first.math.geometry.Transform3d;

public class Geometry {
    public static Pose3d pose3DtoPose3d(Pose3D pose){
        Position position = pose.getPosition();
        YawPitchRollAngles rotation = pose.getOrientation();
        return new Pose3d(
                Meters.of(position.x),
                Meters.of(position.y),
                Meters.of(position.z),
                new Rotation3d(
                        Degrees.of(rotation.getRoll()),
                        Degrees.of(rotation.getPitch()),
                        Degrees.of(rotation.getYaw())
                )
        );
    }

    public static Transform3d pose3DtoTransform3d(Pose3D pose){
        Position position = pose.getPosition();
        YawPitchRollAngles rotation = pose.getOrientation();
        return new Transform3d(
                Meters.of(position.x),
                Meters.of(position.y),
                Meters.of(position.z),
                new Rotation3d(
                        Degrees.of(rotation.getRoll()),
                        Degrees.of(rotation.getPitch()),
                        Degrees.of(rotation.getYaw())
                )
        );
    }

    public static Transform3d pose3dtoTransform3d(Pose3d pose){
        return new Transform3d(
                pose.getX(),
                pose.getY(),
                pose.getZ(),
                pose.getRotation()
        );
    }
}