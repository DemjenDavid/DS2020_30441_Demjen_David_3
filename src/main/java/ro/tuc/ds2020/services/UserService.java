package ro.tuc.ds2020.services;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ro.tuc.ds2020.controllers.handlers.exceptions.model.ResourceNotFoundException;
import ro.tuc.ds2020.dtos.UserDTO;
import ro.tuc.ds2020.entities.UserCredential;
import ro.tuc.ds2020.repositories.UserRepository;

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

    public List<UserDTO> findUsers()
    {
        List<UserCredential> userCredentialList = userRepository.findAll();
        return userCredentialList.stream().
                map(UserDTO::new)
                .collect(Collectors.toList());
    }

    public UserDTO findUserById(UUID id)
    {
        Optional<UserCredential> prosumerOptional = userRepository.findById(id);
        if(!prosumerOptional.isPresent())
        {
            throw new ResourceNotFoundException(UserCredential.class.getSimpleName() + " with id: " + id);
        }

        return new UserDTO(prosumerOptional.get());
    }

    public UUID insert(UserDTO userDTO)
    {
        UserCredential userCredential = userDTO.toEntity();
        userCredential = userRepository.save(userCredential);
        LOGGER.debug("User with id"+ userCredential.getId() + " was added to DB");
        return userCredential.getId();
    }


}
