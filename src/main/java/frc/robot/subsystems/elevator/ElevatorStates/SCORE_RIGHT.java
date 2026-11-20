package frc.robot.subsystems.elevator.ElevatorStates;

import static frc.robot.subsystems.elevator.ElevatorConstants.pickUpStandingHeight;
import static frc.robot.subsystems.elevator.ElevatorConstants.scoreLowHeight;
import static frc.robot.subsystems.elevator.ElevatorConstants.toppledAngle;

import frc.robot.subsystems.elevator.ElevatorIOReal;

public class SCORE_RIGHT extends StateBase{
    
    public SCORE_RIGHT(ElevatorIOReal elevator) {
        super(elevator);
        angle = Math.PI / 2;
        height = scoreLowHeight;
    }

}
