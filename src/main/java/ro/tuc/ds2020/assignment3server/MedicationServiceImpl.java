package ro.tuc.ds2020.assignment3server;

import ro.tuc.ds2020.commons.MedicationException;
import ro.tuc.ds2020.commons.MedicationReport;
import ro.tuc.ds2020.commons.MedicationReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import ro.tuc.ds2020.dtos.MedicationDTO;
import ro.tuc.ds2020.dtos.TreatmentDTO;
import ro.tuc.ds2020.repositories.MedicationReportRepository;
import ro.tuc.ds2020.services.PatientService;
import ro.tuc.ds2020.services.ssexeptions.UserInexistentException;

import java.util.*;

@Controller
public class MedicationServiceImpl implements MedicationReportService {

    @Autowired
    PatientService patientService;

    @Autowired
    MedicationReportRepository medicationReportRepository;

    @Autowired
    public MedicationServiceImpl(PatientService patientService, MedicationReportRepository medicationReportRepository)
    {
        this.medicationReportRepository = medicationReportRepository;
        this.patientService = patientService;
    }

    @Override
    public List<MedicationReport> getMedicationsForToday(UUID user) throws MedicationException {
        TreatmentDTO treatment;
        try {
            treatment = patientService.findTreatment(user);
        } catch (UserInexistentException e) {
            e.printStackTrace();
            throw new MedicationException(new String("User nonexistent"));
        }
        if(!treatment.isMedicalPlan())
            throw new MedicationException(new String("No treatment set yet"));

        int nr = Integer.parseInt(treatment.getPeriod());

        List<MedicationReport> forToday =  new ArrayList<>();
        for(int i = 0 ; i < nr ; i++)
        {
            int time = 8 + i*(16/nr);
            Calendar cal = Calendar.getInstance();
            cal.set(Calendar.HOUR_OF_DAY, time);
            cal.set(Calendar.MINUTE, 0);
            cal.set(Calendar.SECOND, 0);
            Date date = cal.getTime();
            cal.set(Calendar.MINUTE, 30);
            Date dateEnd = cal.getTime();
            for (MedicationDTO m: treatment.getMedications() ){
                forToday.add(new MedicationReport(
                        user,
                        m.getName(),
                        date,
                        dateEnd,
                        false
                ));
            }
        }
        System.out.println(forToday);
        return forToday;
    }

    @Override
    public boolean reportMedication(MedicationReport medicationReport) throws MedicationException {
        ro.tuc.ds2020.entities.MedicationReport mrEntry = new ro.tuc.ds2020.entities.MedicationReport(
          medicationReport.getUser(),
          medicationReport.getMedicationName(),
          medicationReport.getIntervalStart(),
          medicationReport.getIntervalEnd(),
          medicationReport.isTaken(),
                null
        );

        medicationReportRepository.save(mrEntry);
        System.out.println(medicationReport);
        return true;
    }
}
