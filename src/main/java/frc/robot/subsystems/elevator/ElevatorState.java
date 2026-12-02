package frc.robot.subsystems.elevator;

import static frc.robot.subsystems.elevator.ElevatorConstants.*;

import frc.robot.subsystems.elevator.ElevatorStates.SCORE_RIGHT;
import frc.robot.subsystems.elevator.ElevatorStates.START;
import frc.robot.subsystems.elevator.ElevatorStates.StateBase;
import frc.robot.subsystems.elevator.ElevatorStates.INTAKE_RIGHT;
import frc.robot.subsystems.elevator.ElevatorStates.INTAKE_LEFT;
import frc.robot.subsystems.elevator.ElevatorStates.INTAKE_TOPPLE_RIGHT;
import frc.robot.subsystems.elevator.ElevatorStates.INTAKE_TOPPLE_LEFT;
import frc.robot.subsystems.elevator.ElevatorStates.SCORE_RIGHT;
import frc.robot.subsystems.elevator.ElevatorStates.SCORE_LEFT;
import frc.robot.subsystems.elevator.ElevatorStates.SCORE_RIGHT_MAX;
import frc.robot.subsystems.elevator.ElevatorStates.SCORE_LEFT_MAX;





public class ElevatorState {
  private  ElevatorIOReal elevator;
  private START START = new START(elevator);
  private INTAKE_RIGHT INTAKE_RIGHT = new INTAKE_RIGHT(elevator);
  private INTAKE_LEFT INTAKE_LEFT = new INTAKE_LEFT(elevator);


  public ElevatorState() {}
  
  public enum M_ElevatorState {
    
  //   // RIGHT AND LEFT: determined by straight forward (0 on gyro/starting position)
  // M_START(), // Default position for elevator, with elevator down and arm straight up 
  // M_INTAKE_RIGHT() , // Picks up standing cones on the right side
  // M_INTAKE_LEFT(), // Picks up standing cones on the left side
  // M_INTAKE_TOPPLE_RIGHT(), // Picks up toppled cones on the right side
  // INTAKE_TOPPLE_LEFT(), // Picks up toppled cones on the left side
  // M_SCORE_RIGHT(), // Score cones (lower-not max height) on the right side
  // M_SCORE_LEFT(), // Score cones (lower-not max height) on the left side
  // M_SCORE_MAX_RIGHT(), // Scores cones (max height of elevator) on the right side
  // M_SCORE_MAX_LEFT(); // Scores cones (max height of elevator) on the left side


  
  private Class<?> state;
  private M_ElevatorState (Class<?> state) { 
    this.state = state;
  }


  public void enterState() {
    this.enterState();
  }

  public boolean atState() {
    return this.atState();
  }

  public void coneMovement() {
    this.coneMovement();
  }


  
  // /**
  //  * Constructs a position for the elevator with both a height and arm angle
  //  *
  //  * @param armAngle The angle of the arm in Radians, with 0 being straight up and positive being
  //  *     clockwise (while robot facing straight forwards)
  //  * @param height The height of the elevator in Meters with 0 being at the bottom
  //  * @throws IllegalArgumentException If the height is less than zero.
  //  */
  // private ElevatorState(double armAngle, double height) throws IllegalArgumentException {
  //   if (height < 0) {
  //     throw new IllegalArgumentException("Height cannot be negative.");
  //   } else {
  //     this.armAngle = armAngle;
  //     this.height = height;
  //   }
  // }

  // /**
  //  * Constructs a position for the elevator with both a height and arm angle
  //  *
  //  * @param armAngle The angle of the arm in Radians, with 0 being straight up and positive being
  //  *     clockwise (while robot facing straight forwards)
  //  * @param height The height of the elevator in Meters with 0 being at the bottom
  //  * @param deployBar defaults to false, true for tipped cone -> it will flip it back up during
  //  *     intake process
  //  * @throws IllegalArgumentException If the height is less than zero.
  //  */
  // private ElevatorState(double armAngle, double height, boolean deployBar) {
  //   this.armAngle = armAngle;
  //   this.height = height;
  //   this.deployBar = deployBar;
  // }

  // /**
  //  * @return height of elevator in meters, with 0 being bottomed out
  //  */
  // public double getHeight() {
  //   return this.height;
  // }

  // /**
  //  * @return angle of the elevator arm in radians, with 0 being straight up and positive is
  //  *     clockwise
  //  */
  // public double getAngle() {
  //   return this.armAngle / 2.0;
  // }

  // /**
  //  * @return whether during the intake process robot will deploy the bar to flip cones back up
  //  */
  // public boolean shouldDeployBar() {
  //   return this.deployBar;
  // }
}}
