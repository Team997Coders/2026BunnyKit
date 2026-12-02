package frc.robot.subsystems.elevator.ElevatorStates;
import static frc.robot.subsystems.elevator.ElevatorConstants.pickUpToppledHeight;
import static frc.robot.subsystems.elevator.ElevatorConstants.toppledAngle;
import static frc.robot.subsystems.elevator.ElevatorConstants.spinSpeed;


import frc.robot.subsystems.elevator.ElevatorIOReal;

public class INTAKE_TOPPLE_LEFT extends StateBase{
    
    public INTAKE_TOPPLE_LEFT(ElevatorIOReal elevator) {
        super(elevator);
        angle = -toppledAngle;
        height = pickUpToppledHeight;
        motorSpeed = -spinSpeed;
    }



}