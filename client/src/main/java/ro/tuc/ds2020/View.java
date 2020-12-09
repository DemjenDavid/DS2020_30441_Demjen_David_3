package ro.tuc.ds2020;


import ro.tuc.ds2020.commons.MedicationException;
import ro.tuc.ds2020.commons.MedicationReport;
import ro.tuc.ds2020.commons.MedicationReportService;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

import javax.swing.*;
import javax.swing.Timer;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.List;

@Component
public class View extends JPanel implements ApplicationContextAware {


    private ApplicationContext context;
    UUID user = UUID.fromString(new String("c5428fa6-989b-4147-adca-f637dc91105d"));

    JLabel tijd;
    DateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
    Date currentTime;
    Timer t;
    Calendar now = Calendar.getInstance();

    JPanel medPanel;
    boolean fromButton = true;
    java.util.List<MedicationReport> medicationForToday;
    public View()
    {
        GridBagConstraints c =  new GridBagConstraints();
        this.setLayout(new GridBagLayout());
        tijd = new JLabel(dateFormat.format(now.getTime()));
        tijd.setBounds(100, 100, 125, 125);

        //c.fill = GridBagConstraints.HORIZONTAL;
        c.gridx = 0;
        c.gridy = 0;
        this.add(tijd,c);
        t = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                //Calendar now = Calendar.getInstance();
                now.add(Calendar.SECOND,1);
                tijd.setText(dateFormat.format(now.getTime()));

                if(now.get(Calendar.MINUTE)%5==0)
                {
                    fromButton = false;
                    setupTable();
                }
                if(now.get(Calendar.HOUR_OF_DAY)==0)
                {
                    try {
                        medicationForToday = context.getBean(MedicationReportService.class).getMedicationsForToday(user);
                    } catch (MedicationException err) {
                        err.printStackTrace();
                    }
                    fromButton = false;
                    setupTable();
                }
                //setupTable();
            }
        });
        JButton addButton = new JButton("H+");
        JButton minusButton = new JButton("H-");
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                now.add(Calendar.HOUR_OF_DAY,1);
                try {
                    medicationForToday = context.getBean(MedicationReportService.class).getMedicationsForToday(user);
                } catch (MedicationException err) {
                    err.printStackTrace();
                }
                fromButton = true;
                setupTable();
            }
        });
        minusButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                now.add(Calendar.HOUR_OF_DAY,-1);
                try {
                    medicationForToday = context.getBean(MedicationReportService.class).getMedicationsForToday(user);
                } catch (MedicationException err) {
                    err.printStackTrace();
                }
                fromButton = true;
                setupTable();
            }
        });
        c.gridx = 1;
        this.add(addButton,c);
        c.gridx =2;
        this.add(minusButton,c);
        JButton addButtonMinute = new JButton("M+");
        JButton minusButtonMinute = new JButton("M-");
        addButtonMinute.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                now.add(Calendar.MINUTE,10);
                try {
                    medicationForToday = context.getBean(MedicationReportService.class).getMedicationsForToday(user);
                } catch (MedicationException err) {
                    err.printStackTrace();
                }
                fromButton = false;

                setupTable();
            }
        });
        minusButtonMinute.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                now.add(Calendar.MINUTE,-10);
                try {
                    medicationForToday = context.getBean(MedicationReportService.class).getMedicationsForToday(user);
                } catch (MedicationException err) {
                    err.printStackTrace();
                }
                fromButton = false;

                setupTable();
            }
        });
        c.gridx = 3;
        this.add(addButtonMinute,c);
        c.gridx =4;
        this.add(minusButtonMinute,c);

        //setupTable();
        //this.add(table,c);

        t.start();
    }


public void update()
{

}
public void setupTable()
{

    GridBagConstraints c = new GridBagConstraints();
    c.gridx = 0;
    c.gridy = 0;
    c.fill = GridBagConstraints.HORIZONTAL;
    if(medPanel != null)
        this.remove(medPanel);

    medPanel = new JPanel();
    medPanel.setSize(5,6);
    medPanel.setLayout(new GridBagLayout());
    this.repaint();

    medPanel.repaint();
    List<MedicationReport> toRemove = new ArrayList<>();
    for (MedicationReport report:medicationForToday) {
        if(now.getTime().after(report.getIntervalEnd()))
        {
            if(!fromButton)
            {
                try {
                    context.getBean(MedicationReportService.class).reportMedication(report);
                } catch (MedicationException medicationException) {
                    medicationException.printStackTrace();
                }
            }

            toRemove.add(report);
            continue;
        }



        c.gridx = 0;
        medPanel.add(new JLabel(report.getMedicationName()),c);
        c.gridx = 1;
        c.gridwidth = 3;
        medPanel.add(new JLabel(report.getIntervalStart().toString()),c);
        c.gridx = 4;
        c.gridwidth = 1;
        JButton button = new JButton("Take");
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    report.setTaken(true);
                    context.getBean(MedicationReportService.class).reportMedication(report);
                } catch (MedicationException medicationException) {
                    medicationException.printStackTrace();
                }
                medicationForToday.remove(report);
                setupTable();
            }
        });
        if(!now.getTime().after(report.getIntervalStart()))
        {
            button.setEnabled(false);
        }

        medPanel.add(button,c);
        c.gridy++;

    }

    for (MedicationReport report:
         toRemove) {
        medicationForToday.remove(report);

    }

    c.gridy = 1;
    c.gridx = 0;
    c.gridheight = 5;
    c.gridwidth = 5;

    this.add(medPanel,c);

}




    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        context = applicationContext;
        try {
            medicationForToday = context.getBean(MedicationReportService.class).getMedicationsForToday(user);
        } catch (MedicationException e) {
            e.printStackTrace();
        }
        setupTable();

    }
}
