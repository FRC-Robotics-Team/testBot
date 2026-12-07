package frc.robot;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class MeolaHello extends SubsystemBase {
    private int counter = 0;

  public MeolaHello() {
    System.out.println("Meola subsystem initialized!");
  }

  @Override
  public void periodic() {
    counter++;
    SmartDashboard.putNumber("Meola Counter", counter);
  }
}