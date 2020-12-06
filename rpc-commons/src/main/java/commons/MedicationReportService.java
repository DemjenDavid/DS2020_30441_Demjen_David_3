package commons;

import java.util.List;
import java.util.UUID;

public interface MedicationReportService {

    List<MedicationReport> getMedicationsForToday(UUID user) throws MedicationException;

    boolean reportMedication(MedicationReport report) throws MedicationException;

}
