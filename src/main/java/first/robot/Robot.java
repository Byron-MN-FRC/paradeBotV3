// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package first.robot;

import org.wpilib.command3.Scheduler;
import org.wpilib.command3.Trigger;
import org.wpilib.command3.button.CommandGamepad;
import org.wpilib.framework.OpModeRobot;

import first.robot.constants.DriverConstants;
import first.robot.mechanisms.Arm;
import first.robot.mechanisms.Drivetrain;

public class Robot extends OpModeRobot {
  // final ExampleMechanism exampleMechanism = new ExampleMechanism();
  public final Drivetrain drivetrain = new Drivetrain();
  public final Arm arm = new Arm();
  final CommandGamepad exampleController =
      new CommandGamepad(DriverConstants.DRIVER_CONTROLLER_PORT);

  public Robot() {
    Trigger armLimit = new Trigger(() -> arm.getLimitSwitch());
    armLimit.whileTrue(arm.stop());
  }

  @Override
  public void robotPeriodic() {
    Scheduler.getDefault().run();
    drivetrain.periodic();
    arm.periodic();
    
  }
}
