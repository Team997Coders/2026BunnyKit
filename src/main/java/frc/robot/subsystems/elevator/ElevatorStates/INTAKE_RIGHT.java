package frc.robot.subsystems.elevator.ElevatorStates;

import static frc.robot.subsystems.elevator.ElevatorConstants.pickUpStandingHeight;
import static frc.robot.subsystems.elevator.ElevatorConstants.spinSpeed;
import static frc.robot.subsystems.elevator.ElevatorConstants.spinSpeed;


import frc.robot.subsystems.elevator.ElevatorIOReal;

public class INTAKE_RIGHT extends StateBase{
    
    public INTAKE_RIGHT(ElevatorIOReal elevator) {
        super(elevator);
        angle = Math.PI / 2;
        height = pickUpStandingHeight;
        motorSpeed = -spinSpeed;
    }


}
