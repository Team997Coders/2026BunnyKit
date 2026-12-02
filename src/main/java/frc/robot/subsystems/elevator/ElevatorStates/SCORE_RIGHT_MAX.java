package frc.robot.subsystems.elevator.ElevatorStates;

import static frc.robot.subsystems.elevator.ElevatorConstants.scoreHighHeight;
import static frc.robot.subsystems.elevator.ElevatorConstants.spinSpeed;


import frc.robot.subsystems.elevator.ElevatorIOReal;

public class SCORE_RIGHT_MAX extends StateBase{
    
    public SCORE_RIGHT_MAX(ElevatorIOReal elevator) {
        super(elevator);
        angle = Math.PI / 4;
        height = scoreHighHeight;
        motorSpeed = spinSpeed;
    }

}
