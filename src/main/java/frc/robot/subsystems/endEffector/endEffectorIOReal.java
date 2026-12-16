package frc.robot.subsystems.endEffector;

import static frc.robot.subsystems.endEffector.endEffectorConstants.*;

import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import edu.wpi.first.wpilibj.DigitalInput;
import edu.wpi.first.wpilibj.Timer;

public class endEffectorIOReal implements endEffectorIO {
  public SparkMax motor;
  public DigitalInput beamBrake;

  public endEffectorIOReal() {
    motor = new SparkMax(motorID, MotorType.kBrushless);
    beamBrake = new DigitalInput(beamBrakeID);
  }

  @Override
  public void setmotor(double speed) {
    motor.setVoltage(speed);
    
  }

  @Override
  public void intake() {
    if (!beamBrake.get()) {
      motor.setVoltage(intakeSpeed);
    } else {
      motor.setVoltage(0);
    }
  }

  @Override
  public void score() {
    motor.set(StartOutTakeSpeed);
    
  }
  
}
