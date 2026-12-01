package org.firstinspires.ftc.teamcode.Core.Modules.Outtake;

import static org.firstinspires.ftc.teamcode.Core.Util.Utils.Constants.OuttakeConstants.BlockerConstants.closedPoseLeft;
import static org.firstinspires.ftc.teamcode.Core.Util.Utils.Constants.OuttakeConstants.BlockerConstants.closedPoseRight;
import static org.firstinspires.ftc.teamcode.Core.Util.Utils.Constants.OuttakeConstants.FlywheelConstants.targetRPM;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.Core.Modules.Module;

public class Shooter implements Module {
    ElapsedTime time = new ElapsedTime();
    public Flywheel flywheel;
    public Blocker blocker;
    public double powerFlywheel = 0;
    private States state;
    public enum States{
        closed,
        opened,

    }
    public Shooter(HardwareMap hwMap, boolean isAuto){
        flywheel = new Flywheel(hwMap);
        blocker = new Blocker(hwMap, closedPoseLeft, closedPoseRight, isAuto);
    }
    public void setState(States state){
        this.state=state;
        switch (state){
            case opened:
                setPowerFlywheel(targetRPM);

        }
    }

    public void setPowerFlywheel(double power){
        this.powerFlywheel = power;
        flywheel.setTargetRpm(power);
    }

    public void setPowerFlywheel(double power, double time){
        this.powerFlywheel = power;
        flywheel.setTargetRpm(power);
    }
    public double getPowerFlywheel(){
        return powerFlywheel;
    }



    @Override
    public void update() {
        flywheel.update();
        blocker.update();
    }
}
