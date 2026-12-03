package org.firstinspires.ftc.teamcode.Core.Modules;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.Core.Modules.DriveModule.Follower.SpeediDrive;
import org.firstinspires.ftc.teamcode.Core.Modules.Intake.Intake;
import org.firstinspires.ftc.teamcode.Core.Modules.Outtake.Blocker;
import org.firstinspires.ftc.teamcode.Core.Modules.Outtake.Shooter;
import org.firstinspires.ftc.teamcode.Core.Util.Math.Pose;

public class Robot implements Module {
    ElapsedTime timerShoot = new ElapsedTime();
    public Actions lastAction = Actions.None;
    public Shooter shooter;
    public Intake intake;
    public SpeediDrive drive;
    private int shootState = 0;
    boolean isAuto;

    public enum Actions {
        Shoot,
        StopShoot,
        None,
    }

    public Robot(HardwareMap hwMap, boolean isAuto, Telemetry telemetry) {
        this.isAuto = isAuto;
        drive = new SpeediDrive(hwMap, new Pose(), telemetry, true, false);
        drive.localizer.odo.recalibrateIMU();
        shooter = new Shooter(hwMap, isAuto);
        intake = new Intake(hwMap);
    }


    public void setAction(Actions action) {
        lastAction = action;
        switch (action) {
            case Shoot:
                switch (shootState){
                    case 0:
                        if (shooter.atTarget()){
                            shooter.blocker.setState(Blocker.States.OpenRight);
                            timerShoot.reset();
                            shootState++;
                        }
                        break;
                    case 1:
                        shootState++;
                        break;
                    case 2:
                        if (shooter.atTarget()){
                            shooter.blocker.setState(Blocker.States.OpenLeft);
                            timerShoot.reset();
                        }
                        break;
                }
                // Aici trebuie sa faceti secventa in care verificati daca shooterul e la target, trageti pe dreapta, detectati
                // scaderea de viteza din pid si cand ajunge iar la target sa trageti si pe stanga
                break;
            case StopShoot:
                shootState = 0;
                shooter.blocker.setState(Blocker.States.Closed);
                break;
                // Aici opriti secventa in cazul in care vreau sa trag doar dreapta sa eliberez bumperul si sa nu traga si stanga
        }
    }

    public void start() {
        shooter.start();
    }

    @Override
    public void update() {
        drive.update();
        shooter.update();
        intake.update();
    }
}
