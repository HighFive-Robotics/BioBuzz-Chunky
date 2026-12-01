package org.firstinspires.ftc.teamcode.Core;

import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.teamcode.Core.Modules.DriveModule.Follower.SpeediDrive;
import org.firstinspires.ftc.teamcode.Core.Modules.Intake.Intake;
import org.firstinspires.ftc.teamcode.Core.Modules.Module;
import org.firstinspires.ftc.teamcode.Core.Modules.Outtake.Shooter;
import org.firstinspires.ftc.teamcode.Core.Util.Math.Pose;

public class Robot implements Module {
    ElapsedTime timerShoot = new ElapsedTime();
    protected HardwareMap hwMap;
    public States state;
    public Actions lastAction = Actions.None;
    public Shooter shooter;
    public Intake intake;
    boolean isAuto;

    public enum States {
        Collect,
        Shooting
    }
    public enum Actions{
        Shoot,
        StopShoot,
        None,
    }
    public Robot(HardwareMap hwMap, boolean isAuto, Telemetry telemetry, Gamepad gamepad){
        this.hwMap = hwMap;
        this.isAuto = isAuto;
        SpeediDrive drive = new SpeediDrive(hwMap, new Pose(), telemetry, true, false);
        drive.localizer.odo.recalibrateIMU();
        if (!isAuto){
            drive.driveFieldCentric(gamepad, drive.localizer.getPoseEstimate().getHeading(AngleUnit.RADIANS));
            drive.update();
        }
        shooter = new Shooter(hwMap, isAuto);
        intake = new Intake(hwMap, isAuto);
    }
    public Robot(HardwareMap hwMap, boolean isAuto, Telemetry telemetry){
        this.hwMap = hwMap;
        this.isAuto = isAuto;
        SpeediDrive drive = new SpeediDrive(hwMap, new Pose(), telemetry, true, false);
        drive.localizer.odo.recalibrateIMU();
        shooter = new Shooter(hwMap, isAuto);
        intake = new Intake(hwMap, isAuto);
    }

    public void setAction(Actions action){
        lastAction = action;
        switch (action){
            case Shoot:

        }
    }

    @Override
    public void update() {

    }
}
