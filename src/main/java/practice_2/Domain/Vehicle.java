package practice_2.Domain;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import practice_2.DTO.VehicleCreationDTO;
import practice_2.DTO.VehicleFullDTO;

@Embeddable
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Vehicle {

    private String brand;
    private String model;
    private int vehicleYear;
    private String color;

    public Vehicle(VehicleCreationDTO dto) {
        this.brand = dto.brand();
        this.model = dto.model();
        this.vehicleYear = dto.year();
        this.color = dto.color();
    }

    public VehicleFullDTO toFullDTO() {
        return new VehicleFullDTO(brand, model, vehicleYear, color);
    }
}
