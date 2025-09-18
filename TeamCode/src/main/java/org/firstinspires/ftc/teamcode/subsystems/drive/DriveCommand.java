package org.firstinspires.ftc.teamcode.subsystems.drive;

import com.seattlesolvers.solverslib.command.CommandBase;

import java.util.function.BooleanSupplier;
import java.util.function.DoubleSupplier;

public class DriveCommand extends CommandBase {

    // The subsystem the command runs on
    private final Drive m_drive;
    private final DoubleSupplier leftY;
    private final DoubleSupplier leftX;
    private final DoubleSupplier rightX;

    private final BooleanSupplier resetYaw;

    public DriveCommand(Drive mDrive, DoubleSupplier leftY, DoubleSupplier leftX, DoubleSupplier rightX, BooleanSupplier resetYaw) {
        m_drive = mDrive;
        this.leftY = leftY;
        this.leftX = leftX;
        this.rightX = rightX;
        this.resetYaw = resetYaw;
        addRequirements(m_drive);
    }

    @Override
    public void initialize() {
        m_drive.drive(0,0, 0);
    }

    @Override
    public void execute(){
        m_drive.drive(leftY.getAsDouble(), leftX.getAsDouble(), rightX.getAsDouble());
        if(resetYaw.getAsBoolean()){
            m_drive.resetIMU();
        }
    }

    @Override
    public boolean isFinished() {
        return false;
    }

}