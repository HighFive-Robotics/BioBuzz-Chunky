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
    public double rpmFlywheel = 0, powerFlywheel = 0;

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
                setTargetRpm(targetRPM);
                break;
            case closed:
                setPowerFlywheel(closedTargetRPM);
                blocker.setState(Blocker.States.Closed);
                break;
        }
    }
    public void setState(States state, double time){
        this.state = state;
        switch (state){
            case opened:
                setTargetRpm(targetRPM);

            case closed:
                setPowerFlywheel(closedTargetRPM, time);
                blocker.setState(Blocker.States.Closed);
        }
    }

    public void setTargetRpm(double rpm){
        this.rpmFlywheel = rpm;
        flywheel.setTargetRpm(rpm);
    }

    public void setPowerFlywheel(double power){
        this.powerFlywheel = power;
        flywheel.sm.setPower(power);
    }
    public void setPowerFlywheel(double power, double time){
        this.powerFlywheel = power;
        flywheel.sm.setPower(power, time);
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
