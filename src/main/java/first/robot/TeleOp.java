// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package first.robot;

import org.wpilib.command3.button.CommandXboxController;
import org.wpilib.driverstation.XboxController;
import org.wpilib.opmode.OpMode;
import org.wpilib.opmode.Teleop;

@Teleop
public class TeleOp implements OpMode {
  private final Robot robot;
  private final CommandXboxController xbox = new CommandXboxController(0);
  // private final CommandXboxController xbox = new CommandXboxController(0);

  public TeleOp(Robot robot) {
    this.robot = robot;
        robot.drivetrain.setDefaultCommand(robot.drivetrain.arcadeDrive(() -> -xbox.getLeftY(), () -> xbox.getRightX()));
        robot.arm.setDefaultCommand(robot.arm.move(() -> xbox.getLeftTrigger(), () -> xbox.getRightTrigger()));
  }

  public void periodic() {
    
  }
}
