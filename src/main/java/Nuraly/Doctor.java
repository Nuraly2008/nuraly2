package Nuraly;

import NuralyNew.Person;

public class Doctor extends Person {
    private String specialization;
    private int salary;

    public Doctor(int id, String fullname, String specialization, int salary) {
        super(id, fullname);
        this.specialization = specialization;
        this.salary = salary;

    }

    public String getSpecialization() {
        return specialization;
    }

    public int getSalary() {
        return salary;
    }

    public String setSpecialization() {
        return specialization;
    }

    public int setSalary() {
        return salary;
    }

    public void displayInfo() {

    }
}

