package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.elevator.Elevator;
import frc.robot.subsystems.elevator.ElevatorState;

public class autoElevator extends Command {
  private Elevator elevator;
  private goTo movement;

  public autoElevator(Elevator elevator, goTo movement) {
    this.movement = movement;
    this.elevator = elevator;
  }

  @Override
  public void initialize() {
    if (movement.flip) {
      elevator.setState(ElevatorState.SCORE_LEFT);
    } else {
      elevator.setState(ElevatorState.SCORE_RIGHT);
    }
  }

  @Override
  public boolean isFinished() {
    return true;
  }
}
