package ro.tuc.ds2020.commons;

import java.io.Serializable;
import java.util.Date;
import java.util.UUID;

import static java.lang.String.format;

public class MedicationReport implements Serializable {
    private UUID user;
    private String medicationName;
    private Date intervalStart;
    private Date intervalEnd;
    private boolean taken;

    public MedicationReport(UUID user)
    {
        super();
        this.user = user;
    }

    public MedicationReport(UUID user, String medicationName, Date intervalStart, Date intervalEnd, boolean taken) {
        this.user = user;
        this.medicationName = medicationName;
        this.intervalStart = intervalStart;
        this.intervalEnd = intervalEnd;
        this.taken = taken;
    }

    @Override
    public String toString() {
        return format("Medication '%s' of user '%s' is '%s'",
                this.medicationName,
                this.user.toString(),
                (taken)? new String("taken") : new String("not taken")
                );
    }

    public UUID getUser() {
        return user;
    }

    public void setUser(UUID user) {
        this.user = user;
    }

    public String getMedicationName() {
        return medicationName;
    }

    public void setMedicationName(String medicationName) {
        this.medicationName = medicationName;
    }

    public Date getIntervalStart() {
        return intervalStart;
    }

    public void setIntervalStart(Date intervalStart) {
        this.intervalStart = intervalStart;
    }

    public Date getIntervalEnd() {
        return intervalEnd;
    }

    public void setIntervalEnd(Date intervalEnd) {
        this.intervalEnd = intervalEnd;
    }

    public boolean isTaken() {
        return taken;
    }

    public void setTaken(boolean taken) {
        this.taken = taken;
    }
}
