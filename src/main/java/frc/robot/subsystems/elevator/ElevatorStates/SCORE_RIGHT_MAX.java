package frc.robot.subsystems.elevator.ElevatorStates;

import static frc.robot.subsystems.elevator.ElevatorConstants.pickUpStandingHeight;
import static frc.robot.subsystems.elevator.ElevatorConstants.scoreHighHeight;
import static frc.robot.subsystems.elevator.ElevatorConstants.scoreLowHeight;
import static frc.robot.subsystems.elevator.ElevatorConstants.toppledAngle;

import frc.robot.subsystems.elevator.ElevatorIOReal;

public class SCORE_RIGHT_MAX extends StateBase{
    
    public SCORE_RIGHT_MAX(ElevatorIOReal elevator) {
        super(elevator);
        angle = Math.PI / 4;
        height = scoreHighHeight;
    }

}
