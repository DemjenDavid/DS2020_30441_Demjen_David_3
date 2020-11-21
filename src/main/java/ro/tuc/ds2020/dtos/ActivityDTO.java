package ro.tuc.ds2020.dtos;

import lombok.*;
import org.springframework.hateoas.RepresentationModel;
import ro.tuc.ds2020.entities.Activity;

import java.util.Date;
import java.util.UUID;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class ActivityDTO extends RepresentationModel<ActivityDTO> {
    private UUID id;
    private Date startDate;
    private Date endDate;
    private String activity;

    public ActivityDTO(Activity a)
    {
        this.id = a.getUserId().getId();
        this.startDate =a.getStartDate();
        this.endDate = a.getEndDate();
        this.activity = a.getActivity();
    }

    public Activity toEntity() {
        return new Activity(
            null,
                this.activity,
                this.startDate,
                this.endDate,
                null
        );
    }
}
