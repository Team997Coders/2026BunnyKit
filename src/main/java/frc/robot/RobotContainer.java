// Copyright (c) 2021-2026 Littleton Robotics
// http://github.com/Mechanical-Advantage
//
// Use of this source code is governed by a BSD
// license that can be found in the LICENSE file
// at the root directory of this project.

package frc.robot;

import com.pathplanner.lib.auto.AutoBuilder;
import com.reduxrobotics.canand.CanandEventLoop;
import edu.wpi.first.apriltag.AprilTagFieldLayout;
import edu.wpi.first.math.geometry.Rotation3d;
import edu.wpi.first.math.geometry.Transform3d;
import edu.wpi.first.math.util.Units;
import edu.wpi.first.wpilibj.Filesystem;
import edu.wpi.first.wpilibj.GenericHID;
import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import edu.wpi.first.wpilibj2.command.sysid.SysIdRoutine;
import frc.robot.commands.DriveCommands;
import frc.robot.commands.autoElevator;
import frc.robot.commands.goTo;
import frc.robot.subsystems.drive.Drive;
import frc.robot.subsystems.drive.GoToGrid;
import frc.robot.subsystems.drive.GyroIO;
import frc.robot.subsystems.drive.GyroIORedux;
import frc.robot.subsystems.drive.ModuleIO;
import frc.robot.subsystems.drive.ModuleIOKraken;
import frc.robot.subsystems.drive.ModuleIOSim;
import frc.robot.subsystems.elevator.Elevator;
import frc.robot.subsystems.elevator.ElevatorIO;
import frc.robot.subsystems.elevator.ElevatorIOReal;
import frc.robot.subsystems.elevator.ElevatorIOSim;
import frc.robot.subsystems.elevator.ElevatorState;
import frc.robot.subsystems.endEffector.endEffector;
import frc.robot.subsystems.endEffector.endEffectorIO;
import frc.robot.subsystems.endEffector.endEffectorIOReal;
import frc.robot.subsystems.endEffector.endEffectorIOSim;
import frc.robot.subsystems.vision.Vision;
import frc.robot.subsystems.vision.VisionIO;
import frc.robot.subsystems.vision.VisionIOPhotonVision;
import frc.robot.subsystems.vision.VisionIOPhotonVisionSim;
import java.io.IOException;
import org.littletonrobotics.junction.networktables.LoggedDashboardChooser;

/**
 * This class is where the bulk of the robot should be declared. Since Command-based is a
 * "declarative" paradigm, very little robot logic should actually be handled in the {@link Robot}
 * periodic methods (other than the scheduler calls). Instead, the structure of the robot (including
 * subsystems, commands, and button mappings) should be declared here.
 */
public class RobotContainer {
  // Subsystems
  private final Drive drive;
  private final Elevator elevator;
  private final Vision vision;
  private final endEffector endEffector;

  private String frontCameraName = "pineapple";
  private Transform3d frontCameraTransform =
      new Transform3d(
          Units.inchesToMeters(5),
          Units.inchesToMeters(4.5),
          Units.inchesToMeters(18),
          new Rotation3d(Math.PI / 2, 0, 0));

  // Controller
  private final CommandXboxController controller = new CommandXboxController(0);
  //   private final CommandXboxController backupController = new CommandXboxController(1);

  // Dashboard inputs
  private final LoggedDashboardChooser<Command> autoChooser;

  /** The container for the robot. Contains subsystems, OI devices, and commands. */
  public RobotContainer() {
    CanandEventLoop.getInstance();
    switch (Constants.currentMode) {
      case REAL:
        // Real robot, instantiate hardware IO implementations
        drive =
            new Drive(
                new GyroIORedux(),
                new ModuleIOKraken(0),
                new ModuleIOKraken(1),
                new ModuleIOKraken(2),
                new ModuleIOKraken(3));

        elevator = new Elevator(new ElevatorIOReal());

        vision =
            new Vision(
                drive::addVisionMeasurement,
                new VisionIOPhotonVision(frontCameraName, frontCameraTransform));

        endEffector = new endEffector(new endEffectorIOReal());

        break;

      case SIM:
        // Sim robot, instantiate physics sim IO implementations
        drive =
            new Drive(
                new GyroIO() {},
                new ModuleIOSim(),
                new ModuleIOSim(),
                new ModuleIOSim(),
                new ModuleIOSim());

        elevator = new Elevator(new ElevatorIOSim());

        vision =
            new Vision(
                drive::addVisionMeasurement,
                new VisionIOPhotonVisionSim(frontCameraName, frontCameraTransform, drive::getPose));

        endEffector = new endEffector(new endEffectorIOSim());

        break;

      default:
        // Replayed robot, disable IO implementations
        drive =
            new Drive(
                new GyroIO() {},
                new ModuleIO() {},
                new ModuleIO() {},
                new ModuleIO() {},
                new ModuleIO() {});
        elevator = new Elevator(new ElevatorIO() {});

        vision = new Vision(drive::addVisionMeasurement, new VisionIO() {}, new VisionIO() {});

        endEffector = new endEffector(new endEffectorIO() {});

        break;
    }

    // Set up auto routines
    autoChooser = new LoggedDashboardChooser<>("Auto Choices", AutoBuilder.buildAutoChooser());

    // Set up SysId routines
    autoChooser.addOption(
        "Drive Wheel Radius Characterization", DriveCommands.wheelRadiusCharacterization(drive));
    autoChooser.addOption(
        "Drive Simple FF Characterization", DriveCommands.feedforwardCharacterization(drive));
    autoChooser.addOption(
        "Drive SysId (Quasistatic Forward)",
        drive.sysIdQuasistatic(SysIdRoutine.Direction.kForward));
    autoChooser.addOption(
        "Drive SysId (Quasistatic Reverse)",
        drive.sysIdQuasistatic(SysIdRoutine.Direction.kReverse));
    autoChooser.addOption(
        "Drive SysId (Dynamic Forward)", drive.sysIdDynamic(SysIdRoutine.Direction.kForward));
    autoChooser.addOption(
        "Drive SysId (Dynamic Reverse)", drive.sysIdDynamic(SysIdRoutine.Direction.kReverse));

    // Configure the button bindings
    configureButtonBindings();
  }

