package org.firstinspires.ftc.teamcode.Core.Modules.Outtake;

import static org.firstinspires.ftc.teamcode.Core.Util.Utils.Constants.DeviceNames.leftBlockerServoName;
import static org.firstinspires.ftc.teamcode.Core.Util.Utils.Constants.DeviceNames.rightBlockerServoName;
import static org.firstinspires.ftc.teamcode.Core.Util.Utils.Constants.OuttakeConstants.BlockerConstants.closedPoseLeft;
import static org.firstinspires.ftc.teamcode.Core.Util.Utils.Constants.OuttakeConstants.BlockerConstants.closedPoseRight;
import static org.firstinspires.ftc.teamcode.Core.Util.Utils.Constants.OuttakeConstants.BlockerConstants.openPoseLeft;
import static org.firstinspires.ftc.teamcode.Core.Util.Utils.Constants.OuttakeConstants.BlockerConstants.openPoseRight;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.Core.Modules.Module;
import org.firstinspires.ftc.teamcode.Core.Util.Hardware.HighServo;

public class Blocker implements Module {

    private final HighServo blockerLeft, blockerRight;
    private States state;
    private double targetLeft, targetRight;

    public enum States {
        Open,
        Closed,
        CloseRight,
        CloseLeft,
        OpenRight,
        OpenLeft,
    }

    public Blocker(HardwareMap hardwareMap, double initPositionleft, double initPositionright, boolean isAuto) {
        blockerLeft = new HighServo(hardwareMap.get(Servo.class, leftBlockerServoName), HighServo.RunMode.MotionProfiler, initPositionleft, isAuto);
        blockerRight = new HighServo(hardwareMap.get(Servo.class, rightBlockerServoName), HighServo.RunMode.MotionProfiler, initPositionright, isAuto);
        blockerLeft.setMotionProfilerCoefficients(1.5, 4, 4);
        blockerRight.setMotionProfilerCoefficients(1.5, 4, 4);
        targetLeft = initPositionleft;
        targetRight = initPositionright;
    }

    public void setState(States state) {
        this.state = state;
        switch (state) {
            case Open:
                setTarget(openPoseLeft, openPoseRight);
                break;
            case Closed:
                setTarget(closedPoseLeft, closedPoseRight);
                break;
            case CloseLeft:
                setTarget(closedPoseLeft, targetRight);
                break;
            case CloseRight:
                setTarget(targetLeft, closedPoseRight);
                break;
            case OpenRight:
                setTarget(targetLeft, openPoseRight);
                break;
            case OpenLeft:
                setTarget(openPoseLeft, targetRight);
                break;
        }
    }

    public void setState(States state, double time) {
        this.state = state;
        switch (state) {
            case Open:
                setTarget(openPoseLeft, openPoseRight, time);
                break;
            case Closed:
                setTarget(closedPoseLeft, closedPoseRight, time);
                break;
            case CloseLeft:
                setTarget(closedPoseLeft, targetRight, time);
                break;
            case CloseRight:
                setTarget(targetLeft, closedPoseRight, time);
                break;
            case OpenRight:
                setTarget(targetLeft, openPoseRight, time);
                break;
            case OpenLeft:
                setTarget(openPoseLeft, targetRight, time);
                break;
        }
    }


    public void setTarget(double targetLeft, double targetRight) {
        this.targetLeft = targetLeft;
        this.targetRight = targetRight;
        blockerLeft.setPosition(targetLeft);
        blockerRight.setPosition(targetRight);
    }

    public void setTarget(double targetLeft, double targetRight, double time) {
        this.targetLeft = targetLeft;
        this.targetRight = targetRight;
        blockerLeft.setPosition(targetLeft, time);
        blockerRight.setPosition(targetRight);
    }

    public boolean atTarget() {
        return blockerLeft.atTarget();
    }

    public double getTargetLeft() {
        return targetLeft;
    }

    public double getTargetRight() {
        return targetRight;
    }

    public States getState() {
        return state;
    }

    public void start() {
        blockerLeft.start();
        blockerRight.start();
    }

    public HighServo getServoLeft() {
        return blockerLeft;
    }

    public HighServo getBlockerRight() {
        return blockerRight;
    }

    @Override
    public void update() {
        blockerLeft.update();
        blockerRight.update();
    }
}