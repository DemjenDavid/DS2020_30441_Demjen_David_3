package app;


import commons.MedicationException;
import commons.MedicationReport;
import commons.MedicationReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;

import javax.swing.*;
import java.awt.*;
import java.util.UUID;

@SpringBootApplication
public class App extends JFrame {
    private static final long serialVersionUID = 1L;


    private View pane;

    App(View v)
    {
        super();
        pane = v;
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.pack();
        this.setVisible(true);
        this.setSize(500,400);
        pane.setSize(500,400);

        this.add(pane);

    }


    public static void main(String[] args) throws MedicationException {
        SpringApplicationBuilder springApplicationBuilder = new SpringApplicationBuilder(App.class);
        springApplicationBuilder.run(args);
        //MedicationReportService service = springApplicationBuilder.run(args).getBean(MedicationReportService.class);

        /*System.out.println(
                service.getMedicationsForToday(UUID.fromString(new String("c5428fa6-989b-4147-adca-f637dc91105d")))
                //service.reportMedication(null)
        );*/
    }
}
