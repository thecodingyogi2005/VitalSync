package main.service;

import main.model.Patient;
import java.util.*;

public class HospitalService {

    public List<Patient> patients = new ArrayList<>();
    private int bedCounter = 1;

    public void addPatient() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter name: ");
        String name = sc.nextLine();

        System.out.print("Enter age: ");
        int age = sc.nextInt();
        sc.nextLine(); // fix buffer

        Patient p = new Patient(patients.size() + 1, name, age);

        p.bedNumber = bedCounter++;
        patients.add(p);

        System.out.println("Patient added | Bed No: " + p.bedNumber);
    }
}
