package frc.robot.subsystems.elevator.ElevatorStates;

import edu.wpi.first.wpilibj.Timer;
import frc.robot.Constants;
import frc.robot.subsystems.elevator.Elevator;
import frc.robot.subsystems.elevator.ElevatorIOReal;

public class StateBase {
  private ElevatorIOReal elevator;
  public double height;
  public double angle;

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
    

  }

  }
  




  

