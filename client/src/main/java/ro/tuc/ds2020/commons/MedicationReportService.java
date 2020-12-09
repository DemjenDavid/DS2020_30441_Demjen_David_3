package ro.tuc.ds2020.commons;


import java.util.List;
import java.util.UUID;

public interface MedicationReportService {

    List<MedicationReport> getMedicationsForToday(UUID user) throws MedicationException, MedicationException;

    boolean reportMedication(MedicationReport report) throws MedicationException;

}
