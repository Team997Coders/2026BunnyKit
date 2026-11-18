package frc.robot.subsystems.elevator.ElevatorStates;

import edu.wpi.first.wpilibj.Timer;
import frc.robot.Constants;
import frc.robot.subsystems.IntakeThing;
import frc.robot.subsystems.elevator.Elevator;
import frc.robot.subsystems.elevator.ElevatorIOReal;

public class StateBase {
  private ElevatorIOReal elevator;
  private double height;
  private double angle;
  private boolean deploy_bar;
  private Timer timer;
  private IntakeThing intake;

  public StateBase(ElevatorIOReal elevator, double height, double angle, boolean deploy_bar, IntakeThing intake) {
    this.elevator = elevator;
    this.height = height;
    this.angle = angle;
    this.height = height;
    this.deploy_bar = deploy_bar;
    this.intake = intake;
    timer = new Timer();
  }

 
  public void enter() {

    // Make bar_deployed: a boolean function within IntakeThing that checks whether the bar is deployed
    //Make retract: a void funtion in IntakeThing that retracts the bar
    

    
    boolean canMove = true;
    timer.start();

    if (deploy_bar) { // add && !bar_deployed to the condition later
      intake.deploy();
    } // else if (intake.bar_deployed && (!deploy_bar) {
    //    intake.retract();
    //}
    else {
      elevator.setArmAngleRad(angle);
      elevator.setElevatorHeightMeters(height);
    }
  
    while (timer.get() < Constants.intakeDeployTime){
      if (canMove && deploy_bar && (Constants.intakeDeployTime - 0.1 < timer.get())){
        elevator.setArmAngleRad(angle);
        elevator.setElevatorHeightMeters(height);
        canMove = false;
    }    
    /* else if (canMove && (deploy_bar || (intake.bar_deployed && !deploy_bar) &&  (Constants.intakeDeployTime - 0.1 < timer.get())) {
        elevator.setArmAngleRad(angle);
        elevator.setElevatorHeightMeters(height);
        canMove = false;
    }
    */

    }
  }


  }

  

