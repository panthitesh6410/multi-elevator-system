package com.system.elevator;

import com.system.elevator.entities.Elevator;
import com.system.elevator.entities.ExternalRequest;
import com.system.elevator.entities.InternalRequest;
import com.system.elevator.enums.Direction;
import com.system.elevator.services.ElevatorSystem;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ElevatorApplication {

    public static void main(String[] args) {
        SpringApplication.run(ElevatorApplication.class, args);

        ElevatorSystem elevatorSystem = new ElevatorSystem();

        // Pre-requisites / setups:
        // creating elevators amd adding into elevatorSystem
        Elevator elevator1 = new Elevator("E1", 0, 250);
        Elevator elevator2 = new Elevator("E2", 0, 250);
        Elevator elevator3 = new Elevator("E3", 0, 250);

        elevatorSystem.addElevator(elevator1);
        elevatorSystem.addElevator(elevator2);
        elevatorSystem.addElevator(elevator3);

        // Test main flow:

        Elevator elevatorAllocated = elevatorSystem.callElevator(new ExternalRequest(1, Direction.DOWN));
        elevatorSystem.moveElevator(elevatorAllocated);

        // elevatorSystem.fillElevator(elevatorAllocated, 300);

        elevatorSystem.selectFloor(elevatorAllocated, new InternalRequest(-2));
        elevatorSystem.selectFloor(elevatorAllocated, new InternalRequest(10));

        elevatorSystem.moveElevator(elevatorAllocated);


    }

}
