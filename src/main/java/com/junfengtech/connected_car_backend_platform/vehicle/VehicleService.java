package com.junfengtech.connected_car_backend_platform.vehicle;

import com.junfengtech.connected_car_backend_platform.common.exception.ConflictException;
import com.junfengtech.connected_car_backend_platform.common.exception.ResourceNotFoundException;
import com.junfengtech.connected_car_backend_platform.vehicle.dto.CreateVehicleRequest;
import com.junfengtech.connected_car_backend_platform.vehicle.dto.VehicleResponse;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class VehicleService {

    private final VehicleRepository vehicleRepository;

    public VehicleService(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    @Transactional
    public VehicleResponse createVehicle(CreateVehicleRequest request) {
        String normalizedVin = normalizeVin(request.vin());
        if (vehicleRepository.existsByVin(normalizedVin)) {
            throw new ConflictException("Vehicle vin already exists: " + normalizedVin);
        }

        Vehicle vehicle = new Vehicle(
                normalizedVin,
                normalizePlateNumber(request.plateNumber()),
                request.manufacturer().trim(),
                request.model().trim(),
                VehicleStatus.ACTIVE
        );

        return toResponse(vehicleRepository.save(vehicle));
    }

    @Transactional(readOnly = true)
    public VehicleResponse getVehicleById(UUID id) {
        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicle not found: " + id));

        return toResponse(vehicle);
    }

    @Transactional(readOnly = true)
    public List<VehicleResponse> getAllVehicles() {
        return vehicleRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private VehicleResponse toResponse(Vehicle vehicle) {
        return new VehicleResponse(
                vehicle.getId(),
                vehicle.getVin(),
                vehicle.getPlateNumber(),
                vehicle.getManufacturer(),
                vehicle.getModel(),
                vehicle.getStatus(),
                vehicle.getCreatedAt(),
                vehicle.getUpdatedAt()
        );
    }

    private String normalizeVin(String vin) {
        return vin.trim().toUpperCase(Locale.ROOT);
    }

    private String normalizePlateNumber(String plateNumber) {
        return plateNumber.trim().toUpperCase(Locale.ROOT);
    }
}
