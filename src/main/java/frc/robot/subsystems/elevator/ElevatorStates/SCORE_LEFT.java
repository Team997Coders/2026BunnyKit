package frc.robot.subsystems.elevator.ElevatorStates;

import static frc.robot.subsystems.elevator.ElevatorConstants.scoreLowHeight;
import static frc.robot.subsystems.elevator.ElevatorConstants.spinSpeed;

import frc.robot.subsystems.elevator.Elevator;

public class SCORE_LEFT extends StateBase {

  public SCORE_LEFT(Elevator elevator) {
    super(elevator);
    angle = -Math.PI / 2;
    height = scoreLowHeight;
    motorSpeed = spinSpeed;
  }
}
