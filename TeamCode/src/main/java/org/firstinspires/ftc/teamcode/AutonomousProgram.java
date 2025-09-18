package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

@Autonomous(name = "Auto")
public class AutonomousProgram extends LinearOpMode {

    @Override
    public void runOpMode() throws InterruptedException {
        PortConstants.hwMap = hardwareMap;

        Robot m_robot = new Robot(Robot.OpModeType.AUTO);

        waitForStart();
        while (opModeIsActive() && !isStopRequested()) {
            m_robot.run();
        }

        m_robot.reset();
    }
}
