package practice_2.DTO;

import java.time.LocalDate;

public record RepairResponseDTO(
        Long id,
        String mechanicName,
        String vechicleBrand,
        String vehicleModel,
        LocalDate beginDate,
        LocalDate endDate
) {
}
