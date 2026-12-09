package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.elevator.Elevator;
import frc.robot.subsystems.elevator.ElevatorState;
import frc.robot.subsystems.elevator.ElevatorState.M_ElevatorState;

public class autoElevator extends Command {
  private Elevator elevator;
  private goTo movement;
  private ElevatorState elevatorState;

  public autoElevator(Elevator elevator, goTo movement, ElevatorState elevatorState) {
    this.movement = movement;
    this.elevator = elevator;
    this.elevatorState = elevatorState;
  }

  @Override
  public void initialize() {
    if (movement.flip) {
      elevatorState.enterState(M_ElevatorState.M_SCORE_LEFT);
    } else {
      elevatorState.enterState(M_ElevatorState.M_SCORE_RIGHT);
    }
  }

  @Override
  public boolean isFinished() {
    return true;
  }
}
