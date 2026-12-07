package frc.robot;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class HelloAdyson extends SubsystemBase {
  private int counter = 0;

  public HelloAdyson() {
    System.out.println("Adyson subsystem initialized!");
  }

  @Override
  public void periodic() {
    counter++;
    SmartDashboard.putNumber("Adyson Counter", counter);
  }
}