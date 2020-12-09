package ro.tuc.ds2020;


import ro.tuc.ds2020.commons.MedicationReportService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.remoting.httpinvoker.HttpInvokerProxyFactoryBean;


@Configuration
public class Client {
    @Bean
    public HttpInvokerProxyFactoryBean invoker() {
        HttpInvokerProxyFactoryBean invoker = new HttpInvokerProxyFactoryBean();
        invoker.setServiceUrl("https://ds-2020-demjen-david-1-backend.herokuapp.com/report");
        invoker.setServiceInterface(MedicationReportService.class);
        return invoker;
    }

}
