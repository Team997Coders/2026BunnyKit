package frc.robot.subsystems.elevator;

import static frc.robot.subsystems.elevator.ElevatorConstants.*;

import com.revrobotics.spark.SparkAbsoluteEncoder;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import edu.wpi.first.math.MathUtil;
import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;

public class ElevatorIOReal implements ElevatorIO {
  public SparkMax motor1;
  public SparkMax motor2;
  public SparkAbsoluteEncoder motor1encoder;
  public SparkAbsoluteEncoder motor2encoder;
  // public Canandmag armencoder;
  public static ElevatorState currentState;

  private PIDController frontController =
      new PIDController(elevatorRealP, elevatorRealI, elevatorRealD);
  private PIDController backController =
      new PIDController(elevatorRealP, elevatorSimI, elevatorRealD);
  private double elevatorFFvolts =
      ElevatorConstants
          .elevatorFFvolts; // Assuming FF volts is going to be the bare minimum to keep the
  // elevator from dropping
  private double frontAppliedVolts = 0.0;
  private double backAppliedVolts = 0.0;

  private double targetHeightTicks = 0.0;
  private double targetAngleTicks = 0.0;

  public ElevatorIOReal() {
    motor1 = new SparkMax(ElevatorConstants.motor1ID, MotorType.kBrushless);
    motor2 = new SparkMax(ElevatorConstants.motor2ID, MotorType.kBrushless);
    motor1encoder = motor1.getAbsoluteEncoder();
    motor2encoder = motor2.getAbsoluteEncoder();
    // armencoder = new Canandmag(ElevatorConstants.armcoderID);
  }

  @Override
  public void updateInputs(ElevatorIOInputs inputs) {
    frontController.setSetpoint(targetAngleTicks + targetHeightTicks);
    backController.setSetpoint(targetAngleTicks - targetHeightTicks);

    frontAppliedVolts =
        elevatorFFvolts
            + frontController.calculate(motor1encoder.getPosition() * ticksPerRadianMotor);
    backAppliedVolts =
        -elevatorFFvolts
            + backController.calculate(motor2encoder.getPosition() * ticksPerRadianMotor);

    motor1.setVoltage(MathUtil.clamp(frontAppliedVolts, -motorVoltageLimit, motorVoltageLimit));
    motor2.setVoltage(MathUtil.clamp(backAppliedVolts, -motorVoltageLimit, motorVoltageLimit));

    inputs.frontMotorAppliedVolts = frontAppliedVolts;
    inputs.backMotorAppliedVolts = backAppliedVolts;
    inputs.frontMotorConnected = true;
    inputs.backMotorConnected = true;
    inputs.frontMotorCurrentAmps = motor1.getOutputCurrent();
    inputs.backMotorCurrentAmps = motor2.getOutputCurrent();
    inputs.frontMotorPositionRad = motor1encoder.getPosition();
    SmartDashboard.putNumber("front motor position", motor1encoder.getPosition());
    inputs.backMotorPositionRad = motor2encoder.getPosition();
    SmartDashboard.putNumber("back motor position", motor2encoder.getPosition());
    inputs.frontMotorVelocityRadPerSec = motor1encoder.getVelocity();
    SmartDashboard.putNumber("front motor velocity", motor1encoder.getVelocity());
    inputs.backMotorVelocityRadPerSec = motor2encoder.getVelocity();
    SmartDashboard.putNumber("back motor velocity", motor2encoder.getVelocity());

    inputs.targetHeightMeters = targetHeightTicks / ticksPerMeter;
    inputs.targetHeightTicks = targetHeightTicks;
    inputs.currentHeightMeters = getHeightMeters();
    inputs.currentHeightTicks = getHeightTicks();
    inputs.targetArmAngleRadians = targetAngleTicks / ticksPerRadianArm;
    inputs.targetArmAngleTicks = targetAngleTicks;
    inputs.currentArmAngleRadians = getArmAngleRadians();
    inputs.currentArmAngleTicks = getArmAngleTicks();

    // inputs.elevatorTimestamps = new double[] {Timer.getFPGATimestamp()};
    // inputs.frontPositionsRad = new double[] {inputs.frontMotorPositionRad};
    // inputs.backPositionsRad = new double[] {inputs.backMotorPositionRad};
  }

  public void setElevatorHeightMeters(double height) {
    if (height > maxHeight) {
      setElevatorHeightEncoderTicks(maxHeight * ticksPerMeter);
    } else if (height < minHeight) {
      setElevatorHeightEncoderTicks(minHeight * ticksPerMeter);
    } else {
      setElevatorHeightEncoderTicks(height * ticksPerMeter);
    }
  }

  public void setElevatorHeightEncoderTicks(double ticks) {
    targetHeightTicks = ticks;
  }

  public void setArmAngleRad(double radians) {
    setArmAngleEncoderTicks(radians * ticksPerRadianArm);
  }

  public void setArmAngleEncoderTicks(double ticks) {
    targetAngleTicks = ticks;
  }

  public double getHeightMeters() {
    return getHeightTicks() / ticksPerMeter;
  }

  public double getHeightTicks() {
    return (motor1encoder.getPosition() - motor2encoder.getPosition()) * ticksPerRadianMotor;
  }

  public double getArmAngleRadians() {
    return getArmAngleTicks() / ticksPerRadianArm;
  }

  public double getArmAngleTicks() {
    return (motor1encoder.getPosition() + motor2encoder.getPosition()) * ticksPerRadianMotor;
  }
}
