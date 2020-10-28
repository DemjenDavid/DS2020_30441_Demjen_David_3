package ro.tuc.ds2020.entities;

import lombok.*;
import org.hibernate.annotations.LazyCollection;
import org.hibernate.annotations.LazyCollectionOption;

import javax.persistence.*;
import java.io.Serializable;
import java.util.Date;
import java.util.List;
import java.util.UUID;

@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class Caregiver implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id")
    private UUID id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "address", nullable = false)
    private String address;

    @Column(name = "gender", nullable = false)
    private String gender;

    @Column(name = "birthDate", nullable = true)
    private Date birthDate;

    @OneToMany(mappedBy = "caregiver")
    @LazyCollection(LazyCollectionOption.FALSE)
    private List<Patient> patients;


    @OneToOne(mappedBy = "caregiver")
    private UserCredential userCredential;

}
