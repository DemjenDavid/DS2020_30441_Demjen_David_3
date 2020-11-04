package ro.tuc.ds2020.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.Link;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ro.tuc.ds2020.dtos.LoginDTO;
import ro.tuc.ds2020.dtos.NewUserDTO;
import ro.tuc.ds2020.services.UserService;

import javax.validation.Valid;
import java.util.List;
import java.util.UUID;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@RestController
@CrossOrigin
public class UserController {

    private final UserService userService;

    @Autowired
    public UserController(UserService userService)
    {
        this.userService = userService;
    }

    @GetMapping(value = "/users")
    public ResponseEntity<List<NewUserDTO>> getUsers()
    {
        try {
            List<NewUserDTO> dtos = userService.findUsers();
            for (NewUserDTO dto : dtos) {
                Link userLink = linkTo(methodOn(UserController.class)
                        .getUser(dto.getId())).withRel("userDetails");
                dto.add(userLink);
            }
            return new ResponseEntity<>(dtos, HttpStatus.OK);
        }
        catch (Exception e){
            return new ResponseEntity<>(null,HttpStatus.OK);
        }
    }

    @GetMapping(value = "/users/{id}")
    public ResponseEntity<NewUserDTO> getUser(@PathVariable("id") UUID personId) {
        NewUserDTO dto = userService.findUserById(personId);
        return new ResponseEntity<>(dto, HttpStatus.OK);
    }

    @PostMapping(value = "/login")
    public ResponseEntity<LoginDTO> login(
            @Valid @RequestBody LoginDTO loginDTO
    )
    {
        try{
            loginDTO = userService.login(loginDTO);
            return new ResponseEntity<>(loginDTO,HttpStatus.OK);
        }
        catch (Exception e)
        {
            return new ResponseEntity<>(new LoginDTO("Invalid email or password"), HttpStatus.BAD_REQUEST);
        }
//        return new ResponseEntity<>(new LoginDTO("Invalid request"), HttpStatus.BAD_REQUEST);
    }
//
//
//    @PostMapping()
//    public ResponseEntity<UUID> insertProsumer(@Valid @RequestBody NewUserDTO newUserDTO){
//        UUID userId = userService.insert(newUserDTO);
//        return new ResponseEntity<>(userId, HttpStatus.CREATED);
//    }

    //@RequestMapping(value = "/user_credential")

}
