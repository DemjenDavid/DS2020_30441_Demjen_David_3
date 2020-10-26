package ro.tuc.ds2020.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;
import ro.tuc.ds2020.dtos.CaregiverDTO;
import ro.tuc.ds2020.dtos.PatientDTO;

import javax.validation.Valid;


@RestController
@CrossOrigin
public class IndexController {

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
        return new ResponseEntity<>(newPatient.toString(),HttpStatus.OK);
    }

    @PostMapping(value = "/register_caregiver")
    public ResponseEntity<String> registerCaregiver(
            @Valid @RequestBody CaregiverDTO newCaregiver
    )
    {
        return new ResponseEntity<>(newCaregiver.toString(),HttpStatus.OK);
    }


}
