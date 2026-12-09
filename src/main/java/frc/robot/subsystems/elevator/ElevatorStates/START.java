package frc.robot.subsystems.elevator.ElevatorStates;

import frc.robot.subsystems.elevator.Elevator;

public class START extends StateBase {

  public START(Elevator elevator) {
    super(elevator);
    angle = 0;
    height = 0;
    motorSpeed = 0;
  }
}
