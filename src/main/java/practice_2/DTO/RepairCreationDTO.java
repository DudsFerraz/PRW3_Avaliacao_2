package practice_2.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import org.springframework.lang.Nullable;

import java.time.LocalDate;

public record RepairCreationDTO(
        @NotNull
        MechanicCreationDTO mechanicCreationDTO,

        @NotNull
        VehicleCreationDTO vehicleCreationDTO,

        @Nullable
        @Pattern(regexp = "^\\d{4}-(0[1-9]|1[0-2])-(0[1-9]|[12][0-9]|3[01])$",
                message = "A data deve ser no formato yyyy-mm-dd")
        String beginDate,

        @Nullable
        @Pattern(regexp = "^\\d{4}-(0[1-9]|1[0-2])-(0[1-9]|[12][0-9]|3[01])$",
                message = "A data deve ser no formato yyyy-mm-dd")
        String endDate

) {
}
