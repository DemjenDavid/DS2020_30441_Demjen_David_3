package ro.tuc.ds2020.dtos;

import lombok.*;
import org.springframework.hateoas.RepresentationModel;
import ro.tuc.ds2020.entities.User;

import java.util.Date;
import java.util.UUID;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class LoginDTO extends RepresentationModel<NewUserDTO> {


    private UUID id;
    private String email;
    private String password;
    private String role;
    private String name;
    private String address;
    private String gender;
    private Date birthDate;
    private String errorMessage;

    public LoginDTO(String invalid_request) {
        super();
        this.errorMessage = invalid_request;
    }
    public LoginDTO(User user) {
        this.id = user.getId();
        this.email = user.getEmail();
        this.password = user.getPassword();
        this.role = user.getRole();
        this.name = user.getName();
        this.address = user.getAddress();
        this.gender = user.getGender();
        this.birthDate = user.getBirthDate();
        this.errorMessage = new String("no errors");
    }

    public User toEntity()
    {
        return new User(
                null,
                this.email,
                this.password,
                this.role,
                this.name,
                this.address,
                this.gender,
                this.birthDate
        );
    }

}
