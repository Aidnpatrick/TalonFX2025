// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;

import java.util.function.DoubleSupplier;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.DriveTrain;

public class ArcadeDrive extends Command {
  private DoubleSupplier m_speedSupplier;
  private DoubleSupplier m_rotationSupplier;
  private DriveTrain m_driveTrain;


  public ArcadeDrive(DriveTrain driveTrain, DoubleSupplier speedSupplier, DoubleSupplier rotationSupplier) {
    m_driveTrain = driveTrain;
    m_speedSupplier = speedSupplier;
    m_rotationSupplier = rotationSupplier;
    addRequirements(m_driveTrain);
  }

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {}

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {
    m_driveTrain.arcadeDrive(m_speedSupplier.getAsDouble()*0.5, m_rotationSupplier.getAsDouble()*0.5);
  }

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {

  }

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    return false;
  }
}
