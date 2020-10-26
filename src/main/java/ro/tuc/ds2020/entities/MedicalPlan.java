package ro.tuc.ds2020.entities;

import lombok.*;

import javax.persistence.*;
import java.io.Serializable;
import java.util.List;

@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
@Table(name = "medical_plan")
public class MedicalPlan implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id")
    private Long id;

    @OneToOne
    private Patient patient;


    @ManyToOne()
    private Doctor doctor;


    @ManyToOne()
    private Caregiver caregiver;

    @ManyToMany(fetch = FetchType.EAGER)
    private List<Medication> medications;

    @Column(name = "intake")
    private String intake;

    @Column(name = "period")
    private String period;

}
