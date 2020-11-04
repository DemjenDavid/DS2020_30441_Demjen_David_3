package ro.tuc.ds2020.services;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ro.tuc.ds2020.controllers.handlers.exceptions.model.ResourceNotFoundException;
import ro.tuc.ds2020.dtos.LoginDTO;
import ro.tuc.ds2020.dtos.NewUserDTO;
import ro.tuc.ds2020.entities.User;
import ro.tuc.ds2020.repositories.UserRepository;
import ro.tuc.ds2020.services.ssexeptions.InvalidPasswordException;
import ro.tuc.ds2020.services.ssexeptions.UserInexistentException;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class UserService {
    private static final Logger LOGGER = LoggerFactory.getLogger(UserService.class);
    //@Autowired
    private UserRepository userRepository;

    @Autowired
    public UserService(UserRepository userRepository)
    {
        this.userRepository = userRepository;
    }

    public List<NewUserDTO> findUsers()
    {
        List<User> userList = userRepository.findAll();
        return userList.stream().
                map(NewUserDTO::new)
                .collect(Collectors.toList());
    }

    public NewUserDTO findUserById(UUID id)
    {
        Optional<User> prosumerOptional = userRepository.findById(id);
        if(!prosumerOptional.isPresent())
        {
            throw new ResourceNotFoundException(User.class.getSimpleName() + " with id: " + id);
        }

        return new NewUserDTO(prosumerOptional.get());
    }

    public UUID insert(NewUserDTO newUserDTO)
    {
        User user = newUserDTO.toEntity();
        user = userRepository.save(user);
        LOGGER.debug("User with id"+ user.getId() + " was added to DB");
        return user.getId();
    }


    public LoginDTO login(LoginDTO loginDTO) throws UserInexistentException, InvalidPasswordException {
        User user = userRepository.findByEmail(loginDTO.getEmail());
        if(user.getId() == null)
            throw new UserInexistentException();

        if(loginDTO.getPassword().contentEquals(user.getPassword())){
            return new LoginDTO(user);
        }
        throw new InvalidPasswordException();
    }
}
