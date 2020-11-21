package ro.tuc.ds2020.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import ro.tuc.ds2020.dtos.ActivityDTO;
import ro.tuc.ds2020.services.ActivityService;

import java.util.List;
import java.util.UUID;

@RestController
@CrossOrigin
public class ActivityController {
    @Autowired
    ActivityService activityService;

    @GetMapping(value = "/activities/{id}")
    public ResponseEntity<List<ActivityDTO>> getActivitiesOf(
            @PathVariable("id") UUID id
    )
    {
        return new ResponseEntity<List<ActivityDTO>>(
                activityService.getActivitiesOf(id), HttpStatus.OK);
    }
    @GetMapping(value = "/activities")
    public ResponseEntity<List<ActivityDTO>> getActivities(
            @PathVariable("id") UUID id
    )
    {
        return new ResponseEntity<List<ActivityDTO>>(
                activityService.getActivities(), HttpStatus.OK);
    }



}
