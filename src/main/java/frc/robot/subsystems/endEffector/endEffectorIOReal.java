package frc.robot.subsystems.endEffector;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;

import frc.robot.subsystems.elevator.ElevatorIO.ElevatorIOInputs;

import static frc.robot.subsystems.endEffector.endEffectorConstants.*;

public class endEffectorIOReal implements endEffectorIO{
    public SparkMax motor;
    public endEffectorIOReal() {
        motor = new SparkMax(motorID, MotorType.kBrushless);
    }



    @Override
    public void setmotor(double speed) {
        motor.set(speed);
    }

}
