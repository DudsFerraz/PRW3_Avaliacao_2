package practice_2.DTO;

import jakarta.validation.constraints.NotBlank;

public record VehicleFullDTO(
        String brand,
        String model,
        int year,
        String color) {
}
