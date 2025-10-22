package practice_2.DTO;

import org.springframework.cglib.core.Local;

import java.time.LocalDate;

public record RepairFullDTO(
        Long id,
        MechanicFullDTO mechanic,
        VehicleFullDTO vehicle,
        LocalDate beginDate,
        LocalDate endDate,
        boolean active
) {
}
