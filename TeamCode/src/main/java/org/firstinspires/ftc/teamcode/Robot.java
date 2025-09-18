package org.firstinspires.ftc.teamcode;

import static org.firstinspires.ftc.teamcode.PortConstants.gamepadOne;

import com.seattlesolvers.solverslib.command.CommandScheduler;
import com.seattlesolvers.solverslib.command.SequentialCommandGroup;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys.Button;

import org.firstinspires.ftc.teamcode.subsystems.drive.DriveCommand;
import org.firstinspires.ftc.teamcode.subsystems.drive.Drive;

public class Robot extends com.seattlesolvers.solverslib.command.Robot {

    private final Drive drive;
    public enum OpModeType {
        TELEOP, AUTO
    }

    public Robot(OpModeType type) {
        drive = new Drive();
        register(drive);
        if (type == OpModeType.TELEOP) {
            initTele();
        } else {
            initAuto();
        }
    }

    public void initTele() {
        CommandScheduler.getInstance().setDefaultCommand(
                drive,
                new DriveCommand(
                        drive,
                        () -> gamepadOne.getLeftY(),
                        () -> gamepadOne.getLeftX(),
                        () -> gamepadOne.getRightX(),
                        () -> gamepadOne.getButton(Button.Y)));
    }

    public void initAuto() {
        CommandScheduler.getInstance().schedule(new SequentialCommandGroup(

        ));
    }
}
