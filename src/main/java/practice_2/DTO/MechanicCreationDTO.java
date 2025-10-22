package practice_2.DTO;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record MechanicCreationDTO(
        @NotBlank
        String name,

        int experienceYears
) {
}
