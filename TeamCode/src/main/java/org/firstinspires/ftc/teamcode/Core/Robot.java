package org.firstinspires.ftc.teamcode.Core;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.Core.Modules.DriveModule.Follower.SpeediDrive;
import org.firstinspires.ftc.teamcode.Core.Modules.Intake.Intake;
import org.firstinspires.ftc.teamcode.Core.Modules.Module;
import org.firstinspires.ftc.teamcode.Core.Modules.Outtake.Blocker;
import org.firstinspires.ftc.teamcode.Core.Modules.Outtake.Shooter;
import org.firstinspires.ftc.teamcode.Core.Util.Math.Pose;

public class Robot implements Module {
    ElapsedTime timerShoot = new ElapsedTime();
    public Actions lastAction = Actions.None;
    public Shooter shooter;
    public Intake intake;
    public SpeediDrive drive;
    boolean isAuto;

    public enum Actions{
        Shoot,
        Wait,
        None,
    }
    public Robot(HardwareMap hwMap, boolean isAuto, Telemetry telemetry){
        this.isAuto = isAuto;
        drive = new SpeediDrive(hwMap, new Pose(), telemetry, true, false);
        drive.localizer.odo.recalibrateIMU();
        shooter = new Shooter(hwMap, isAuto);
        intake = new Intake(hwMap);
    }


    public void setAction(Actions action){
        lastAction = action;
        switch (action){
            case Shoot:

        }
    }
    public void start(){
        shooter.start();
    }

    @Override
    public void update() {
        drive.update();
        shooter.update();
        intake.update();
    }
}
