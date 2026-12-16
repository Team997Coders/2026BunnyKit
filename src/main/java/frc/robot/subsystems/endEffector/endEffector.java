package frc.robot.subsystems.endEffector;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.subsystems.endEffector.endEffectorIO.EndEffectorIOInputs;

public class endEffector extends SubsystemBase {
  private final endEffectorIO io;
  private final EndEffectorIOInputs inputs = new EndEffectorIOInputs();

  public endEffector(endEffectorIO io) {
    this.io = io;
  }

  public void periodic() {
    io.updateInputs(inputs);
  }

  public void intake() {
    io.intake();
  }

  public void score() {
    io.score();
  }
}
