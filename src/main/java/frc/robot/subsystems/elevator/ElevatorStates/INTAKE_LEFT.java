package frc.robot.subsystems.elevator.ElevatorStates;

import static frc.robot.subsystems.elevator.ElevatorConstants.pickUpStandingHeight;
import frc.robot.subsystems.elevator.ElevatorIOReal;
import static frc.robot.subsystems.elevator.ElevatorConstants.spinSpeed;


public class INTAKE_LEFT extends StateBase{
    
    public INTAKE_LEFT(ElevatorIOReal elevator) {
        super(elevator);
        angle = -Math.PI / 2;
        height = pickUpStandingHeight;
        motorSpeed = -spinSpeed;
    }



}
