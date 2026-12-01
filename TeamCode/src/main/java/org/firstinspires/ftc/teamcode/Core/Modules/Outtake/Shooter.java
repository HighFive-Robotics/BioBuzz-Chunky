package org.firstinspires.ftc.teamcode.Core.Modules.Outtake;

import static org.firstinspires.ftc.teamcode.Core.Util.Utils.Constants.OuttakeConstants.BlockerConstants.closedPoseLeft;
import static org.firstinspires.ftc.teamcode.Core.Util.Utils.Constants.OuttakeConstants.BlockerConstants.closedPoseRight;
import static org.firstinspires.ftc.teamcode.Core.Util.Utils.Constants.OuttakeConstants.FlywheelConstants.closedTargetRPM;
import static org.firstinspires.ftc.teamcode.Core.Util.Utils.Constants.OuttakeConstants.FlywheelConstants.targetRPM;

import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.Core.Modules.Module;


public class Shooter implements Module {
    public Flywheel flywheel;
    public Blocker blocker;
    public double rpmFlywheel = 0;

    public Shooter(HardwareMap hwMap, boolean isAuto){
        flywheel = new Flywheel(hwMap);
        blocker = new Blocker(hwMap, closedPoseLeft, closedPoseRight, isAuto);

    }

    public void setTargetRpm(double rpm){
        this.rpmFlywheel = rpm;
        flywheel.setTargetRpm(rpm);
    }

    public double getPowerFlywheel(){
        return flywheel.getPower();
    }
    public void start(){
        blocker.start();
    }


    @Override
    public void update() {
        flywheel.update();
        blocker.update();
    }
}
