package frc.robot.subsystems.elevator.ElevatorStates;

import static frc.robot.subsystems.elevator.ElevatorConstants.pickUpStandingHeight;
import static frc.robot.subsystems.elevator.ElevatorConstants.spinSpeed;

import frc.robot.subsystems.elevator.Elevator;

public class INTAKE_RIGHT extends StateBase {

  public INTAKE_RIGHT(Elevator elevator) {
    super(elevator);
    angle = Math.PI / 2;
    height = pickUpStandingHeight;
    motorSpeed = -spinSpeed;
  }
}
