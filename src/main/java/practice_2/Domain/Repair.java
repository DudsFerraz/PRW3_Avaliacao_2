package practice_2.Domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import practice_2.DTO.AlterRepairDTO;
import practice_2.DTO.RepairCreationDTO;
import practice_2.DTO.RepairFullDTO;
import practice_2.DTO.RepairResponseDTO;

import java.time.LocalDate;
import java.util.UUID;

@Table(name = "repairs")
@Entity(name = "repair")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class Repair {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Embedded
    private Mechanic mechanic;

    @Embedded
    private Vehicle vehicle;

    private LocalDate beginDate;

    private LocalDate endDate;

    private boolean active;

    public Repair(RepairCreationDTO dto){
        this.mechanic = new Mechanic(dto.mechanicCreationDTO());
        this.vehicle = new Vehicle(dto.vehicleCreationDTO());
        
        this.beginDate = dto.beginDate() != null ? LocalDate.parse(dto.beginDate()) : LocalDate.now();
        this.endDate = dto.endDate() != null ? LocalDate.parse(dto.endDate()) : null;
        this.active = true;
    }

    public RepairResponseDTO toResponseDTO(){
        return new RepairResponseDTO(id, mechanic.getName(), vehicle.getBrand(), vehicle.getModel(), beginDate, endDate);
    }

    public RepairFullDTO toFullDTO(){
        return new RepairFullDTO(id, mechanic.toFullDTO(), vehicle.toFullDTO(), beginDate, endDate, active);
    }

    public void deactivate(){
        this.active = false;
    }

    public void activate(){
        this.active = true;
    }

    public void alterRepair(AlterRepairDTO dto){
        this.beginDate = LocalDate.parse(dto.beginDate());
        this.mechanic.setName(dto.mechanicName());
        this.mechanic.setExperienceYears(dto.mechanicExperienceYears());
    }
}
