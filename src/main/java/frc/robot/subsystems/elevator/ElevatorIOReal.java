package frc.robot.subsystems.elevator;

import static frc.robot.subsystems.elevator.ElevatorConstants.*;

import com.revrobotics.PersistMode;
import com.revrobotics.RelativeEncoder;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.SparkMaxConfig;
import edu.wpi.first.math.MathUtil;
import edu.wpi.first.math.controller.PIDController;

public class ElevatorIOReal implements ElevatorIO {
  public SparkMax motor1;
  public SparkMax motor2;
  public RelativeEncoder motor1encoder;
  public RelativeEncoder motor2encoder;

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
    motor1encoder = motor1.getEncoder();
    motor2encoder = motor2.getEncoder();

    motor1encoder.setPosition(0);
    motor2encoder.setPosition(0);

    SparkMaxConfig config1 = new SparkMaxConfig();
    SparkMaxConfig config2 = new SparkMaxConfig();
    config1.idleMode(IdleMode.kCoast);
    config2.idleMode(IdleMode.kCoast);
    motor1.configure(
        config1, com.revrobotics.ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
    motor2.configure(
        config2, com.revrobotics.ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
    // armencoder = new Canandmag(ElevatorConstants.armcoderID);
  }

  @Override
  public void updateInputs(ElevatorIOInputs inputs) {
    frontController.setSetpoint(targetAngleTicks - targetHeightTicks);
    backController.setSetpoint(targetAngleTicks + targetHeightTicks);

    frontAppliedVolts =
        elevatorFFvolts
            + frontController.calculate(
                motor1encoder.getPosition() * ticksPerRadianMotor / 2.0 / Math.PI);
    backAppliedVolts =
        -elevatorFFvolts
            + backController.calculate(
                motor2encoder.getPosition() * ticksPerRadianMotor / 2.0 / Math.PI);

    motor1.setVoltage(MathUtil.clamp(frontAppliedVolts, -motorVoltageLimit, motorVoltageLimit));
    motor2.setVoltage(MathUtil.clamp(backAppliedVolts, -motorVoltageLimit, motorVoltageLimit));

    inputs.frontMotorAppliedVolts = frontAppliedVolts;
    inputs.backMotorAppliedVolts = backAppliedVolts;
    inputs.frontMotorConnected = true;
    inputs.backMotorConnected = true;
    inputs.frontMotorCurrentAmps = motor1.getOutputCurrent();
    inputs.backMotorCurrentAmps = motor2.getOutputCurrent();
    inputs.frontMotorPositionRad = motor1encoder.getPosition();
    inputs.backMotorPositionRad = motor2encoder.getPosition();

    inputs.frontMotorVelocityRadPerSec = motor1encoder.getVelocity();

    inputs.backMotorVelocityRadPerSec = motor2encoder.getVelocity();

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
    if (height > maxExtensionMeters) {
      setElevatorHeightEncoderTicks(maxExtensionMeters * ticksPerMeter / 2.0);
    } else if (height < 0.0) {
      setElevatorHeightEncoderTicks(0.0);
    } else {
      setElevatorHeightEncoderTicks(height * ticksPerMeter / 2.0);
    }
  }

  public void setElevatorHeightEncoderTicks(double ticks) {
    targetHeightTicks = ticks;
  }

  public void setArmAngleRad(double radians) {
    setArmAngleEncoderTicks(radians * ticksPerRadianArm / 2.0);
  }

  public void setArmAngleEncoderTicks(double ticks) {
    targetAngleTicks = ticks;
  }

  public double getHeightMeters() {
    return getHeightTicks() / ticksPerMeter;
  }

  public double getHeightTicks() {
    return ((motor2encoder.getPosition() - motor1encoder.getPosition()) * ticksPerRadianMotor)
        / (2 * Math.PI);
  }

  public double getArmAngleRadians() {
    return getArmAngleTicks() / ticksPerRadianArm;
  }

  public double getArmAngleTicks() {
    return ((motor1encoder.getPosition() + motor2encoder.getPosition()) * ticksPerRadianMotor)
        / (2 * Math.PI);
  }

  public void resetEncoders() {
    motor1encoder.setPosition(0);
    motor2encoder.setPosition(0);
  }
}
