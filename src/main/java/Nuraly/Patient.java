package Nuraly;
import NuralyNew.Person;
public   class Patient extends Person {
    private String fullname;
    private int age;
    private int id;
    private String diagnosis;

    public Patient(int id,String fullname,int age,String diagnosis) {
        super(id, fullname);
        this.age = age;
        this.diagnosis=diagnosis;
    }

    public String getFullname() {
        return fullname;
    }
    public String getDiagnosis(){
        return diagnosis;
    }

    public int getAge() {
        return age;
    }

    public int getId() {
        return id;
    }

    public String setFullname() {
        return fullname;
    }
    public String setDiagnosis(){
        return diagnosis;
    }

    public int setAge() {
        return age;
    }

    public int setId() {
        return id;
    }
    public void displayInfo() {
        System.out.println("ID: " + id + ", Name: " + fullname + ", Age: " + age + ", Diagnosis: " + diagnosis);
    }
}