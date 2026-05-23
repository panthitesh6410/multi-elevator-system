package com.system.elevator.services;

import com.system.elevator.entities.Elevator;
import com.system.elevator.entities.ExternalRequest;
import com.system.elevator.exceptions.ElevatorNotFoundException;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public interface IElevatorSelectionStrategy {
    Elevator selectElevator(List<Elevator> elevatorList, ExternalRequest request) throws ElevatorNotFoundException;
}
