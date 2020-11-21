package ro.tuc.ds2020.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ro.tuc.ds2020.dtos.ActivityDTO;
import ro.tuc.ds2020.entities.Activity;
import ro.tuc.ds2020.repositories.ActivityRepository;
import ro.tuc.ds2020.repositories.UserRepository;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class ActivityService {

    @Autowired
    ActivityRepository activityRepository;

    @Autowired
    UserRepository userRepository;

    public ActivityService(UserRepository userRepository,ActivityRepository activityRepository)
    {
        this.activityRepository = activityRepository;
        this.userRepository = userRepository;
    }

    public UUID insert(ActivityDTO activityDTO)
    {
        Activity activity = activityDTO.toEntity();
        if(userRepository.findById(activityDTO.getId()).isPresent())
            activity.setUserId(userRepository.findById(activityDTO.getId()).get());
        activity = activityRepository.save(activity);
        return activity.getId();
    }
    public List<ActivityDTO> getActivitiesOf(UUID id)
    {
        List<Activity> a =activityRepository.findAllByUserId(id);
        return a.stream().map(ActivityDTO::new).collect(Collectors.toList());
    }
    public List<ActivityDTO> getActivities()
    {
        List<Activity> a =activityRepository.findAll();
        return a.stream().map(ActivityDTO::new).collect(Collectors.toList());
    }


}
