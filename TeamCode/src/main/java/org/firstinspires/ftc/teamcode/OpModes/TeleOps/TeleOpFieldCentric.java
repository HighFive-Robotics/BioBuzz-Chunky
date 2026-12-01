package org.firstinspires.ftc.teamcode.OpModes.TeleOps;

import static org.firstinspires.ftc.teamcode.Core.Util.Utils.Constants.OuttakeConstants.FlywheelConstants.targetRPM;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.Core.Modules.Intake.Intake;
import org.firstinspires.ftc.teamcode.Core.Modules.Outtake.Blocker;
import org.firstinspires.ftc.teamcode.Core.Robot;
import org.firstinspires.ftc.teamcode.Core.Util.Math.Pose;

public class TeleOpFieldCentric extends LinearOpMode {
    public Robot robot;
    @Override
    public void runOpMode() throws InterruptedException {
        robot = new Robot(hardwareMap, false, telemetry);
        waitForStart();
        robot.shooter.setTargetRpm(targetRPM);
        while (opModeIsActive()) {
            if (gamepad1.psWasPressed()) {
                robot.drive.resetPosition(new Pose());
            }
            if (gamepad1.rightBumperWasPressed()) {
                robot.intake.setStates(Intake.States.Collect);
            }
            if (gamepad1.triangleWasPressed()) {
               robot.intake.setStates(Intake.States.Wait);
            }
            if (gamepad1.leftBumperWasPressed()) {
                robot.intake.setStates(Intake.States.Reversed);
            }
            if (gamepad1. circleWasPressed()){
                robot.intake.setStates(Intake.States.FullReversed);
            }
            if (gamepad1.right_trigger >= 0.5 && robot.shooter.flywheel.atTarget()) {
                robot.shooter.blocker.setState(Blocker.States.OpenRight);
            } else if (gamepad1.rightTriggerWasReleased()){
                robot.shooter.blocker.setState(Blocker.States.Closed);
            }
            if (gamepad1.left_trigger >= 0.5 && robot.shooter.flywheel.atTarget()) {
                robot.shooter.blocker.setState(Blocker.States.OpenLeft);
            } else if (gamepad1.leftTriggerWasReleased()){
                robot.shooter.blocker.setState(Blocker.States.Closed);
            }
            if (gamepad1.cross && robot.shooter.flywheel.atTarget()) {
                robot.shooter.blocker.setState(Blocker.States.Open);
            } else if (gamepad1.crossWasReleased()){
                robot.shooter.blocker.setState(Blocker.States.Closed);
            }
        }
        robot.update();
    }
}
