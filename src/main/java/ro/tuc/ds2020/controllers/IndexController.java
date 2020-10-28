package ro.tuc.ds2020.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;
import ro.tuc.ds2020.dtos.CaregiverDTO;
import ro.tuc.ds2020.dtos.DoctorDTO;
import ro.tuc.ds2020.dtos.PatientDTO;
import ro.tuc.ds2020.services.RegisterService;

import javax.validation.Valid;
import java.util.UUID;


@RestController
@CrossOrigin
public class IndexController {

    private RegisterService registerService;

    @Autowired
    public IndexController(RegisterService registerService)
    {
        this.registerService = registerService;
    }

    @GetMapping(value = "/")
    public ResponseEntity<String> getStatus()
    {
        return new ResponseEntity<>("Medical APP is running...", HttpStatus.OK);
    }

    @PostMapping(value = "/register_patient")
    public ResponseEntity<String> registerPatient(
            @Valid @RequestBody PatientDTO newPatient,
            Errors e
            )
    {
        if(e.hasErrors())
        {
            return new ResponseEntity<>(
                    "Incorrect request: Make sure all needed fields are filled",
                    HttpStatus.BAD_REQUEST);
        }

        UUID patientId =  registerService.insert(newPatient);

        return new ResponseEntity<String>(patientId.toString(),HttpStatus.CREATED);
    }

    @PostMapping(value = "/register_caregiver")
    public ResponseEntity<String> registerCaregiver(
            @Valid @RequestBody CaregiverDTO newCaregiver
    )
    {
        UUID caregiverId =  registerService.insert(newCaregiver);
        return new ResponseEntity<>(caregiverId.toString(),HttpStatus.CREATED);
    }

    @PostMapping(value = "/register_doctor")
    public ResponseEntity<String> registerDoctor(
            @Valid @RequestBody DoctorDTO newDoctor
    )
    {
        UUID doctorId =  registerService.insert(newDoctor);
        return new ResponseEntity<>(doctorId.toString(),HttpStatus.CREATED);
    }


}
