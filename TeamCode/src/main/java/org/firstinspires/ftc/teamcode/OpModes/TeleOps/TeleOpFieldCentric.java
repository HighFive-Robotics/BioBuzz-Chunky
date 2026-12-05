package org.firstinspires.ftc.teamcode.OpModes.TeleOps;

import static org.firstinspires.ftc.teamcode.Core.Util.Utils.Constants.OuttakeConstants.FlywheelConstants.targetRPM;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.teamcode.Core.Modules.Intake.Intake;
import org.firstinspires.ftc.teamcode.Core.Modules.Outtake.Blocker;
import org.firstinspires.ftc.teamcode.Core.Modules.Robot;
import org.firstinspires.ftc.teamcode.Core.Util.Math.Pose;

@TeleOp
public class TeleOpFieldCentric extends LinearOpMode {
    public Robot robot;

    @Override
    public void runOpMode() throws InterruptedException {
        robot = new Robot(hardwareMap, false, telemetry);
        waitForStart();
        robot.start();
        while (opModeIsActive()) {
            if (gamepad1.psWasPressed()) {
                robot.drive.resetPosition(new Pose());
            }

            robot.drive.driveFieldCentric(gamepad1, robot.drive.localizer.getPoseEstimate().getHeading(AngleUnit.RADIANS));

            if (gamepad1.rightBumperWasPressed()) {
                if (robot.intake.getState() == Intake.States.Collect) {
                    robot.intake.setStates(Intake.States.Wait);
                } else {
                    robot.intake.setStates(Intake.States.Collect);
                }
            }

            if (gamepad1.leftBumperWasPressed()) {
                if (robot.intake.getState() == Intake.States.Reversed) {
                    robot.intake.setStates(Intake.States.Wait);
                } else {
                    robot.intake.setStates(Intake.States.Reversed);
                }
            }

            if (gamepad1.circleWasPressed()) {
                robot.intake.setStates(Intake.States.FullReversed);
            }

            if (gamepad1.triangleWasPressed()) {
                robot.intake.setStates(Intake.States.Wait);
            }

            if (gamepad1.rightTriggerWasPressed()) {
                robot.setAction(Robot.Actions.ShootRight);
            } else if (gamepad1.rightTriggerWasReleased()) {
                robot.setAction(Robot.Actions.StopShootRight);
            }

            if (gamepad1.leftTriggerWasPressed()) {
                robot.setAction(Robot.Actions.ShootLeft);
            } else if (gamepad1.leftTriggerWasReleased()) {
                robot.setAction(Robot.Actions.StopShootLeft);
            }

            telemetry.addData("target:", robot.shooter.flywheel.getTargetRpm());
            telemetry.addData("velo:", robot.shooter.flywheel.getRpm());
            telemetry.addData("atTarget:", robot.shooter.flywheel.atTarget());
            telemetry.update();
            robot.update();
        }
    }
}