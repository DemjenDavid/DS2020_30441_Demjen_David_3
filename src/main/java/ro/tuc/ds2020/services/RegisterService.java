package ro.tuc.ds2020.services;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ro.tuc.ds2020.dtos.NewUserDTO;
import ro.tuc.ds2020.entities.PatientTreatment;
import ro.tuc.ds2020.entities.User;
import ro.tuc.ds2020.repositories.PatientRepository;
import ro.tuc.ds2020.repositories.UserRepository;

import java.util.UUID;

@Service
public class RegisterService {

    private static final Logger LOGGER = LoggerFactory.getLogger(UserService.class);
    private UserRepository userRepository;
    private PatientRepository patientRepository;

    @Autowired
    public RegisterService(UserRepository userRepository, PatientRepository patientRepository)
    {
        this.userRepository = userRepository;
        this.patientRepository = patientRepository;
    }

    public UUID insert(NewUserDTO newUserDTO)
    {
        User newUser = newUserDTO.toEntity();
        newUser = userRepository.save(newUser);
        LOGGER.debug("User with id"+ newUser.getId() + " was added to DB");

        if(newUserDTO.getRole().contentEquals("patient"))
        {
            PatientTreatment newPatientTreatment = new PatientTreatment();
            newPatientTreatment.setUserCredentialId(newUser);
            newPatientTreatment.setMedicalPlan(false);
            patientRepository.save(newPatientTreatment);
            LOGGER.debug("PatientTreatment with id"+ newPatientTreatment.getId() + " was added to DB");
        }

        return newUser.getId();
    }
}
