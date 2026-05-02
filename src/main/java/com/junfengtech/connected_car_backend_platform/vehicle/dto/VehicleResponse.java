package com.junfengtech.connected_car_backend_platform.vehicle.dto;

import com.junfengtech.connected_car_backend_platform.vehicle.VehicleStatus;
import java.time.OffsetDateTime;
import java.util.UUID;

public record VehicleResponse(
        UUID id,
        String vin,
        String plateNumber,
        String manufacturer,
        String model,
        VehicleStatus status,
        OffsetDateTime createdAt,
        OffsetDateTime updatedAt
) {
}
