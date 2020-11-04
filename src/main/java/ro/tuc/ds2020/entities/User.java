package ro.tuc.ds2020.entities;


import lombok.*;

import javax.persistence.*;
import java.io.Serializable;
import java.util.Date;
import java.util.UUID;

@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
@Table(name = "user_credential")
public class User implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name="id")
    private UUID id;

    @Column(name = "email")
    private String email;

    @Column(name = "password")
    private String password;

    @Column(name = "role")
    private String role;

    @Column(name = "name")
    private String name;

    @Column(name = "address")
    private String address;

    @Column(name = "gender")
    private String gender;

    @Column(name = "birthDate")
    private Date birthDate;

    public void update(User changes) {
        this.email = changes.getEmail();
        this.password = changes.getPassword();
        this.role = changes.getRole();
        this.name = changes.getName();
        this.address = changes.getAddress();
        this.gender = changes.getGender();
        this.birthDate = changes.getBirthDate();
    }
}
