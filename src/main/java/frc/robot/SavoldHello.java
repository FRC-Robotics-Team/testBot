// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class SavoldHello extends SubsystemBase {
  /** Creates a new SavoldHello. */
  private int counter = 0;
  public SavoldHello() {
    System.out.println("Savold subsystem initialized!");
    //test
  }

  @Override
  public void periodic() {
    counter++;
    SmartDashboard.putNumber("Savold Counter", counter);
    // This method will be called once per scheduler run
  }
}