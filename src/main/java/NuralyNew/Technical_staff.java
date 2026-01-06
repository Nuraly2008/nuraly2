package NuralyNew;

public class Technical_staff {
            private int id;
            private String fullname;
            private String specialization;
            private int salary;
            public Technical_staff(int id,String fullname, String specialization, int salary){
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
                return "Technical_staff{id=" + id +", name=" + fullname + ", specialization=" + specialization + ", salary=" + salary + "}";
    }

}
