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
@Table
public class MedicationReport implements Serializable {

    @Column(name="patient")
    private UUID patientId;

    @Column(name="medication_name")
    private String medicationName;

    @Column(name="interval_start")
    private Date intervalStart;

    @Column(name="interval_end")
    private Date intervalEnd;
    @Column(name="taken")
    private boolean taken;

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name="id")
    private UUID id;


}
