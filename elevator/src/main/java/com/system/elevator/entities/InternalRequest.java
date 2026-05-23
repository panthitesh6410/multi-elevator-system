package com.system.elevator.entities;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class InternalRequest {
    private int destinationFloor;
}
