package practice_2.Domain;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import practice_2.DTO.MechanicCreationDTO;
import practice_2.DTO.MechanicFullDTO;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Mechanic {

    private String name;
    private int experienceYears;

    public Mechanic(MechanicCreationDTO dto){
        this.name = dto.name();
        this.experienceYears = dto.experienceYears();
    }

    public MechanicFullDTO toFullDTO(){
        return new MechanicFullDTO(this.name, this.experienceYears);
    }
}
