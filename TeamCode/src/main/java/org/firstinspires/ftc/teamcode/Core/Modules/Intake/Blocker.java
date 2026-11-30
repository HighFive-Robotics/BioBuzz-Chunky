package org.firstinspires.ftc.teamcode.Core.Modules.Intake;

import static org.firstinspires.ftc.teamcode.Core.Util.Utils.Constants.DeviceNames.blockerServoName;
import static org.firstinspires.ftc.teamcode.Core.Util.Utils.Constants.IntakeConstants.BlockerPositions.closedPose;
import static org.firstinspires.ftc.teamcode.Core.Util.Utils.Constants.IntakeConstants.BlockerPositions.openPose;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.Core.Modules.HighModule;
import org.firstinspires.ftc.teamcode.Core.Util.Hardware.HighServo;

public class Blocker extends HighModule {

    private final HighServo blockerleft, blockerright;
    private States state = States.None;
    private double target;

    public enum States{
        Open,
        Closed,
        None
    }

    public Blocker(HardwareMap hardwareMap, double initPosition, boolean isAuto) {
        blockerleft = new HighServo(hardwareMap.get(Servo.class, blockerServoName), HighServo.RunMode.Standard, initPosition, isAuto);
        blockerright = new HighServo(hardwareMap.get(Servo.class, blockerServoName), HighServo.RunMode.Standard, initPosition, isAuto);
        target = initPosition;
    }

    public void setState(States state){
        this.state = state;
        switch(state){
            case Open:
                setTarget(openPose);
                break;
            case Closed:
                setTarget(closedPose);
                break;
        }
    }

    public void setState(States state, double time){
        this.state = state;
        switch(state){
            case Open:
                setTarget(openPose, time);
                break;
            case Closed:
                setTarget(closedPose, time);
                break;
        }
    }

    @Override
    public void setTarget(double target) {
        this.target = target;
        blockerleft.setPosition(target);
        blockerright.setPosition(target);
    }

    @Override
    public void setTarget(double target, double time) {
        this.target = target;
        blockerleft.setPosition(target, time);
        blockerright.setPosition(target,time);
    }

    @Override
    public boolean atTarget() {
        return blockerleft.atTarget() && blockerright.atTarget();
    }

    @Override
    public double getTarget() {
        return target;
    }

    public States getState() {
        return state;
    }

    public void start() {
        blockerleft.start();
        blockerright.start();
    }

    public HighServo getServoleft() {
        return blockerleft;
    }

    public HighServo getBlockerright() {
        return blockerright;
    }

    @Override
    public void update() {
        blockerleft.update();
        blockerright.update();
    }
}
