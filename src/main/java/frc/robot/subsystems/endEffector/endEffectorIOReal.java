package frc.robot.subsystems.endEffector;

import static frc.robot.subsystems.endEffector.endEffectorConstants.*;

import com.revrobotics.spark.SparkLowLevel.MotorType;

import edu.wpi.first.wpilibj.DigitalInput;

import com.revrobotics.spark.SparkMax;

public class endEffectorIOReal implements endEffectorIO {
  public SparkMax motor;
  public DigitalInput beamBrake;

  public endEffectorIOReal() {
    motor = new SparkMax(motorID, MotorType.kBrushless);
    beamBrake = new DigitalInput(beamBrakeID);
  }

  @Override
  public void setmotor(double speed) {
    motor.set(speed);
  }

  @Override
  public void intake() {
    if (!beamBrake.get()) {
        motor.set(intakeSpeed);
    } else {
        motor.set(0);
    }
  }

   @Override
 public void score() {
    motor.set(outtakeSpeed);
    }



}
