package ro.tuc.ds2020.dtos;

import lombok.*;
import org.springframework.hateoas.RepresentationModel;
import ro.tuc.ds2020.entities.Caregiver;
import ro.tuc.ds2020.entities.MedicalPlan;
import ro.tuc.ds2020.entities.Patient;
import ro.tuc.ds2020.entities.UserCredential;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.util.Date;
import java.util.UUID;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class PatientDTO extends RepresentationModel<PatientDTO> {
    private UUID id;
    @NotNull
    private String name;
    @NotBlank
    private String address;
    @NotEmpty
    private String gender;
    private Date birthDate;
    private String medicalRecord;
    private MedicalPlan medicalPlan;
    private Caregiver caregiver;
    private UserDTO userDTO;
    @NotNull
    private String email;
    @NotNull
    private String password;

    public PatientDTO(Patient patient)
    {
        this.id = patient.getId();
        this.name = patient.getName();
        this.address = patient.getAddress();
        this.gender = patient.getGender();
        this.birthDate = patient.getBirthDate();
        this.medicalRecord = patient.getMedicalRecord();
        this.medicalPlan = new MedicalPlan();
        this.userDTO = new UserDTO(patient.getUserCredential());
        this.caregiver = new Caregiver();
    }

    public PatientDTO(Patient patient, UserCredential userCredential)
    {
        this.id = patient.getId();
        this.name = patient.getName();
        this.address = patient.getAddress();
        this.gender = patient.getGender();
        this.birthDate = patient.getBirthDate();
        this.medicalRecord = patient.getMedicalRecord();
        this.medicalPlan = new MedicalPlan();
        this.userDTO = new UserDTO(userCredential);
        this.caregiver = new Caregiver();
    }

    public Patient toEntity(){
        return new Patient();
    }
}
