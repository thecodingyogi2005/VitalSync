package main.service;

import main.model.Patient;
import java.util.*;

public class TriageService {

    private PriorityQueue<Patient> pq =
        new PriorityQueue<>((a, b) -> b.score - a.score);

    public void update(List<Patient> patients) {
        pq.clear();
        pq.addAll(patients);
    }

    public void showCritical() {
        if (!pq.isEmpty()) {
            Patient p = pq.peek();

            System.out.println("\n🚨 CRITICAL PATIENT:");
            System.out.println("Name: " + p.name);
            System.out.println("Bed: " + p.bedNumber);
            System.out.println("Score: " + p.score);
        }
    }
}