package practice_2.DTO;

import jakarta.validation.constraints.*;

public record VehicleCreationDTO(
        @NotBlank
        String brand,
        @NotBlank
        String model,
        @NotNull
        @Min(1885)
        @Max(2030)
        int year,

        String color) {
}
