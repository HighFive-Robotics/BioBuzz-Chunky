package org.firstinspires.ftc.teamcode.OpModes.Autos;

import static org.firstinspires.ftc.teamcode.Core.Util.Utils.Constants.MecanumChassisConstants.forwardMultiplier;
import static org.firstinspires.ftc.teamcode.Core.Util.Utils.Constants.MecanumChassisConstants.lateralMultiplier;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.teamcode.Core.Modules.DriveModule.Follower.SpeediDrive;
import org.firstinspires.ftc.teamcode.Core.Modules.Intake.Intake;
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
                        robot.drive.setTargetPose(new Pose(0, -20, DistanceUnit.CM, 90, AngleUnit.DEGREES), true);
                        state = 2;
                        break;
                    case 2:
                        robot.setAction(Robot.Actions.ShootAuto);
                            timer.reset();
                            state++;
                        break;
                    case 3:
                        if (robot.lastAction == Robot.Actions.StopShootAuto || timer.milliseconds() >= 10000){
                            timer.reset();
                            state++;
                        }
                        break;
                    case 4:
                        if (robot.drive.isDone() && timer.milliseconds() >= 200) {
                            robot.drive.setTargetPose(new Pose(-50, -100, DistanceUnit.CM, 0, AngleUnit.DEGREES), true);
                            forwardMultiplier = 4.5;
                            state++;
                        }
                        break;
                    case 5:
                        if (robot.drive.reachedTarget(10)) {
                            robot.drive.setTargetPose(new Pose(-200, -125, DistanceUnit.CM, 0, AngleUnit.DEGREES), true);
                            lateralMultiplier = 4.5;
                            state++;
                        }
                        break;
                }
                robot.update();
            }
        }
    }