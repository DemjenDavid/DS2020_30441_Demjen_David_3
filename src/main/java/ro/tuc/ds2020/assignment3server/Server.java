package ro.tuc.ds2020.assignment3server;

import ro.tuc.ds2020.commons.MedicationReportService;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.remoting.httpinvoker.HttpInvokerServiceExporter;
import ro.tuc.ds2020.repositories.MedicationReportRepository;
import ro.tuc.ds2020.services.PatientService;

@Configuration
@ComponentScan
@EnableAutoConfiguration
public class Server implements ApplicationContextAware {

    @Autowired
    private ApplicationContext ctx;

    @Bean(name = "/report")
    HttpInvokerServiceExporter accountService() {
        HttpInvokerServiceExporter exporter = new HttpInvokerServiceExporter();
        exporter.setService( new MedicationServiceImpl(ctx.getBean(PatientService.class),ctx.getBean(MedicationReportRepository.class)) );
        exporter.setServiceInterface(MedicationReportService.class);

        return exporter;
    }


    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        ctx = applicationContext;
    }
}