package frc.robot;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class MeolaHello extends SubsystemBase {
    private int count;
    public MeolaHello() {
        count = 0;
    }

    public void increase() {
        count++;
    }
    public int getCount() {
        return count;
    }
}