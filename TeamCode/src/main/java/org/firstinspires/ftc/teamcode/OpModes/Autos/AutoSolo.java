package org.firstinspires.ftc.teamcode.OpModes.Autos;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.teamcode.Core.Modules.DriveModule.Follower.SpeediDrive;
import org.firstinspires.ftc.teamcode.Core.Modules.Robot;
import org.firstinspires.ftc.teamcode.Core.Util.Math.Pose;


@Autonomous
public class AutoSolo extends LinearOpMode {
        ElapsedTime timer = new ElapsedTime();
        public Robot robot;

        int state = 0;

        @Override
        public void runOpMode() throws InterruptedException {
            robot = new Robot(hardwareMap, new Pose(0,0, DistanceUnit.CM,90, AngleUnit.DEGREES), true, telemetry);
            try {
                sleep(500);
            } catch (RuntimeException e) {
                throw new RuntimeException(e);
            }
            waitForStart();
            robot.start();
            timer.reset();

            while (opModeIsActive()) {
                switch (state) {
                    case 0:
                        robot.drive.setTargetPose(new Pose(-10, 0, DistanceUnit.CM, 90, AngleUnit.DEGREES), true);
                        state = 2;
                        break;
                    case 2:
                        robot.setAction(Robot.Actions.ShootAuto);
                            timer.reset();
                            state++;
                        break;
                    case 3:
                        if (robot.lastAction == Robot.Actions.StopShootAuto)
                            state++;
                        break;
                    case 4:
                        if (robot.drive.isDone()) {
                            robot.drive.setTargetPose(new Pose(-10, -50, DistanceUnit.CM, 90, AngleUnit.DEGREES), true);
                            state++;
                        }
                        break;
                    case 5:
                        if (robot.drive.isDone()) {
                            robot.drive.setTargetPose(new Pose(-110, -50, DistanceUnit.CM, 90, AngleUnit.DEGREES), true);
                            state++;
                        }
                        break;
                    case 6:
                        if (robot.drive.isDone()) {
                            robot.drive.setTargetPose(new Pose(-110, -210, DistanceUnit.CM, 0, AngleUnit.DEGREES), true);
                            state++;
                        }
                        break;
                    case 7:
                        if (robot.drive.isDone()) {
                            robot.drive.setTargetPose(new Pose(-130, -210, DistanceUnit.CM, 0, AngleUnit.DEGREES), true);
                            state++;
                        }
                        break;
                }
                robot.update();
            }
        }
    }