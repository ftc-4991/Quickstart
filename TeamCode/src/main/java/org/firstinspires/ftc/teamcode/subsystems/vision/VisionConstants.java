package org.firstinspires.ftc.teamcode.subsystems.vision;

import static edu.wpi.first.units.Units.Degrees;

import org.firstinspires.ftc.util.robotStructure.CameraMount;

import edu.wpi.first.math.geometry.Rotation3d;
import edu.wpi.first.math.geometry.Transform3d;
import edu.wpi.first.math.geometry.Translation3d;

public class VisionConstants {
    public static class CameraConstants {
        public final String hardwareName;
        public final CameraMount mount;

        public CameraConstants(String hardwareName, CameraMount mount) {
            this.hardwareName = hardwareName;
            this.mount = mount;
        }
    }

    public static final CameraMount front = new CameraMount(new Transform3d(
            new Translation3d(
                    0,0,0
            ),
            new Rotation3d(Degrees.zero(), Degrees.zero(), Degrees.zero())
    ));
}
