package com.junfengtech.connected_car_backend_platform.vehicle.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateVehicleRequest(
        @NotBlank(message = "vin is required")
        @Size(min = 17, max = 17, message = "vin must be exactly 17 characters")
        String vin,

        @NotBlank(message = "plateNumber is required")
        @Size(max = 20, message = "plateNumber must be at most 20 characters")
        String plateNumber,

        @NotBlank(message = "manufacturer is required")
        @Size(max = 100, message = "manufacturer must be at most 100 characters")
        String manufacturer,

        @NotBlank(message = "model is required")
        @Size(max = 100, message = "model must be at most 100 characters")
        String model
) {
}
