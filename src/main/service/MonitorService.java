package main.service;

import main.model.Patient;
import main.util.CriticalityCalculator;

import java.util.Random;

public class MonitorService {

    private Random rand = new Random();

    public void updateVitals(Patient p) {
        p.heartRate = 60 + rand.nextInt(60);
        p.oxygen = 85 + rand.nextInt(15);
        p.bp = 90 + rand.nextInt(60);

        CriticalityCalculator.calculate(p);
    }
}
