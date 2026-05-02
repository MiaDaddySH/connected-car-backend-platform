package com.junfengtech.connected_car_backend_platform.vehicle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.junfengtech.connected_car_backend_platform.common.exception.ConflictException;
import com.junfengtech.connected_car_backend_platform.common.exception.ResourceNotFoundException;
import com.junfengtech.connected_car_backend_platform.vehicle.dto.CreateVehicleRequest;
import com.junfengtech.connected_car_backend_platform.vehicle.dto.VehicleResponse;
import java.lang.reflect.Field;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class VehicleServiceTest {

    @Mock
    private VehicleRepository vehicleRepository;

    @InjectMocks
    private VehicleService vehicleService;

    @Test
    void createVehicleShouldNormalizeInputAndPersist() {
        CreateVehicleRequest request = new CreateVehicleRequest(
                "wp0zzza99zs392124",
                "ab 1234",
                "Porsche",
                "911"
        );

        when(vehicleRepository.existsByVin("WP0ZZZA99ZS392124")).thenReturn(false);
        when(vehicleRepository.save(any(Vehicle.class))).thenAnswer(invocation -> {
            Vehicle vehicle = invocation.getArgument(0, Vehicle.class);
            setField(vehicle, "id", UUID.fromString("11111111-1111-1111-1111-111111111111"));
            setField(vehicle, "createdAt", OffsetDateTime.parse("2026-01-01T10:00:00Z"));
            setField(vehicle, "updatedAt", OffsetDateTime.parse("2026-01-01T10:00:00Z"));
            return vehicle;
        });

        VehicleResponse response = vehicleService.createVehicle(request);

        assertEquals("WP0ZZZA99ZS392124", response.vin());
        assertEquals("AB 1234", response.plateNumber());
        assertEquals("Porsche", response.manufacturer());
        assertEquals("911", response.model());
        assertEquals(VehicleStatus.ACTIVE, response.status());
        verify(vehicleRepository).existsByVin("WP0ZZZA99ZS392124");
        verify(vehicleRepository).save(any(Vehicle.class));
    }

    @Test
    void createVehicleShouldThrowConflictWhenVinAlreadyExists() {
        CreateVehicleRequest request = new CreateVehicleRequest(
                "WP0ZZZA99ZS392124",
                "AB1234",
                "Porsche",
                "911"
        );

        when(vehicleRepository.existsByVin("WP0ZZZA99ZS392124")).thenReturn(true);

        assertThrows(ConflictException.class, () -> vehicleService.createVehicle(request));
        verify(vehicleRepository, never()).save(any(Vehicle.class));
    }

    @Test
    void getVehicleByIdShouldThrowNotFoundWhenMissing() {
        UUID id = UUID.fromString("22222222-2222-2222-2222-222222222222");
        when(vehicleRepository.findById(id)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> vehicleService.getVehicleById(id));
    }

    @Test
    void getAllVehiclesShouldReturnMappedResults() {
        Vehicle vehicle = new Vehicle(
                "WP0ZZZA99ZS392124",
                "AB1234",
                "Porsche",
                "911",
                VehicleStatus.ACTIVE
        );
        setField(vehicle, "id", UUID.fromString("33333333-3333-3333-3333-333333333333"));
        setField(vehicle, "createdAt", OffsetDateTime.parse("2026-01-01T10:00:00Z"));
        setField(vehicle, "updatedAt", OffsetDateTime.parse("2026-01-01T10:00:00Z"));

        when(vehicleRepository.findAll()).thenReturn(List.of(vehicle));

        List<VehicleResponse> responses = vehicleService.getAllVehicles();

        assertEquals(1, responses.size());
        assertEquals("WP0ZZZA99ZS392124", responses.get(0).vin());
    }

    private void setField(Object target, String fieldName, Object value) {
        try {
            Field field = target.getClass().getDeclaredField(fieldName);
            field.setAccessible(true);
            field.set(target, value);
        } catch (ReflectiveOperationException exception) {
            throw new IllegalStateException("Failed to set test field: " + fieldName, exception);
        }
    }
}
