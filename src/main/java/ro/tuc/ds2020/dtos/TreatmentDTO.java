package ro.tuc.ds2020.dtos;

import lombok.*;
import org.springframework.hateoas.RepresentationModel;
import ro.tuc.ds2020.entities.Medication;
import ro.tuc.ds2020.entities.PatientTreatment;
import ro.tuc.ds2020.entities.User;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class TreatmentDTO extends RepresentationModel<TreatmentDTO> {
    private UUID id;
    private User userCredentialId;
    private String medicalRecord;
    private boolean medicalPlan;
    private User doctorId;
    private User caregiverId;
    private String period;
    private List<Medication> medications = new ArrayList<Medication>();
    private String errorMessage;

    public TreatmentDTO(String errorMessage)
    {
        this.errorMessage = errorMessage;
    }
    public TreatmentDTO(PatientTreatment patientTreatment)
    {
        this.id = patientTreatment.getId();
        this.userCredentialId = patientTreatment.getUserCredentialId();
        this.medicalRecord = patientTreatment.getMedicalRecord();
        this.doctorId = patientTreatment.getDoctorId();
        this.caregiverId = patientTreatment.getCaregiverId();
        this.period = patientTreatment.getPeriod();
        this.medications = patientTreatment.getMedications();
        this.errorMessage = new String("no errors");
        this.medicalPlan = patientTreatment.getMedicalPlanBool();

    }

    public PatientTreatment toEntity() {
        return new PatientTreatment(
                null,
                this.userCredentialId,
                this.medicalRecord,
                this.medicalPlan,
                this.doctorId,
                this.caregiverId,
                this.period,
                this.medications
        );
    }
}
