package practice_2.DTO;

import jakarta.validation.constraints.Pattern;

public record AlterRepairDTO(
        @Pattern(regexp = "^\\d{4}-(0[1-9]|1[0-2])-(0[1-9]|[12][0-9]|3[01])$",
                message = "A data deve ser no formato yyyy-mm-dd")
        String beginDate,

        String mechanicName,

        int mechanicExperienceYears
) {
}
