package ro.tuc.ds2020.dtos;

import lombok.*;
import org.springframework.hateoas.RepresentationModel;
import ro.tuc.ds2020.entities.Caregiver;
import ro.tuc.ds2020.entities.UserCredential;

import java.util.ArrayList;
import java.util.Date;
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
public class CaregiverDTO extends RepresentationModel<CaregiverDTO>{
    //Profile data
    private UUID id;
    private String name;
    private String address;
    private String gender;
    private Date birthDate;
    private List<PatientDTO> patients;

    //Credential data
    private String email;
    private String password;

    private UserDTO userDTO;

    public CaregiverDTO(Caregiver caregiver)
    {
        this.id = caregiver.getId();
        this.name = caregiver.getName();
        this.address = caregiver.getAddress();
        this.gender = caregiver.getGender();
        this.birthDate = caregiver.getBirthDate();
        patients = new ArrayList<>();
        caregiver.getPatients().forEach(patient -> patients.add(new PatientDTO(patient)));

        this.userDTO = new UserDTO(caregiver.getUserCredential());
        this.email = caregiver.getUserCredential().getEmail(); //we'll see if this works
        this.password = caregiver.getUserCredential().getPassword();

    }

    public CaregiverDTO(Caregiver caregiver, UserCredential user)
    {
        this.id = caregiver.getId();
        this.name = caregiver.getName();
        this.address = caregiver.getAddress();
        this.gender = caregiver.getGender();
        this.birthDate = caregiver.getBirthDate();
        patients = new ArrayList<>();
        caregiver.getPatients().forEach(patient -> patients.add(new PatientDTO(patient)));

        this.userDTO = new UserDTO(user);
        this.email = user.getEmail();
        this.password = user.getPassword();
    }

    public Caregiver toEntity()
    {
        return new Caregiver(
          this.id,
          this.name,
          this.address,
          this.gender,
          this.birthDate,
          (this.patients == null) ? new ArrayList<>() :
          this.patients.stream()
                .map(PatientDTO::toEntity)
                .collect(Collectors.toList()),
          (this.userDTO == null)? new UserCredential() : this.userDTO.toEntity()
        );
    }

    public UserCredential extractUserCredential() {

        UserCredential userCredential = new UserCredential(
                this.id,
                this.email,
                this.password,
                "caregiver",
                null, null, this.toEntity()
        );

        userCredential.getCaregiver().setUserCredential(userCredential);

        return userCredential;
    }


}
