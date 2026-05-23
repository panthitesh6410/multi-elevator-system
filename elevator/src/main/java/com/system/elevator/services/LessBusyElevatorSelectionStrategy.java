package com.system.elevator.services;

import com.system.elevator.entities.Elevator;
import com.system.elevator.entities.ExternalRequest;
import com.system.elevator.enums.ElevatorState;
import com.system.elevator.exceptions.ElevatorNotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class LessBusyElevatorSelectionStrategy implements IElevatorSelectionStrategy {

    @Override
    public Elevator selectElevator(List<Elevator> elevatorList, ExternalRequest request) throws ElevatorNotFoundException{
        if(elevatorList.isEmpty()){
            throw new ElevatorNotFoundException("No Elevator found!");
        }
        Elevator selectedElevator = null;
        int minRequestsToServe = Integer.MAX_VALUE;
        for(Elevator elevator : elevatorList){
            if(ElevatorState.UNDER_MAINTENANCE.equals(elevator.getState())){
                continue;
            }
            int totalRequestsToServe = elevator.getUpRequests().size() + elevator.getDownRequests().size();
            if(totalRequestsToServe <= minRequestsToServe){
                minRequestsToServe = totalRequestsToServe;
                selectedElevator = elevator;
            }
        }
        log.info("Elevator Selected to serve: {}", selectedElevator.getElevatorId());
        return selectedElevator;
    }

}
