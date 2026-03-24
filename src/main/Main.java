package main;


import main.service.*;
import main.model.Patient;

import java.util.concurrent.*;

public class Main {

    public static void main(String[] args) {

        LoginService login = new LoginService();

        if (!login.login()) return;

        HospitalService hospital = new HospitalService();

    
        hospital.addPatient();
        hospital.addPatient();

        MonitorService monitor = new MonitorService();
        TriageService triage = new TriageService();

        ScheduledExecutorService scheduler =
            Executors.newScheduledThreadPool(1);

        scheduler.scheduleAtFixedRate(() -> {

            for (Patient p : hospital.patients) {
                monitor.updateVitals(p);
            }

            triage.update(hospital.patients);
            triage.showCritical();

        }, 0, 1, TimeUnit.HOURS);
    }
}
