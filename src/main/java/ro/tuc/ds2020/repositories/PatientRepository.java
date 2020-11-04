package ro.tuc.ds2020.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ro.tuc.ds2020.entities.Medication;
import ro.tuc.ds2020.entities.PatientTreatment;
import ro.tuc.ds2020.entities.User;

import java.util.List;
import java.util.UUID;

@Repository
public interface PatientRepository extends JpaRepository<PatientTreatment, UUID> {

    PatientTreatment findByUserCredentialId(User user);
    List<PatientTreatment> getAllByCaregiverId_Id(UUID id);
    public void deleteByUserCredentialId(User u);
    List<PatientTreatment> findAllByCaregiverId(User caregiver);
    List<PatientTreatment> findAllByMedicationsContaining(Medication med);

}