  /**
   * Use this method to define your button->command mappings. Buttons can be created by
   * instantiating a {@link GenericHID} or one of its subclasses ({@link
   * edu.wpi.first.wpilibj.Joystick} or {@link XboxController}), and then passing it to a {@link
   * edu.wpi.first.wpilibj2.command.button.JoystickButton}.
   */
  private void configureButtonBindings() {
    // Default command, normal field-relative drive
    drive.setDefaultCommand(
        DriveCommands.joystickDrive(
            drive,
            () -> -controller.getLeftY(),
            () -> -controller.getLeftX(),
            () -> -controller.getRightX()));

    AprilTagFieldLayout fieldTags;
    try {
      fieldTags =
          new AprilTagFieldLayout(
              Filesystem.getDeployDirectory().toPath().resolve("bunnyTagsOfficial.json"));
    } catch (IOException e) {
      e.printStackTrace();
      fieldTags = null; // will crash code :)
    }

    GoToGrid positions = new GoToGrid(fieldTags.getTags());
    goTo movement = new goTo(drive, positions);
    controller.a().whileTrue(movement.alongWith(new autoElevator(elevator, movement)));

    controller
        .rightBumper()
        .onTrue(Commands.runOnce(() -> elevator.setState(ElevatorState.INTAKE_TOPPLE_RIGHT)));

    controller
        .leftBumper()
        .onTrue(Commands.runOnce(() -> elevator.setState(ElevatorState.INTAKE_TOPPLE_LEFT)));

    SmartDashboard.putNumber("Manual Elevator Height", 0);
    controller
        .povLeft()
        .onTrue(
            Commands.runOnce(
                () ->
                    elevator.setPosition(
                        elevator.getHeight() - 0.05, elevator.getArmAngle().getRadians())));

    controller
        .povRight()
        .onTrue(
            Commands.runOnce(
                () ->
                    elevator.setPosition(
                        elevator.getHeight() + 0.05, elevator.getArmAngle().getRadians())));

    controller.povDown().onTrue(Commands.runOnce(() -> elevator.resetEncoders()));

    /*
    SmartDashboard.putNumber("Manual Arm Angle", 0);
    controller
        .a()
        .onTrue(
            Commands.run(
                () ->
                    elevator.setPosition(
                        elevator.getHeight(), elevator.getArmAngle().getRadians() - 0.1)));

    controller
        .b()
        .onTrue(
            Commands.run(
                () ->
                    elevator.setPosition(
                        elevator.getHeight(), elevator.getArmAngle().getRadians() + 0.1)));
                        */

    controller.povUp().onTrue(Commands.runOnce(() -> elevator.setState(ElevatorState.START)));
    // controller.a().onTrue(Commands.runOnce(() -> elevator.setState(ElevatorState.INTAKE_LEFT)));
    controller.x().onTrue(Commands.runOnce(() -> elevator.setState(ElevatorState.SCORE_LEFT)));
    controller.y().onTrue(Commands.runOnce(() -> elevator.setState(ElevatorState.SCORE_MAX_RIGHT)));
    controller.a().whileTrue(Commands.run(() -> endEffector.intake()));
    controller.b().onTrue(Commands.runOnce(() -> endEffector.score()));
  }

  /**
   * Use this to pass the autonomous command to the main {@link Robot} class.
   *
   * @return the command to run in autonomous
   */
  public Command getAutonomousCommand() {
    return autoChooser.get();
  }
}
