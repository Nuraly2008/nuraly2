package NuralyNew;

public class Student_interns{
    private int id;
    private String fullname;
    private String specialization;
    private int salary;
    public Student_interns(int id,String fullname, String specialization, int salary){
        this.id=id;
        this.fullname=fullname;
        this.specialization=specialization;
        this.salary=salary;
    }
    public int getID(){
        return id;
    }
    public String getFulname(){
        return fullname;
    }
    public String getSpecialization(){
        return specialization;
    }
    public int getSalary(){
        return salary;
    }
    public int setID(){
        return id;
    }
    public String setFulname(){
        return fullname;
    }
    public String setSpecialization(){
        return specialization;
    }
    public int setSalary(){
        return salary;
    }

    @Override
    public String toString() {
        return "Student_interns { " +
                "id=" + id +
                ", fullname='" + fullname + '\'' +
                ", specialization='" + specialization + '\'' +
                ", salary=" + salary +
                " }";
    }

}


