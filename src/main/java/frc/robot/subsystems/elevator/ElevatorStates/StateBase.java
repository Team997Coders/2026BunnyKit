package frc.robot.subsystems.elevator.ElevatorStates;

import edu.wpi.first.math.geometry.Rotation2d;
import frc.robot.subsystems.elevator.Elevator;
import frc.robot.subsystems.endEffector.endEffector;
import frc.robot.subsystems.endEffector.endEffectorIOReal;

public class StateBase {
  private Elevator elevator;
  private endEffectorIOReal endEffector;
  public double height;
  public double angle;
  public double motorSpeed;

  public StateBase(Elevator elevator) {
    this.elevator = elevator;
  }

  public void enterState() {

    elevator.setPosition(height, angle);
  }

  public boolean atState() {
    if (elevator.getArmAngle() == Rotation2d.fromDegrees(angle) && elevator.getHeight() == height) {
      return true;
    } else {
      return false;
    }
  }

  public void coneMovement() {
    endEffector.setmotor(motorSpeed);
  }
}
