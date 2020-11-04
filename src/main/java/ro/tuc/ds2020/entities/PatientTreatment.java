package ro.tuc.ds2020.entities;

import lombok.*;

import javax.persistence.*;
import java.io.Serializable;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
@Table(name ="patient_treatment")
public class PatientTreatment implements Serializable{


    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    @OneToOne
    @JoinColumn(name = "user_credential_id")
    private User userCredentialId;

    @Column(name = "medical_record")
    private String medicalRecord;

    @Column(name="medical_plan_created")
    private boolean medicalPlan;

    @OneToOne
    @JoinColumn(name = "doctor_id")
    private User doctorId;

    @OneToOne
    @JoinColumn(name = "caregiver_id")
    private User caregiverId;

    @Column(name = "period")
    private String period;


    @ManyToMany(fetch = FetchType.EAGER , cascade = CascadeType.ALL)
    private List<Medication> medications;


    public void update(PatientTreatment treatment) {
        this.medicalRecord = treatment.getMedicalRecord();
        this.medicalPlan = true; //kinda stupid
//        this.doctorId = treatment.getDoctorId();
        this.period = treatment.getPeriod();
        this.doctorId = treatment.getDoctorId();
        this.caregiverId = treatment.getCaregiverId();
    }

    public void removeMedication(Medication medication) {
        System.out.println(this.medications);
        this.medications = this.medications.stream().filter(med -> !med.getName().contentEquals(medication.getName()))
                .collect(Collectors.toList());
        System.out.println(this.medications);
    }

    public boolean getMedicalPlanBool(){
        return this.medicalPlan;
    }
}
