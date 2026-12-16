package frc.robot.subsystems;
//package frc.robot.subsystems;

import edu.wpi.first.wpilibj2.command.SubsystemBase;


import edu.wpi.first.wpilibj.drive.DifferentialDrive;

import com.ctre.phoenix.motorcontrol.TalonSRXControlMode;
import com.ctre.phoenix.motorcontrol.can.TalonSRX;


public class DriveTrain extends SubsystemBase {

  private final TalonSRX leftLead = new TalonSRX(3);
  private final TalonSRX rightLead = new TalonSRX(1);

  private final TalonSRX leftFollower = new TalonSRX(4);
  private final TalonSRX rightFollower = new TalonSRX(2);



  private DifferentialDrive  differentialDrive;

  public DriveTrain() {
    
    rightLead.setInverted(true);
    rightFollower.setInverted(true);

    rightFollower.follow(rightLead);
    leftFollower.follow(leftLead);

    differentialDrive = new DifferentialDrive(
        output -> leftLead.set(TalonSRXControlMode.PercentOutput, output),
        output -> rightLead.set(TalonSRXControlMode.PercentOutput, output)
    );

  }

  @Override
  public void periodic() {
  }

  public void arcadeDrive(double xSpeed, double zRotation) {
    differentialDrive.arcadeDrive(xSpeed, zRotation);
  }

  public void stopMotors() {
    rightLead.set(TalonSRXControlMode.PercentOutput, 0);
    leftLead.set(TalonSRXControlMode.PercentOutput, 0);
  }

  public DifferentialDrive getDifferentialDrive() {
    return differentialDrive;
  }

}
