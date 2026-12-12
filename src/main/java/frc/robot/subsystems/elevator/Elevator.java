// Copyright (c) 2021-2026 Littleton Robotics
// http://github.com/Mechanical-Advantage
//
// Use of this source code is governed by a BSD
// license that can be found in the LICENSE file
// at the root directory of this project.

package frc.robot.subsystems.elevator;

import static frc.robot.subsystems.elevator.ElevatorConstants.*;

import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.wpilibj.Alert;
import edu.wpi.first.wpilibj.Alert.AlertType;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import org.littletonrobotics.junction.Logger;

public class Elevator extends SubsystemBase {
  private final ElevatorIO io;
  private final ElevatorIOInputsAutoLogged inputs = new ElevatorIOInputsAutoLogged();

  private final Alert frontDisconnectedAlert;
  private final Alert backDisconnectedAlert;

  public Elevator(ElevatorIO io) {
    this.io = io;

    frontDisconnectedAlert = new Alert("Disconnected front motor on elevator.", AlertType.kError);
    backDisconnectedAlert = new Alert("Disconnected back motor on elevator.", AlertType.kError);
  }

  public void periodic() {
    io.updateInputs(inputs);
    Logger.processInputs("Elevator", inputs);
    SmartDashboard.putNumber("front motor position", inputs.frontMotorPositionRad);
    SmartDashboard.putNumber("back motor position", inputs.backMotorPositionRad);
    SmartDashboard.putNumber("front motor velocity", inputs.frontMotorVelocityRadPerSec);
    SmartDashboard.putNumber("back motor velocity", inputs.backMotorVelocityRadPerSec);

    // Update alerts
    frontDisconnectedAlert.set(!inputs.frontMotorConnected);
    backDisconnectedAlert.set(!inputs.backMotorConnected);
  }

  /**
   * Sets the target height and angle of the elevator
   *
   * @param height in meters, 0 is bottom
   * @param angle in radians, 0 is straight up, clockwise is positive
   */
  public void setPosition(double height, double angle) {
    io.setElevatorHeightMeters(height);
    io.setArmAngleRad(angle);
  }

  /**
   * Sets the target state of the elevator
   *
   * @param state Enum of a bunch of states
   */
  public void setState(ElevatorState state) {
    setPosition(state.getHeight(), state.getAngle());
  }

  /**
   * @return angle of the elevator arm in radians, with 0 being straight up and positive is
   *     clockwise
   */
  public Rotation2d getArmAngle() {
    return new Rotation2d(inputs.currentArmAngleRadians);
  }

  /**
   * @return height of elevator in meters, with 0 being bottomed out
   */
  public double getHeight() {
    return inputs.currentHeightMeters;
  }

  /** Resets the elevator height encoders to both be zero */
  public void resetEncoders() {
    io.resetEncoders();
  }
}
