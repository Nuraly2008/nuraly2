package Nuraly;
public class Doctor {
    private int id;
    private String fullname;
    private String specialization;
    private int salary;

    public Doctor(int id, String fullname, String specialization,int salary) {
        this.id = id;
        this.fullname = fullname;
        this.specialization = specialization;
        this.salary = salary;
    }

    public String getFullname() {
        return fullname;
    }

    public int getId() {
        return id;
    }

    public String getSpecialization() {
        return specialization;
    }
    public int getSalary(){
        return salary;
    }

    public int setId() {
        return id;
    }

    public String setSpecialization() {
        return specialization;
    }

    public String setFullname() {
        return fullname;
    }
    public int setSalary(){
        return salary;
    }
    public void displayInfo() {
        System.out.println("ID: " + id + ", Name: " + fullname + ", Specialization: " + specialization+",salary:"+salary);
    }
}

