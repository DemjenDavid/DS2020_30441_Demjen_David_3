package ro.tuc.ds2020.dtos;

import lombok.*;
import org.springframework.hateoas.RepresentationModel;
import ro.tuc.ds2020.entities.PatientTreatment;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class TreatmentDTO extends RepresentationModel<TreatmentDTO> {
    private UUID id;
    private UUID userCredentialId;
    private String medicalRecord;
    private boolean medicalPlan;
    private UUID doctorId;
    private UUID caregiverId;
    private String period;
    private List<MedicationDTO> medications = new ArrayList<>();
    private String errorMessage;

    public TreatmentDTO(String errorMessage)
    {
        this.errorMessage = errorMessage;
    }
    public TreatmentDTO(PatientTreatment patientTreatment)
    {
        this.id = patientTreatment.getId();
        this.userCredentialId =(patientTreatment.getUserCredentialId() != null) ? patientTreatment.getUserCredentialId().getId():null;
        this.medicalRecord = patientTreatment.getMedicalRecord();
        this.doctorId = (patientTreatment.getDoctorId() != null) ? patientTreatment.getDoctorId().getId():null;
        this.caregiverId = ( patientTreatment.getCaregiverId() != null) ? patientTreatment.getCaregiverId().getId(): null;
        this.period = patientTreatment.getPeriod();
        this.medications = patientTreatment.getMedications().stream().map(MedicationDTO::new).collect(Collectors.toList());
        this.errorMessage = new String("no errors");
        this.medicalPlan = patientTreatment.getMedicalPlanBool();

    }

    public PatientTreatment toEntity() {


        return new PatientTreatment(
                null,
                null,
                this.medicalRecord,
                this.medicalPlan,
                null,
                null,
                this.period,
                new ArrayList<>()
        );
    }
}
