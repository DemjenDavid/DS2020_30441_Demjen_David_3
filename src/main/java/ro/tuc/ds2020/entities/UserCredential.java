package ro.tuc.ds2020.entities;


import lombok.*;

import javax.persistence.*;
import java.io.Serializable;
import java.util.UUID;

@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class UserCredential implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name="id")
    private UUID id;

    @Column(name = "email", nullable = false)
    private String email;

    @Column(name = "password", nullable = false)
    private String password;

    @Column(name = "role", nullable = false)
    private String role;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "doctor_id", referencedColumnName = "id")
    private Doctor doctor = null;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "patient_id", referencedColumnName = "id")
    private Patient patient = null;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "caregiver_id", referencedColumnName = "id")
    private Caregiver caregiver = null;

    //Szoval ilyen esetben, bar minket class-nak van fieldje "ami a masikra mutat"
    //mikor insertelunk az adatbazisba, a Subtable (i.e. Patient) -nek nincs olyan oszlopa
    // ami a Supertable (UserCredential) -ra mutatna
    // Lehetseges lenne megcsinalni forditva, es kivenni a Subtable Class-jabol a
    // Supertable Class-jat? -nem - nezd meg Luki megoldasat

}
