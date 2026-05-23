package com.system.elevator.services;

import com.system.elevator.entities.Elevator;
import com.system.elevator.entities.ExternalRequest;
import com.system.elevator.entities.InternalRequest;
import com.system.elevator.enums.Direction;
import com.system.elevator.enums.ElevatorState;
import com.system.elevator.exceptions.ElevatorNotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.AutoPopulatingList;

import java.util.ArrayList;
import java.util.List;

import static java.lang.System.exit;

@Slf4j
@Service
public class ElevatorSystem {

    private List<Elevator> elevatorList;

    private final IElevatorSelectionStrategy elevatorSelectionStrategy;

    @Autowired
    public ElevatorSystem() {
        this.elevatorList = new ArrayList<>();
        this.elevatorSelectionStrategy = new NearestElevatorSelectionStrategy();    // hard-coded for now.
    }

    public void addElevator(Elevator elevator) {
        this.elevatorList.add(elevator);
        log.info("Elevator Added Successfully - {}", elevator.getElevatorId());
    }

    public List<Elevator> getElevatorList() {
        log.info("Elevator List - {}", elevatorList);
        return elevatorList;
    }

    // called 1st
    public Elevator callElevator(ExternalRequest externalRequest){
        log.info("Elevator request received from floor - {} to go in {} direction", externalRequest
                .getSourceFloor(), externalRequest.getDirection());
        Elevator elevatorAllocated = null;
        try{
            elevatorAllocated = elevatorSelectionStrategy.selectElevator(elevatorList, externalRequest);
            int sourceFloor = externalRequest.getSourceFloor();

            // decide based on elevator current position
            if(sourceFloor > elevatorAllocated.getCurrentFloor()){
                elevatorAllocated.setDirection(Direction.UP);
                elevatorAllocated.getUpRequests().add(sourceFloor);
            } else{
                elevatorAllocated.setDirection(Direction.DOWN);
                elevatorAllocated.getDownRequests().add(sourceFloor);
            }
        } catch (ElevatorNotFoundException ex){
            log.error("Elevator Selection Failed - {}", ex.getMessage());
            return null;
        }
        return elevatorAllocated;
    }

    // called 2nd
    public void selectFloor(Elevator elevator, InternalRequest internalRequest){
        if(elevator.getCurrentFloor() < internalRequest.getDestinationFloor()){
            elevator.getUpRequests().add(internalRequest.getDestinationFloor());
        } else{
            elevator.getDownRequests().add(internalRequest.getDestinationFloor());
        }
    }

    public void fillElevator(Elevator elevator, double weight){
        if(elevator.getCurrentWeight()+weight > elevator.getMaxWeight()){
            log.error("Elevator Maximum Weight Exceeded - {}", elevator.getMaxWeight());
            exit(1);
        } else{
            elevator.setCurrentWeight(elevator.getCurrentWeight()+weight);
        }
    }

    // called 3rd
    public void moveElevator(Elevator elevator){
        log.info("Elevator starts moving...");
        elevator.setState(ElevatorState.MOVING);
        if(Direction.UP.equals(elevator.getDirection())){
            // first serve upRequest, then downRequests
            while(!elevator.getUpRequests().isEmpty()){
                int upcomingFloor = elevator.getUpRequests().poll();
                while(elevator.getCurrentFloor() < upcomingFloor){
                    log.info("Elevator Move Up Floor - {}", elevator.getCurrentFloor());
                    elevator.setCurrentFloor(elevator.getCurrentFloor() + 1);
                }
            }
            elevator.setDirection(Direction.DOWN);
            while(!elevator.getDownRequests().isEmpty()){
                int upcomingFloor = elevator.getDownRequests().poll();
                while(elevator.getCurrentFloor() > upcomingFloor){
                    log.info("Elevator Move Down Floor - {}", elevator.getCurrentFloor());
                    elevator.setCurrentFloor(elevator.getCurrentFloor() - 1);
                }
            }
        } else{
            // first serve downRequests, then upRequests
            while(!elevator.getDownRequests().isEmpty()){
                int upcomingFloor = elevator.getDownRequests().poll();
                while(elevator.getCurrentFloor() > upcomingFloor){
                    log.info("Elevator Move Down Floor - {}", elevator.getCurrentFloor());
                    elevator.setCurrentFloor(elevator.getCurrentFloor() - 1);
                }
            }
            elevator.setDirection(Direction.UP);
            while(!elevator.getUpRequests().isEmpty()){
                int upcomingFloor = elevator.getUpRequests().poll();
                while(elevator.getCurrentFloor() < upcomingFloor){
                    log.info("Elevator Move Up Floor - {}", elevator.getCurrentFloor());
                    elevator.setCurrentFloor(elevator.getCurrentFloor() + 1);
                }
            }
        }
        elevator.setState(ElevatorState.IDLE);
    }


}
