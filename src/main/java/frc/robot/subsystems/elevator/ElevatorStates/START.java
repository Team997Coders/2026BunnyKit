package frc.robot.subsystems.elevator.ElevatorStates;

import frc.robot.subsystems.elevator.ElevatorIOReal;

public class START extends StateBase{

    public START(ElevatorIOReal elevator) {
        super(elevator);
        angle = 0;
        height = 0;
        motorSpeed = 0;
    }



}
