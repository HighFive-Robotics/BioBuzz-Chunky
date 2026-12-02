package org.firstinspires.ftc.teamcode.OpModes.Tests;

import static org.firstinspires.ftc.teamcode.Core.Util.Utils.Constants.OuttakeConstants.FlywheelConstants.targetTest;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Core.Modules.DriveModule.Follower.SpeediDrive;
import org.firstinspires.ftc.teamcode.Core.Modules.Outtake.Flywheel;
import org.firstinspires.ftc.teamcode.Core.Util.Math.Pose;

@TeleOp
public class ShooterTest extends LinearOpMode {
    SpeediDrive drive;
    public Flywheel flywheel;
    @Override
    public void runOpMode() throws InterruptedException {
        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());
        drive = new SpeediDrive(hardwareMap,new Pose(),telemetry,false);
        flywheel = new Flywheel(hardwareMap);
        waitForStart();
        while (opModeIsActive()){
            drive.drive(gamepad1);

            if(gamepad1.crossWasPressed()){
                flywheel.setTargetRpm(targetTest);
            }
            if(gamepad1.circleWasPressed()){
                flywheel.setTargetRpm(0);
            }
            telemetry.addData("target:", flywheel.getTargetRpm());
            telemetry.addData("error:", flywheel.getTargetRpm() - flywheel.getRpm());
            telemetry.addData("velo:", flywheel.getRpm());
            telemetry.addData("power:", flywheel.getPower());
            flywheel.update();
            drive.update();
            telemetry.update();
        }

    }
}
