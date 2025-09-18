package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;

@TeleOp(name="TeleOp")
public class TeleOpProgram extends LinearOpMode {

    @Override
    public void runOpMode() throws InterruptedException {
        PortConstants.hwMap = hardwareMap;
        PortConstants.gamepadOne = new GamepadEx(gamepad1);
        PortConstants.gamepadTwo = new GamepadEx(gamepad2);

        Robot m_robot = new Robot(Robot.OpModeType.TELEOP);

        waitForStart();
        while (opModeIsActive() && !isStopRequested()) {
            m_robot.run();
        }

        m_robot.reset();
    }
}