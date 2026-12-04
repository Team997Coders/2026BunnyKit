package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.elevator.Elevator;
import frc.robot.subsystems.elevator.ElevatorState;
import frc.robot.subsystems.elevator.ElevatorState.M_ElevatorState;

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
        M_ElevatorState.M_START.enterState();
    } else {
        M_ElevatorState.M_SCORE_RIGHT.enterState();
    }
  }

  @Override
  public boolean isFinished() {
    return true;
  }
}
