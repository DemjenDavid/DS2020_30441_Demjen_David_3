package ro.tuc.ds2020.controllers.medication;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ro.tuc.ds2020.dtos.MedicationDTO;
import ro.tuc.ds2020.services.MedicationService;

import javax.validation.Valid;
import java.util.List;
import java.util.UUID;

@RestController
@CrossOrigin
@RequestMapping(name = "/medication")
public class MedicationController {

    @Autowired
    MedicationService medicationService;


    @GetMapping(value = "/get_medications" )
    public ResponseEntity<List<MedicationDTO>> getMedications() /// later ID could be used to check if user is allowed to do it
    {
        try{
            List<MedicationDTO> medications = medicationService.getAllMedications();
            return new ResponseEntity<>(medications,HttpStatus.OK);
        }
        catch (Exception e)
        {
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping(value = "/medication/{id}")
    public ResponseEntity<MedicationDTO> getMedications(@PathVariable("id") UUID id) /// later ID could be used to check if user is allowed to do it
    {
        try{
            MedicationDTO medication = medicationService.getMedication(id);
            return new ResponseEntity<>(medication,HttpStatus.OK);
        }
        catch (Exception e)
        {
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
    }
    @PostMapping(value = "/medication")
    public ResponseEntity<UUID> addMedication(
            @Valid @RequestBody MedicationDTO med
            )
    {
        try{
            UUID medication = medicationService.addNewMedication(med);
            return new ResponseEntity<>(medication,HttpStatus.OK);
        }
        catch (Exception e)
        {
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
    }
    @PutMapping(value = "/medication/edit/{id}")
    public ResponseEntity<MedicationDTO> updateMedication(
            @PathVariable(value = "id") UUID id,
            @RequestBody MedicationDTO medicationUpdateDTO
    )
    {
        return new ResponseEntity<>(medicationService.updateMedication(id, medicationUpdateDTO), HttpStatus.OK);
    }

    @DeleteMapping(value = "/medication/delete/{id}")
    public ResponseEntity<String> deleteMedication(
            @PathVariable(value = "id") UUID id
    ){

        return new ResponseEntity<>(medicationService.deleteMedication(id),HttpStatus.OK);
    }



}
