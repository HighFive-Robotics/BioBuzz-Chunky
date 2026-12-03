package org.firstinspires.ftc.teamcode.Core.Modules.Intake;


import static org.firstinspires.ftc.teamcode.Core.Util.Utils.Constants.IntakeConstants.IntakePowers.collectIntakePower;
import static org.firstinspires.ftc.teamcode.Core.Util.Utils.Constants.IntakeConstants.IntakePowers.fullReverseIntakePower;
import static org.firstinspires.ftc.teamcode.Core.Util.Utils.Constants.IntakeConstants.IntakePowers.waitIntakePower;
import static org.firstinspires.ftc.teamcode.Core.Util.Utils.Constants.IntakeConstants.TransferPowers.collectTransferPower;
import static org.firstinspires.ftc.teamcode.Core.Util.Utils.Constants.IntakeConstants.TransferPowers.fullReverseTransferPower;
import static org.firstinspires.ftc.teamcode.Core.Util.Utils.Constants.IntakeConstants.TransferPowers.waitTransferPower;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.Core.Modules.Module;
import org.firstinspires.ftc.teamcode.Core.Util.Hardware.HighMotor;

import org.firstinspires.ftc.teamcode.Core.Util.Utils.Constants;

public class Intake implements Module {

    public ElapsedTime timer = new ElapsedTime();
    public HighMotor im, tm;
    private double powerIntake = 0, powerTransfer = 0;
    private States state;

    public enum States {
        Collect,
        Wait,
        Reversed,
        FullReversed,
    }

    public Intake(HardwareMap hwMap) {
        im = new HighMotor(hwMap.get(DcMotorEx.class, Constants.DeviceNames.intakeMotorName), 1);
        tm = new HighMotor(hwMap.get(DcMotorEx.class, Constants.DeviceNames.transferMotorName), 1);
        tm.motor.setDirection(DcMotorSimple.Direction.REVERSE);
    }

    public void setStates(States state) {
        this.state = state;
        switch (state) {
            case Collect:
                setPowerIntake(collectIntakePower);
                setPowerTransfer(collectTransferPower);
                break;
            case Reversed:
                setPowerIntake(fullReverseIntakePower);
                setPowerTransfer(collectTransferPower);
                break;
            case FullReversed:
                setPowerIntake(fullReverseIntakePower);
                setPowerTransfer(fullReverseTransferPower);
                break;
            case Wait:
                setPowerIntake(waitIntakePower);
                setPowerTransfer(waitTransferPower);
                break;
        }
    }

    public void setstates(States state, double time) {
        this.state = state;
        switch (state) {
            case Collect:
                setPowerIntake(collectIntakePower, time);
                setPowerTransfer(collectTransferPower, time);
                break;
            case Reversed:
                setPowerIntake(fullReverseIntakePower, time);
                setPowerTransfer(collectTransferPower, time);
                break;
            case FullReversed:
                setPowerIntake(fullReverseIntakePower, time);
                setPowerTransfer(fullReverseTransferPower, time);
                break;
            case Wait:
                setPowerIntake(waitIntakePower, time);
                setPowerTransfer(waitTransferPower, time);
                break;
        }
    }

    public States getState(){
        return state;
    }

    public void setPowerIntake(double power) {
        this.powerIntake = power;
        im.setPower(power);
    }

    public void setPowerTransfer(double power) {
        this.powerTransfer = power;
        tm.setPower(power);
    }

    public void setPowerIntake(double power, double time) {
        this.powerIntake = power;
        im.setPower(power, time);
    }

    public void setPowerTransfer(double power, double time) {
        this.powerTransfer = power;
        tm.setPower(power, time);
    }

    public double getPowerIntake() {
        return powerIntake;
    }

    public double getPowerTransfer() {
        return powerTransfer;
    }


    @Override
    public void update() {
        im.update();
        tm.update();
    }
}
