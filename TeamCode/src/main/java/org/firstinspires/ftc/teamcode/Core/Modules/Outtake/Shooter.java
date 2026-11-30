package org.firstinspires.ftc.teamcode.Core.Modules.Outtake;

import static org.firstinspires.ftc.teamcode.Core.Util.Utils.Constants.OuttakeConstants.BlockerConstants.closedPoseLeft;
import static org.firstinspires.ftc.teamcode.Core.Util.Utils.Constants.OuttakeConstants.BlockerConstants.closedPoseRight;

import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.Core.Modules.Intake.Blocker;
import org.firstinspires.ftc.teamcode.Core.Modules.Module;

public class Shooter implements Module {

    public Flywheel flywheel;
    public Blocker blocker;
    public enum States{
        closed,
        opened,
    }
    public Shooter(HardwareMap hwMap, boolean isAuto){
        flywheel = new Flywheel(hwMap);
        blocker = new Blocker(hwMap, closedPoseLeft, closedPoseRight, isAuto);
    }


    @Override
    public void update() {

    }
}
