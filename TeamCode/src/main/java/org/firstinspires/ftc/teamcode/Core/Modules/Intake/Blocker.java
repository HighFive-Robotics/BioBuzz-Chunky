package org.firstinspires.ftc.teamcode.Core.Modules.Intake;

import static org.firstinspires.ftc.teamcode.Core.Util.Utils.Constants.DeviceNames.blockerServoName;
import static org.firstinspires.ftc.teamcode.Core.Util.Utils.Constants.OuttakeConstants.BlockerConstants.closedPoseLeft;
import static org.firstinspires.ftc.teamcode.Core.Util.Utils.Constants.OuttakeConstants.BlockerConstants.closedPoseRight;
import static org.firstinspires.ftc.teamcode.Core.Util.Utils.Constants.OuttakeConstants.BlockerConstants.openPoseLeft;
import static org.firstinspires.ftc.teamcode.Core.Util.Utils.Constants.OuttakeConstants.BlockerConstants.openPoseRight;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.Core.Modules.HighModule;
import org.firstinspires.ftc.teamcode.Core.Modules.Module;
import org.firstinspires.ftc.teamcode.Core.Util.Hardware.HighServo;

public class Blocker implements Module {

    private final HighServo blockerleft, blockerright;
    private States state = States.None;
    private double targetleft, targetright;

    public enum States{
        Open,
        Closed,
        None
    }

    public Blocker(HardwareMap hardwareMap, double initPositionleft, double initPositionright, boolean isAuto) {
        blockerleft = new HighServo(hardwareMap.get(Servo.class, blockerServoName), HighServo.RunMode.MotionProfiler, initPositionleft, isAuto);
        blockerright = new HighServo(hardwareMap.get(Servo.class, blockerServoName), HighServo.RunMode.MotionProfiler, initPositionright, isAuto);
        blockerleft.setMotionProfilerCoefficients(1.5, 4,4);
        blockerright.setMotionProfilerCoefficients(1.5, 4, 4);
        targetleft = initPositionleft;
        targetright = initPositionright;
    }

    public void setState(States state){
        this.state = state;
        switch(state){
            case Open:
                setTarget(openPoseLeft, openPoseRight);
                break;
            case Closed:
                setTarget(closedPoseLeft, closedPoseRight);
                break;
        }
    }

    public void setState(States state, double time){
        this.state = state;
        switch(state){
            case Open:
                setTarget(openPoseLeft, openPoseRight, time);
                break;
            case Closed:
                setTarget(closedPoseLeft, openPoseRight, time);
                break;
        }
    }


    public void setTarget(double targetLeft, double targetRight) {
        this.targetleft = targetLeft;
        this.targetright = targetRight;
        blockerleft.setPosition(targetLeft);
        blockerright.setPosition(targetRight);
    }

    public void setTarget(double targetLeft, double targetrRight, double time) {
        this.targetleft = targetleft;
        this.targetright = targetright;
        blockerleft.setPosition(targetLeft, time);
        blockerright.setPosition(targetrRight,time);
    }

    public boolean atTarget() {
        return blockerleft.atTarget() && blockerright.atTarget();
    }

    public double getTargetLeft() {
        return targetleft;
    }
    public double getTargetright(){
        return targetright;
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
