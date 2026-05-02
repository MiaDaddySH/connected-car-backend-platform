package com.junfengtech.connected_car_backend_platform.vehicle;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.junfengtech.connected_car_backend_platform.vehicle.dto.VehicleResponse;
import java.time.OffsetDateTime;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(controllers = VehicleController.class)
class VehicleControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private VehicleService vehicleService;

    @Test
    void createVehicleShouldReturnCreatedResponse() throws Exception {
        UUID id = UUID.fromString("44444444-4444-4444-4444-444444444444");
        VehicleResponse response = new VehicleResponse(
                id,
                "WP0ZZZA99ZS392124",
                "AB1234",
                "Porsche",
                "911",
                VehicleStatus.ACTIVE,
                OffsetDateTime.parse("2026-01-01T10:00:00Z"),
                OffsetDateTime.parse("2026-01-01T10:00:00Z")
        );

        when(vehicleService.createVehicle(any())).thenReturn(response);

        String requestBody = """
                {
                  "vin": "WP0ZZZA99ZS392124",
                  "plateNumber": "AB1234",
                  "manufacturer": "Porsche",
                  "model": "911"
                }
                """;

        mockMvc.perform(post("/api/v1/vehicles")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", "/api/v1/vehicles/" + id))
                .andExpect(jsonPath("$.id").value(id.toString()))
                .andExpect(jsonPath("$.vin").value("WP0ZZZA99ZS392124"));
    }

    @Test
    void getVehicleByIdShouldReturnVehicle() throws Exception {
        UUID id = UUID.fromString("55555555-5555-5555-5555-555555555555");
        VehicleResponse response = new VehicleResponse(
                id,
                "WP0ZZZA99ZS392124",
                "AB1234",
                "Porsche",
                "911",
                VehicleStatus.ACTIVE,
                OffsetDateTime.parse("2026-01-01T10:00:00Z"),
                OffsetDateTime.parse("2026-01-01T10:00:00Z")
        );

        when(vehicleService.getVehicleById(id)).thenReturn(response);

        mockMvc.perform(get("/api/v1/vehicles/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(id.toString()))
                .andExpect(jsonPath("$.manufacturer").value("Porsche"));
    }

    @Test
    void createVehicleShouldReturnBadRequestWhenValidationFails() throws Exception {
        String requestBody = """
                {
                  "vin": "short",
                  "plateNumber": "",
                  "manufacturer": "Porsche",
                  "model": "911"
                }
                """;

        mockMvc.perform(post("/api/v1/vehicles")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400));
    }
}
