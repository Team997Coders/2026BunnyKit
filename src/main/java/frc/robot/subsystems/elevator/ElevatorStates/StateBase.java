package frc.robot.subsystems.elevator.ElevatorStates;

import edu.wpi.first.wpilibj.Timer;
import frc.robot.Constants;
import frc.robot.subsystems.elevator.Elevator;
import frc.robot.subsystems.elevator.ElevatorIOReal;
import frc.robot.subsystems.endEffector.endEffector;
import frc.robot.subsystems.endEffector.endEffectorIOReal;

public class StateBase {
  private ElevatorIOReal elevator;
  private endEffectorIOReal endEffector;
  public double height;
  public double angle;
  public double motorSpeed;
  


  public StateBase(ElevatorIOReal elevator) {
    this.elevator = elevator;
    }

 
  public void enterState() {

      elevator.setArmAngleRad(angle);
      elevator.setElevatorHeightMeters(height);
  
    }

  public boolean atState() {
    if (elevator.getArmAngleRadians() == angle && elevator.getHeightMeters() == height) {
      return true;
    } else {
      return false;
    }
  }
  
  public void coneMovement() {
    endEffector.setmotor(motorSpeed);
  }
      
  }
  