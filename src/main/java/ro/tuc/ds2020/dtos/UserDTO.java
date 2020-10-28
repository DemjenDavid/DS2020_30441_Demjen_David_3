package ro.tuc.ds2020.dtos;

import lombok.*;
import org.springframework.hateoas.RepresentationModel;
import ro.tuc.ds2020.entities.UserCredential;

import java.util.UUID;


@Builder
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UserDTO extends RepresentationModel<UserDTO> {
    private UUID id;
    private String email;
    private String password;
    private String role;

    public UserDTO(UserCredential userCredential){
        this.id = userCredential.getId();
        this.email = userCredential.getEmail();
        this.password = userCredential.getPassword();
        this.role = userCredential.getRole();
    }

    public UserCredential toEntity()
    {
        return new UserCredential(
                this.id,
                this.email,
                this.password,
                this.role,
                null, null, null
        );
    }

}
