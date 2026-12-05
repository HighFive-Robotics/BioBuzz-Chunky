package org.firstinspires.ftc.teamcode.Core.Modules;

import com.qualcomm.hardware.lynx.LynxModule;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.Core.Modules.DriveModule.Follower.SpeediDrive;
import org.firstinspires.ftc.teamcode.Core.Modules.Intake.Intake;
import org.firstinspires.ftc.teamcode.Core.Modules.Outtake.Blocker;
import org.firstinspires.ftc.teamcode.Core.Modules.Outtake.Shooter;
import org.firstinspires.ftc.teamcode.Core.Util.Math.Pose;
import org.firstinspires.ftc.teamcode.Core.Util.Utils.Globals;

import java.util.List;

public class Robot implements Module {

    HardwareMap hardwareMap;
    ElapsedTime timerShoot = new ElapsedTime();
    public List<LynxModule> allHubs;
    public Actions lastAction = Actions.None;
    public Shooter shooter;
    public Intake intake;
    public SpeediDrive drive;
    private int shootStateRight = 0, shootStateLeft = 0, shootStateAuto = 0;
    boolean isAuto;

    public enum Actions {
        ShootRight,
        ShootLeft,
        StopShootRight,
        StopShootLeft,
        ShootAuto,
        StopShootAuto,
        None,
    }

    public Robot(HardwareMap hwMap, boolean isAuto, Telemetry telemetry) {
        hardwareMap = hwMap;
        this.isAuto = isAuto;
        if(isAuto){
            drive = new SpeediDrive(hwMap, new Pose(), telemetry, false, true);
        } else {
            drive = new SpeediDrive(hwMap, new Pose(), telemetry, true, false);
        }
        drive.localizer.odo.recalibrateIMU();
        shooter = new Shooter(hwMap, isAuto);
        intake = new Intake(hwMap);

        allHubs = hardwareMap.getAll(LynxModule.class);
        for (LynxModule hub : allHubs) {
            hub.setBulkCachingMode(LynxModule.BulkCachingMode.MANUAL);
        }
    }

    public Robot(HardwareMap hwMap, Pose pose, boolean isAuto, Telemetry telemetry) {
        hardwareMap = hwMap;
        this.isAuto = isAuto;
        if(isAuto){
            drive = new SpeediDrive(hwMap, pose, telemetry, false, true);
        } else {
            drive = new SpeediDrive(hwMap, pose, telemetry, true, false);
        }
        drive.localizer.odo.recalibrateIMU();
        shooter = new Shooter(hwMap, isAuto);
        intake = new Intake(hwMap);

        allHubs = hardwareMap.getAll(LynxModule.class);
        for (LynxModule hub : allHubs) {
            hub.setBulkCachingMode(LynxModule.BulkCachingMode.MANUAL);
        }
    }


    public void setAction(Actions action) {
        lastAction = action;
        switch (action) {
            case ShootRight:
                shootStateRight = 1;
                break;
            case StopShootRight:
                shootStateRight = 0;
                shooter.blocker.setState(Blocker.States.Closed);
                break;
            case ShootLeft:
                shootStateLeft = 1;
                break;
            case StopShootLeft:
                shootStateLeft = 0;
                shooter.blocker.setState(Blocker.States.Closed);
                break;
            case ShootAuto:
                shootStateAuto = 1;
                break;
            case StopShootAuto:
                shootStateAuto = 0;
                shooter.blocker.setState(Blocker.States.Closed);
                break;
        }
    }

    public void start() {
        shooter.start();
        intake.setStates(Intake.States.Collect);
    }

    @Override
    public void update() {
        Globals.voltage = hardwareMap.voltageSensor.iterator().next().getVoltage();

        if (lastAction == Actions.ShootRight) {
            switch (shootStateRight) {
                case 1:
                    if (shooter.atTarget()) {
                        shooter.blocker.setState(Blocker.States.OpenRight);
                        timerShoot.reset();
                        shootStateRight++;
                    }
                    break;
                case 2:
                    if (hasShot()) {
                        shooter.blocker.setState(Blocker.States.CloseRight);
                        shootStateRight++;
                    }
                    break;
                case 3:
                    if (shooter.atTarget()) {
                        shooter.blocker.setState(Blocker.States.OpenLeft);
                        timerShoot.reset();
                        shootStateRight = 4;
                    }
                    break;
                case 4:
                    if (hasShot()) {
                        shooter.blocker.setState(Blocker.States.CloseLeft);
                        shootStateRight = 1;
                    }
                    break;
            }
        }

        if (lastAction == Actions.ShootLeft) {
            switch (shootStateLeft) {
                case 1:
                    if (shooter.atTarget()) {
                        shooter.blocker.setState(Blocker.States.OpenLeft);
                        timerShoot.reset();
                        shootStateLeft++;
                    }
                    break;
                case 2:
                    if (hasShot()) {
                        shooter.blocker.setState(Blocker.States.CloseLeft);
                        shootStateLeft++;
                    }
                    break;
                case 3:
                    if (shooter.atTarget()) {
                        shooter.blocker.setState(Blocker.States.OpenRight);
                        timerShoot.reset();
                        shootStateLeft = 4;
                    }
                    break;
                case 4:
                    if (hasShot()) {
                        shooter.blocker.setState(Blocker.States.CloseRight);
                        shootStateLeft = 1;
                    }
                    break;
            }
        }
        if (lastAction == Actions.ShootAuto){
            switch (shootStateAuto) {
                case 1:
                    if (shooter.atTarget()) {
                        shooter.blocker.setState(Blocker.States.OpenRight);
                        timerShoot.reset();
                        shootStateAuto++;
                    }
                    break;
                case 2:
                    if (hasShot()) {
                        shooter.blocker.setState(Blocker.States.CloseRight);
                        shootStateAuto++;
                    }
                    break;
                case 3:
                    if (shooter.atTarget()) {
                        shooter.blocker.setState(Blocker.States.OpenLeft);
                        timerShoot.reset();
                        shootStateAuto = 4;
                    }
                    break;
                case 4:
                    if (hasShot()) {
                        timerShoot.reset();
                        shootStateAuto = 5;
                    }
                case 5:
                    if (timerShoot.milliseconds() >= 750) {
                        shooter.blocker.setState(Blocker.States.CloseLeft);
                        setAction(Actions.StopShootAuto);
                    }
                    break;
            }
        }

        drive.update();
        shooter.update();
        intake.update();

        for (LynxModule hub : allHubs) {
            hub.clearBulkCache();
        }
    }

    public boolean hasShot() {
        return timerShoot.milliseconds() >= 500 || (shooter.flywheel.getTargetRpm() - shooter.flywheel.getRpm() >= 75);
    }
}
