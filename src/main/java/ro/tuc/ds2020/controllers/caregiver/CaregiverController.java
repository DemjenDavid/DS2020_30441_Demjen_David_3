package ro.tuc.ds2020.controllers.caregiver;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ro.tuc.ds2020.dtos.LoginDTO;
import ro.tuc.ds2020.dtos.TreatmentDTO;
import ro.tuc.ds2020.services.CaregiverService;
import ro.tuc.ds2020.services.PatientService;

import java.util.List;
import java.util.UUID;

@RestController
@CrossOrigin
@RequestMapping(value = "/caregiver")
public class CaregiverController {

    @Autowired
    PatientService patientService;

    @Autowired
    CaregiverService caregiverService;


    @GetMapping(value = "/caregivers")
    public ResponseEntity<List<LoginDTO>> getCaregivers()
    {
        try {
            List<LoginDTO> caregivers = caregiverService.getCaregivers();
            return new ResponseEntity<>(caregivers, HttpStatus.OK);
        }
        catch (Exception e){
            return new ResponseEntity<>(null,HttpStatus.BAD_REQUEST);
        }
    }

    @PutMapping(value = "/edit/{id}")
    public ResponseEntity<LoginDTO> updateCaregiver(
            @PathVariable(value = "id") UUID id,
            @RequestBody LoginDTO caregiverUpdateDTO
    )
    {
        return new ResponseEntity<>(caregiverService.updateCaregiver(id, caregiverUpdateDTO), HttpStatus.OK);
    }

    @DeleteMapping(value = "/delete/{id}")
    public ResponseEntity<String> deleteCaregiver(
            @PathVariable(value = "id") UUID id
    ){

        return new ResponseEntity<>(caregiverService.deleteCaregiver(id),HttpStatus.OK);
    }

    @GetMapping(value = "/get_patients/{id}")
    public ResponseEntity<List<LoginDTO>> getPatients(@PathVariable("id") UUID caregiverID)
    {
        try {
            List<LoginDTO> patients = patientService.getPatientsOfCaregiver(caregiverID);
            return new ResponseEntity<>(patients,HttpStatus.OK);
        }
        catch (Exception e)
        {
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping(value = "/patient/{id}")
    public ResponseEntity<TreatmentDTO> getPatientsMedicalPlan(
            @PathVariable("id") UUID patientID
    )
    {
        try{
            TreatmentDTO newTreatmentDTO = patientService.findTreatment(patientID);
            return new ResponseEntity<>(
                    newTreatmentDTO, HttpStatus.OK
            );
        }
        catch (Exception e)
        {
            return new ResponseEntity<>(new TreatmentDTO("Invalid patient id"), HttpStatus.BAD_REQUEST);
        }
    }

}
