package frc.robot.subsystems.endEffector;

import static frc.robot.subsystems.endEffector.endEffectorConstants.*;

import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;

public class endEffectorIOReal implements endEffectorIO {
  public SparkMax motor;

  public endEffectorIOReal() {
    motor = new SparkMax(motorID, MotorType.kBrushless);
  }

  @Override
  public void setmotor(double speed) {
    motor.set(speed);
  }
}
