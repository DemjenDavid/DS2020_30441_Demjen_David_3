package ro.tuc.ds2020.controllers.patient;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ro.tuc.ds2020.dtos.LoginDTO;
import ro.tuc.ds2020.dtos.TreatmentDTO;
import ro.tuc.ds2020.services.FilteringService;
import ro.tuc.ds2020.services.PatientService;

import java.util.List;
import java.util.UUID;

@RestController
@CrossOrigin
@RequestMapping(value = "/patient")
public class PatientController {

    PatientService patientService;
    FilteringService filteringService;

    @Autowired
    public PatientController(PatientService patientService, FilteringService filteringService)
    {
        this.patientService = patientService;
        this.filteringService = filteringService;
    }

    @GetMapping(value = "/medplan/{id}")
    public ResponseEntity<TreatmentDTO> getPatientMedicalPlan(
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
            return new ResponseEntity<>(new TreatmentDTO("Invalid user id"), HttpStatus.BAD_REQUEST);
        }
    }

    @PutMapping(value = "/medplan/{id}")
    public ResponseEntity<TreatmentDTO> updateMedicalPlan(
            @PathVariable(value = "id") UUID id,
            @RequestBody TreatmentDTO treatmentUpdateDTO
    )
    {
        return new ResponseEntity<>(patientService.updateMedicalPlan(id, treatmentUpdateDTO), HttpStatus.OK);
    }

    @GetMapping(value = "/patients/{id}")
    public ResponseEntity<List<LoginDTO>> getPatients(
            @PathVariable(value = "id") UUID id
    )
    {
    //Filtering
        if(filteringService.checkRights(id,new String("doctor"))||filteringService.checkRights(id,new String("caregiver"))){
        try {
            List<LoginDTO> patients = patientService.getPatients();
            return new ResponseEntity<>(patients, HttpStatus.OK);
        }
        catch (Exception e){
            return new ResponseEntity<>(null,HttpStatus.BAD_REQUEST);
        }
        }
        else
            return new ResponseEntity<>(null,HttpStatus.BAD_REQUEST);
    }

    @PutMapping(value = "/edit/{id}")
    public ResponseEntity<LoginDTO> updatePatient(
            @PathVariable(value = "id") UUID id,
            @RequestBody LoginDTO patientUpdateDTO
    )
    {
        return new ResponseEntity<>(patientService.updatePatient(id, patientUpdateDTO), HttpStatus.OK);
    }

    @DeleteMapping(value = "/delete/{id}")
    public ResponseEntity<String> deletePatient(
            @PathVariable(value = "id") UUID id
    ){

        return new ResponseEntity<>(patientService.deletePatient(id),HttpStatus.OK);
    }
}
