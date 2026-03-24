package main.model;

public class Patient {
    public int id;
    public String name;
    public int age;
    public int bedNumber;

    public int heartRate;
    public int oxygen;
    public int bp;

    public int score;

    public Patient(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }
}