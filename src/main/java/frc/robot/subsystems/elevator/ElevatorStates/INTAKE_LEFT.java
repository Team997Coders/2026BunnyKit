package frc.robot.subsystems.elevator.ElevatorStates;

import static frc.robot.subsystems.elevator.ElevatorConstants.pickUpStandingHeight;
import static frc.robot.subsystems.elevator.ElevatorConstants.toppledAngle;

import frc.robot.subsystems.elevator.ElevatorIOReal;

public class INTAKE_LEFT extends StateBase{
    
    public INTAKE_LEFT(ElevatorIOReal elevator) {
        super(elevator);
        angle = -toppledAngle;
        height = pickUpStandingHeight;
    }

}
