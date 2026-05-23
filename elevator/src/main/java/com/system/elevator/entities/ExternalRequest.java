package com.system.elevator.entities;

import com.system.elevator.enums.Direction;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ExternalRequest {
    private int sourceFloor;
    private Direction direction;
}
