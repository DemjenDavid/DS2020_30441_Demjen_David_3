package ro.tuc.ds2020.dtos;

import lombok.*;
import org.springframework.hateoas.RepresentationModel;
import ro.tuc.ds2020.entities.Doctor;
import ro.tuc.ds2020.entities.UserCredential;

import java.util.Date;
import java.util.UUID;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class DoctorDTO extends RepresentationModel<DoctorDTO> {

    //Profile data
    private UUID id;
    private String name;
    private String address;
    private Date birthDate;

    //Credential data
    private String email;
    private String password;

    private UserDTO userDTO;

    public DoctorDTO(Doctor doctor)
    {
        this.id = doctor.getId();
        this.name = doctor.getName();
        this.address = doctor.getAddress();
        this.birthDate = doctor.getBirthDate();
        this.userDTO = new UserDTO(doctor.getUserCredential());
        this.email = doctor.getUserCredential().getEmail(); //we'll see if this works
        this.password = doctor.getUserCredential().getPassword();
    }

    public Doctor toEntity()
    {
        return new Doctor(
                this.id,
                this.name,
                this.address,
                this.birthDate,
                (this.userDTO == null)? new UserCredential() : this.userDTO.toEntity() //pay attention to this line
        );
    }

    public UserCredential extractUserCredential()
    {
        UserCredential userCredential = new UserCredential(
                this.id,
                this.email,
                this.password,
                "doctor",
                this.toEntity(), null, null

        );

        userCredential.getDoctor().setUserCredential(userCredential);

        return userCredential;
    }


}
