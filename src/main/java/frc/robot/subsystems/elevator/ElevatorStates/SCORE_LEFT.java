package frc.robot.subsystems.elevator.ElevatorStates;

import static frc.robot.subsystems.elevator.ElevatorConstants.pickUpStandingHeight;
import static frc.robot.subsystems.elevator.ElevatorConstants.scoreLowHeight;

import frc.robot.subsystems.elevator.ElevatorIOReal;

public class SCORE_LEFT extends StateBase{
    
    public SCORE_LEFT(ElevatorIOReal elevator) {
        super(elevator);
        angle = -Math.PI / 2;
        height = scoreLowHeight;
    }
    
}
