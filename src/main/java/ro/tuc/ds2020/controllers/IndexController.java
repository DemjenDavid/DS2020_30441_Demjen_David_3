package ro.tuc.ds2020.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;
import ro.tuc.ds2020.dtos.NewUserDTO;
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

    @PostMapping(value = "/register_user")
    public ResponseEntity<String> registerUser(
            @Valid @RequestBody NewUserDTO newUserDTO,
            Errors e
            )
    {
        if(e.hasErrors())
        {
            return new ResponseEntity<>(
                    "Incorrect request: Make sure all needed fields are filled",
                    HttpStatus.BAD_REQUEST);
        }

        UUID userId =  registerService.insert(newUserDTO);

        return new ResponseEntity<String>(userId.toString(),HttpStatus.CREATED);
    }

}
