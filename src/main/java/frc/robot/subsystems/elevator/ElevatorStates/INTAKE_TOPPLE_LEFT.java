package frc.robot.subsystems.elevator.ElevatorStates;

import static frc.robot.subsystems.elevator.ElevatorConstants.pickUpStandingHeight;
import static frc.robot.subsystems.elevator.ElevatorConstants.toppledAngle;

import frc.robot.subsystems.elevator.ElevatorIOReal;

public class INTAKE_TOPPLE_LEFT extends StateBase{
    
    public INTAKE_TOPPLE_LEFT(ElevatorIOReal elevator) {
        super(elevator);
        angle = -toppledAngle;
        height = pickUpStandingHeight;
    }

}