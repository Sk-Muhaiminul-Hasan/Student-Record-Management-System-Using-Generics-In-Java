package org.example;

public class Student {
    private String id;
    private String name;
    private double gpa;
    private String gender;

    public Student(String id, String name, double gpa, String gender) {
        this.id = id;
        this.name = name;
        this.gpa = gpa;
        this.gender = gender;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public double getGpa() { return gpa; }
    public String getGender() { return gender; }
    public void setId(String id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setGpa(double gpa) { this.gpa = gpa; }
    public void setGender(String gender) { this.gender = gender; }

    @Override
    public String toString() {
        return String.format("[%s] %s | GPA : %.2f | %s", id, name, gpa, gender);
    }
}
