package com.system.elevator.entities;

import com.system.elevator.enums.Direction;
import com.system.elevator.enums.ElevatorState;
import lombok.Data;

import java.util.PriorityQueue;
import java.util.UUID;

@Data
public class Elevator {

    private String elevatorId;
    private int currentFloor;
    private double maxWeight;
    private double currentWeight;
    private ElevatorState state;
    private Direction direction;
    private PriorityQueue<Integer> upRequests;
    private PriorityQueue<Integer> downRequests;

    public Elevator(String elevatorId, int currentFloor, double maxWeight) {
        this.elevatorId = elevatorId;
        this.currentFloor = currentFloor;
        this.maxWeight = maxWeight;
        this.state = ElevatorState.IDLE;
        this.direction = Direction.IDLE;
        this.upRequests = new PriorityQueue<>();        // min-heap
        this.downRequests = new PriorityQueue<>((a, b)->b-a);   // max-heap
    }

}
