package ro.tuc.ds2020.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ro.tuc.ds2020.entities.User;
import ro.tuc.ds2020.repositories.UserRepository;

import java.util.Optional;
import java.util.UUID;

@Service
public class FilteringService {

    @Autowired
    UserRepository userRepository;

    public boolean checkRights(UUID id,String role)
    {
        Optional<User> user = userRepository.findById(id);
        if(user.isPresent())
        {
            if(user.get().getRole().equals(role))
                return true;
        }
        return false;
    }
}
