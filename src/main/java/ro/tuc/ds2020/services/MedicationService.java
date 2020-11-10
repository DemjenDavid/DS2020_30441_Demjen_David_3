package ro.tuc.ds2020.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ro.tuc.ds2020.dtos.MedicationDTO;
import ro.tuc.ds2020.entities.Medication;
import ro.tuc.ds2020.entities.PatientTreatment;
import ro.tuc.ds2020.repositories.MedicationRepository;
import ro.tuc.ds2020.repositories.PatientRepository;

import javax.transaction.Transactional;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class MedicationService {

    @Autowired
    MedicationRepository medicationRepository;

    @Autowired
    PatientRepository patientRepository;

    public List<MedicationDTO> getAllMedications() throws Exception{
        List<Medication> meds = medicationRepository.findAll();
        return meds.stream().map(MedicationDTO::new).collect(Collectors.toList());
    }

    public UUID addNewMedication(MedicationDTO medicationDTO) throws Exception{
        Medication med = medicationRepository.save(medicationDTO.toEntity());
        return med.getId();
    }

    public MedicationDTO updateMedication(UUID id, MedicationDTO medicationUpdateDTO) {
        if (medicationRepository.findById(id).isPresent()){
            Medication medication = medicationRepository.findById(id).get();

            medication.update(medicationUpdateDTO.toEntity());

            Medication updatedMedication = medicationRepository.save(medication);

            return new MedicationDTO(updatedMedication);

        }else{
            return null;
        }
    }

    @Transactional
    public String deleteMedication(UUID id) {
        Optional<Medication> medication = medicationRepository.findById(id);
        if(medication.isPresent()) {
            List<PatientTreatment> treatments = patientRepository.findAllByMedicationsContaining(medication.get());
            for(PatientTreatment treatment: treatments)
            {
                treatment.removeMedication(medication.get());
                patientRepository.save(treatment);
            }
            medicationRepository.deleteById(id);
            return new String("Deleted medication: " +medication.get().getName());
        }
        return new String("Medication not found");
    }


    public MedicationDTO getMedication(UUID id) {
        Optional<Medication> med = medicationRepository.findById(id);
        if(med.isPresent())
            return new MedicationDTO(med.get());

        return new MedicationDTO();
    }
}
