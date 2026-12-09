package frc.robot.subsystems.elevator;

import static frc.robot.subsystems.elevator.ElevatorConstants.*;

import frc.robot.subsystems.elevator.ElevatorStates.INTAKE_LEFT;
import frc.robot.subsystems.elevator.ElevatorStates.INTAKE_RIGHT;
import frc.robot.subsystems.elevator.ElevatorStates.INTAKE_TOPPLE_LEFT;
import frc.robot.subsystems.elevator.ElevatorStates.INTAKE_TOPPLE_RIGHT;
import frc.robot.subsystems.elevator.ElevatorStates.SCORE_LEFT;
import frc.robot.subsystems.elevator.ElevatorStates.SCORE_LEFT_MAX;
import frc.robot.subsystems.elevator.ElevatorStates.SCORE_RIGHT;
import frc.robot.subsystems.elevator.ElevatorStates.SCORE_RIGHT_MAX;
import frc.robot.subsystems.elevator.ElevatorStates.START;
import frc.robot.subsystems.elevator.ElevatorStates.StateBase;

public class ElevatorState {

  public static Elevator m_elevator;

  public ElevatorState(Elevator elevator) {
    m_elevator = elevator;
  }

  private static START START = new START(m_elevator);
  private static INTAKE_RIGHT INTAKE_RIGHT = new INTAKE_RIGHT(m_elevator);
  private static INTAKE_LEFT INTAKE_LEFT = new INTAKE_LEFT(m_elevator);
  private static INTAKE_TOPPLE_LEFT INTAKE_TOPPLE_LEFT = new INTAKE_TOPPLE_LEFT(m_elevator);
  private static INTAKE_TOPPLE_RIGHT INTAKE_TOPPLE_RIGHT = new INTAKE_TOPPLE_RIGHT(m_elevator);
  private static SCORE_RIGHT SCORE_RIGHT = new SCORE_RIGHT(m_elevator);
  private static SCORE_LEFT SCORE_LEFT = new SCORE_LEFT(m_elevator);
  private static SCORE_RIGHT_MAX SCORE_RIGHT_MAX = new SCORE_RIGHT_MAX(m_elevator);
  private static SCORE_LEFT_MAX SCORE_LEFT_MAX = new SCORE_LEFT_MAX(m_elevator);

  public enum M_ElevatorState {

    // RIGHT AND LEFT: determined by straight forward (0 on gyro/starting position)
    M_START(START), // Default position for elevator, with elevator down and arm straight up
    M_INTAKE_RIGHT(INTAKE_RIGHT), // Picks up standing cones on the right side
    M_INTAKE_LEFT(INTAKE_LEFT), // Picks up standing cones on the left side
    M_INTAKE_TOPPLE_RIGHT(INTAKE_TOPPLE_RIGHT), // Picks up toppled cones on the right side
    M_INTAKE_TOPPLE_LEFT(INTAKE_TOPPLE_LEFT), // Picks up toppled cones on the left side
    M_SCORE_RIGHT(SCORE_RIGHT), // Score cones (lower-not max height) on the right side
    M_SCORE_LEFT(SCORE_LEFT), // Score cones (lower-not max height) on the left side
    M_SCORE_MAX_RIGHT(SCORE_RIGHT_MAX), // Scores cones (max height of elevator) on the right side
    M_SCORE_MAX_LEFT(SCORE_LEFT_MAX); // Scores cones (max height of elevator) on the left side

    private StateBase state;

    private M_ElevatorState(StateBase state) {

      this.state = state;
    }

    public void enterState() {
      state.enterState();
    }

    public boolean atState() {
      return state.atState();
    }

    public void coneMovement() {
      state.coneMovement();
    }

    // /**
    //  * Constructs a position for the elevator with both a height and arm angle
    //  *
    //  * @param armAngle The angle of the arm in Radians, with 0 being straight up and positive
    // being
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
    //  * @param armAngle The angle of the arm in Radians, with 0 being straight up and positive
    // being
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
  }

  public void enterState(M_ElevatorState m_state) {
    m_state.enterState();
  }

  public boolean atState(M_ElevatorState m_state) {
    return m_state.atState();
  }

  public void coneMovement(M_ElevatorState m_state) {
    m_state.coneMovement();
  }
}
