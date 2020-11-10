package ro.tuc.ds2020.services;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ro.tuc.ds2020.dtos.LoginDTO;
import ro.tuc.ds2020.dtos.MedicationDTO;
import ro.tuc.ds2020.dtos.TreatmentDTO;
import ro.tuc.ds2020.entities.Medication;
import ro.tuc.ds2020.entities.PatientTreatment;
import ro.tuc.ds2020.entities.User;
import ro.tuc.ds2020.repositories.MedicationRepository;
import ro.tuc.ds2020.repositories.PatientRepository;
import ro.tuc.ds2020.repositories.UserRepository;
import ro.tuc.ds2020.services.ssexeptions.UserInexistentException;

import javax.transaction.Transactional;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class PatientService {

    private static final Logger LOGGER = LoggerFactory.getLogger(UserService.class);
    //@Autowired
    private PatientRepository patientRepository;
    private UserRepository userRepository;
    private MedicationRepository medicationRepository;

    @Autowired
    public PatientService(PatientRepository patientRepository, UserRepository userRepository, MedicationRepository medicationRepository)
    {
        this.patientRepository = patientRepository;
        this.userRepository = userRepository;
        this.medicationRepository = medicationRepository;
    }


    public TreatmentDTO findTreatment(UUID patientID) throws UserInexistentException {
        Optional<User> user = userRepository.findById(patientID);
        if(!user.isPresent())
            throw new UserInexistentException();
        PatientTreatment newTreatment = patientRepository.findByUserCredentialId(user.get());
        return new TreatmentDTO(newTreatment);
    }

    public List<LoginDTO> getPatientsOfCaregiver(UUID caregiverID) {
        List<PatientTreatment> patients = patientRepository.getAllByCaregiverId_Id(caregiverID);
        return patients.stream().map(PatientTreatment::getUserCredentialId).map(LoginDTO::new).collect(Collectors.toList());
    }


    public List<LoginDTO> getPatients() {
        List<User> patients = userRepository.findAllByRole(new String("patient"));
        return patients.stream().map(LoginDTO::new).collect(Collectors.toList());
    }

    public LoginDTO updatePatient(UUID id, LoginDTO patientUpdateDTO) {
        if (userRepository.findById(id).isPresent()){
            User currentPatient = userRepository.findById(id).get();

            currentPatient.update(patientUpdateDTO.toEntity());

            User updatedPatient = userRepository.save(currentPatient);

            return new LoginDTO(updatedPatient);
        }else{
            return null;
        }
    }

    @Transactional
    public String deletePatient(UUID id) {
        Optional<User> patient = userRepository.findById(id);
        if(patient.isPresent()) {
            patientRepository.deleteByUserCredentialId(patient.get());
            userRepository.deleteById(id);
            return new String("Deleted patient: " +patient.get().getName());
        }
        return new String("Patient not found");
    }

    public TreatmentDTO updateMedicalPlan(UUID id, TreatmentDTO treatmentUpdateDTO) {

        if (userRepository.findById(id).isPresent()){
            User patient = userRepository.findById(id).get();
            if(!patient.getRole().contentEquals("patient"))
                return null;
            PatientTreatment treatment = patientRepository.findByUserCredentialId(patient);
            //User doctor = userRepository.findById()
            treatment.update(treatmentUpdateDTO.toEntity());
            List<Medication> meds = treatmentUpdateDTO.getMedications().stream().map(MedicationDTO::getId).map(medicationRepository::findById)
                    .filter(Optional::isPresent).map(Optional::get).collect(Collectors.toList());
            treatment.getMedications().clear();
            for(Medication med: meds){
                treatment.getMedications().add(med);
            }
            Optional<User> doctor, caregiver;
            doctor = userRepository.findById(treatmentUpdateDTO.getDoctorId());
            caregiver = userRepository.findById(treatmentUpdateDTO.getCaregiverId());

            if(doctor.isPresent())
                treatment.setDoctorId(doctor.get());
            if(caregiver.isPresent())
                treatment.setCaregiverId(caregiver.get());

            PatientTreatment updatedTreatment = patientRepository.save(treatment);

            return new TreatmentDTO(updatedTreatment);

        }else{
            return null;
        }

    }
}
