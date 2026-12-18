package frc.robot.subsystems.endEffector;

import static frc.robot.subsystems.endEffector.endEffectorConstants.*;

import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;

import edu.wpi.first.math.system.plant.LinearSystemId;
import edu.wpi.first.wpilibj.DigitalInput;
import edu.wpi.first.wpilibj.Timer;
import edu.wpi.first.wpilibj.simulation.DCMotorSim;

public class endEffectorIOSim implements endEffectorIO {
//     public DCMotorSim simMotor;
//   public DigitalInput beamBrake;
//   private final Timer m_timer = new Timer();

//   public endEffectorIOSim() {
//     // simMotor = new DCMotorSim(
//     //         LinearSystemId.createDCMotorSystem());
//     beamBrake = new DigitalInput(beamBrakeID);
//   }

//   @Override
//   public void setmotor(double speed) {
//     motor.setVoltage(speed);
    
//   }

//   @Override
//   public void intake() {
//     if (!beamBrake.get()) {
//       motor.setVoltage(intakeSpeed);
//     } else {
//       motor.setVoltage(0);
//     }
//   }

//   @Override
//   public void score() {
//     double outSpeed = StartOutTakeSpeed;
//     m_timer.restart();
//     while (outSpeed > endOuttakeSpeed){
//         double elapsedSeconds = m_timer.get();
//         motor.setVoltage(outSpeed);
//         outSpeed = StartOutTakeSpeed - (decayRate * elapsedSeconds);
//     }

  //}
  
}

