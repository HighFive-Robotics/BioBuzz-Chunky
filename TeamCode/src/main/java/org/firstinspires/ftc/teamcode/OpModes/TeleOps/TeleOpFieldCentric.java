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
        robot.shooter.setTargetRpm(targetRPM);
        while (opModeIsActive()) {
            if (gamepad1.psWasPressed()) {
                robot.drive.resetPosition(new Pose());
            }

            robot.drive.driveFieldCentric(gamepad1, robot.drive.localizer.getPoseEstimate().getHeading(AngleUnit.RADIANS));

            if (gamepad1.rightTriggerWasPressed()) {
                if (robot.intake.getState() == Intake.States.Collect) {
                    robot.intake.setStates(Intake.States.Wait);
                } else {
                    robot.intake.setStates(Intake.States.Collect);
                }
            }

            if (gamepad1.leftTriggerWasPressed()) {
                if (robot.intake.getState() == Intake.States.Reversed) {
                    robot.intake.setStates(Intake.States.Wait);
                } else {
                    robot.intake.setStates(Intake.States.Reversed);
                }
            }

            if (gamepad1.circleWasPressed()) {
                robot.intake.setStates(Intake.States.FullReversed);
            }

            if (gamepad1.rightBumperWasPressed()) {
                robot.setAction(Robot.Actions.Shoot);
            } else if (gamepad1.rightBumperWasReleased()) {
                robot.setAction(Robot.Actions.StopShoot);

                if (gamepad1.triangleWasPressed()) {
                    robot.intake.setStates(Intake.States.Wait);
                }
                if (gamepad1.leftBumperWasPressed()) {
                    robot.intake.setStates(Intake.States.Reversed);
                }
                if (gamepad1.circleWasPressed()) {
                    robot.intake.setStates(Intake.States.FullReversed);
                }
                if (gamepad1.right_trigger >= 0.5 && robot.shooter.flywheel.atTarget()) {
                    robot.shooter.blocker.setState(Blocker.States.OpenRight);
                } else if (gamepad1.rightTriggerWasReleased()) {
                    robot.shooter.blocker.setState(Blocker.States.Closed);

                }

                if (gamepad1.left_bumper && robot.shooter.flywheel.atTarget()) {
                    robot.shooter.blocker.setState(Blocker.States.OpenLeft);

                } else if (gamepad1.leftBumperWasReleased()) {

                } else if (gamepad1.leftTriggerWasReleased()) {
                    robot.shooter.blocker.setState(Blocker.States.Closed);
                }
                if (gamepad1.crossWasPressed() && robot.shooter.flywheel.atTarget()) {
                    robot.shooter.blocker.setState(Blocker.States.Open);
                } else if (gamepad1.crossWasReleased()) {

                    robot.shooter.blocker.setState(Blocker.States.Closed);
                }
            }
            robot.update();
        }
    }
}