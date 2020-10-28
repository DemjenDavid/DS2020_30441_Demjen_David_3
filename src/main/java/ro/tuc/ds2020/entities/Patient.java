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
@Table(name ="patient")
public class Patient implements Serializable{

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

    @Column(name = "medical_record", nullable = true)
    private String medicalRecord;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "medical_plan_id", referencedColumnName = "id")
    private MedicalPlan medicalPlan;

    @ManyToOne
    private Caregiver caregiver;

    @OneToOne(mappedBy = "patient")
    private UserCredential userCredential;

}
