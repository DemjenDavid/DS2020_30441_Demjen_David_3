package ro.tuc.ds2020.services;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ro.tuc.ds2020.dtos.CaregiverDTO;
import ro.tuc.ds2020.dtos.DoctorDTO;
import ro.tuc.ds2020.dtos.PatientDTO;
import ro.tuc.ds2020.entities.UserCredential;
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

    //! so far this method is based on the fact that user table holds
    //patient id as foreign key. I guess this will trigger the PatientRepository to create the
    // new entry in the table. so far Ill use this but ill make it look more transparent.
    //!!!! IF THE DTO OR THE ENTIRY CHANGES THIS WONT WORK
    public UUID insert(PatientDTO patientDTO)
    {
        UserCredential newPatientUser = patientDTO.extractUserCredential();
        //Patient patient = patientDTO.toEntity();
        //patient.setUserCredential(newUser); lets do the same w this
        //newUser.setPatient(patient); will be set in extractUserCredential
        newPatientUser = userRepository.save(newPatientUser);
        //patient = patientRepository.save(patient);
        LOGGER.debug("User with id"+ newPatientUser.getId() + " was added to DB");
        //LOGGER.debug("Patient with id"+ patient.getId() + " was added to DB");
        return newPatientUser.getId();
    }
    public UUID insert(DoctorDTO doctorDTO)
    {
        UserCredential newDoctorUser = doctorDTO.extractUserCredential();
        newDoctorUser = userRepository.save(newDoctorUser);
        LOGGER.debug("User with id"+ newDoctorUser.getId() + " was added to DB");
        return newDoctorUser.getId();
    }
    public UUID insert(CaregiverDTO caregiverDTO)
    {
        UserCredential newCaregiverUser = caregiverDTO.extractUserCredential();
        newCaregiverUser = userRepository.save(newCaregiverUser);
        LOGGER.debug("User with id"+ newCaregiverUser.getId() + " was added to DB");
        return newCaregiverUser.getId();
    }
}
