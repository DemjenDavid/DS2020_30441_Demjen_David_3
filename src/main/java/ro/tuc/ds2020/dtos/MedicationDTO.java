package ro.tuc.ds2020.dtos;

import lombok.*;
import org.springframework.hateoas.RepresentationModel;
import ro.tuc.ds2020.entities.Medication;

import java.util.UUID;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class MedicationDTO extends RepresentationModel<MedicationDTO> {

    private UUID id;
    private String name;
    private String sideEffects;
    private String dosage;

    public MedicationDTO(Medication medication)
    {
        this.id = medication.getId();
        this.name = medication.getName();
        this.sideEffects = medication.getSideEffects();
        this.dosage = medication.getDosage();
    }

    public Medication toEntity() {
            return new Medication(
              this.id,
              this.name,
              this.sideEffects,
              this.dosage
            );
    }
}
