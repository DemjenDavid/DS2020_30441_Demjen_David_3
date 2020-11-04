package ro.tuc.ds2020.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ro.tuc.ds2020.dtos.LoginDTO;
import ro.tuc.ds2020.entities.PatientTreatment;
import ro.tuc.ds2020.entities.User;
import ro.tuc.ds2020.repositories.PatientRepository;
import ro.tuc.ds2020.repositories.UserRepository;

import javax.transaction.Transactional;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class CaregiverService {

    @Autowired
    UserRepository userRepository;

    @Autowired
    PatientRepository patientRepository;

    public List<LoginDTO> getCaregivers() {
        List<User> caregivers = userRepository.findAllByRole(new String("caregiver"));
        return caregivers.stream().map(LoginDTO::new).collect(Collectors.toList());
    }

    @Transactional
    public String deleteCaregiver(UUID id) {
        Optional<User> caregiver = userRepository.findById(id);
        if(caregiver.isPresent()) {
            List<PatientTreatment> patients = patientRepository.findAllByCaregiverId(caregiver.get());
            for (PatientTreatment patient:patients) {
                patient.setCaregiverId(null);
                patientRepository.save(patient);
            }
            userRepository.deleteById(id);
            return new String("Deleted caregiver: " +caregiver.get().getName());
        }
        return new String("Caregiver not found");
    }

    public LoginDTO updateCaregiver(UUID id, LoginDTO caregiverUpdateDTO) {
        if (userRepository.findById(id).isPresent()){

            User currentCaregiver = userRepository.findById(id).get();

            currentCaregiver.update(caregiverUpdateDTO.toEntity());

            User updatedPatient = userRepository.save(currentCaregiver);

            return new LoginDTO(updatedPatient);
        }else{
            return null;
        }
    }
}
