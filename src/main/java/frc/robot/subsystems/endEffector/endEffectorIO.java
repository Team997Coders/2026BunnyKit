package frc.robot.subsystems.endEffector;

import org.littletonrobotics.junction.AutoLog;


public interface endEffectorIO {
    @AutoLog
  public static class EndEffectorIOInputs {
    
  }

  public default void updateInputs(EndEffectorIOInputs input) {}

  public default void setmotor(double speed) {}

  
  }
