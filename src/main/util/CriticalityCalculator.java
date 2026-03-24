package main.util;
import main.model.Patient;

public class CriticalityCalculator {

    public static void calculate(Patient p) {

        int score = 0;

        if (p.oxygen < 90) score += 50;
        if (p.heartRate > 110) score += 30;
        if (p.bp > 140) score += 20;

        p.score = score;
    }
}