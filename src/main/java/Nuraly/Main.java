package Nuraly;
import java.util.Scanner;
public class Main {
    static void main(String[] args) {


        Scanner scanner = new Scanner(System.in);
        System.out.println("Hospital of №1");
        Hospital[] hospitals = {
                new Hospital("President Administration Hospital", "E 495 St, Astana 010000, Kazakhstan", 172708090)
        };
        Doctor[] doctors = {
                new Doctor(1, "Dr. Almaz", "Pediatrics",300000),
                new Doctor(2, "Dr. Bekzhan", "Cardiology",4500000),
                new Doctor(3, "Dr. Raushan", "Dermatologist",343000),
                new Doctor(4, "Dr. Aslan", "Neurosurgeon",4630000),
                new Doctor(5, "Dr. Abai", "Arhythmiologist",2131313122)
        };
        Patient[] patients = {
                new Patient(1, "Aruzhan Nurgalieva", 19, "Acute bronchitis"),
                new Patient(2, "Dias Saparov", 24, "Gastritis"),
                new Patient(3, "Aigerim Tulegenova", 21, "Iron deficiency anemia"),
                new Patient(4, "Nurlan Beketov", 35, "Hypertension"),
                new Patient(5, "Madina Zhaksylykova", 28, "Migraine")
        };
        for (Hospital h : hospitals) {
            h.displayInfo();
        }
        System.out.println("Patients:");
        for (Patient p : patients) {
            p.displayInfo();
        }
        System.out.println("Doctors:");
        for (Doctor d : doctors) {
            d.displayInfo();
        }
        int count = 0;

        for (Patient p : patients) {
            if (p.getAge() > 20) {
                count++;
            }
        }
        System.out.println("Patients older than 20: " + count);
        Patient youngest = patients[0];
        Patient oldest = patients[0];

        for (Patient p : patients) {
            if (p.getAge() < youngest.getAge()) {
                youngest = p;
            }
            if (p.getAge() > oldest.getAge()) {
                oldest = p;
            }
        }

        System.out.println("Youngest patient: " + youngest.getFullname());
        System.out.println("Oldest patient: " + oldest.getFullname());
        Doctor minSalaryDoctor = doctors[0];
        Doctor maxSalaryDoctor = doctors[0];
        double sumSalary = 0;

        for (Doctor d : doctors) {
            sumSalary += d.getSalary();

            if (d.getSalary() < minSalaryDoctor.getSalary()) {
                minSalaryDoctor = d;
            }

            if (d.getSalary() > maxSalaryDoctor.getSalary()) {
                maxSalaryDoctor = d;
            }
        }

        double averageSalary = sumSalary / doctors.length;
        System.out.println("Doctor with MIN salary:");
        minSalaryDoctor.displayInfo();

        System.out.println("Doctor with MAX salary:");
        maxSalaryDoctor.displayInfo();

        System.out.println("Average salary: " + averageSalary);
        scanner.close();
        Scanner scanner2 = new Scanner(System.in);
        System.out.println("Hospital of №2");
        Doctor[] doctors2 = {
                new Doctor(6, "Dr. Irina", "Neurology",450000),
                new Doctor(7, "Dr. Alma", "Hematologist",320000),
                new Doctor(8, "Dr. Aida", "Genetic",280000),
                new Doctor(9, "Dr. Dinara", "Obstetrician",670000),
                new Doctor(10, "Dr. Azamat", "Emergency doctor",345000)
        };
        Patient[] patients2 = {
                new Patient(6, "Alikhan Kenzhebayev", 18, "Seasonal allergic rhinitis"),
                new Patient(7, "Zarina Omarova", 32, "Type 2 diabetes"),
                new Patient(8, "Askar Dauletov", 41, "Lower back pain"),
                new Patient(9, "Ainur Serikova", 26, "Urinary tract infection"),
                new Patient(10, "Timur Yerzhanov", 22, "Vitamin D deficiency")
        };
        Hospital[] hospitals2 = {
                new Hospital("Gorodskaya Bol'nitsa 1", "Manas St 22, Astana 010000, Kazakhstan", 172548782)
        };
        for (Hospital h : hospitals2) {
            h.displayInfo();
        }
        System.out.println("Patients:");
        for (Patient p : patients2) {
            p.displayInfo();
        }
        System.out.println("Doctors:");
        for (Doctor d : doctors2) {
            d.displayInfo();
        }
        for (Patient p : patients2) {
            if (p.getAge() > 20) {
                count++;
            }
        }
        System.out.println("Patients older than 20: " + count);
        Patient youngest1 = patients[0];
        Patient oldest1 = patients[0];

        for (Patient p : patients2) {
            if (p.getAge() < youngest1.getAge()) {
                youngest1 = p;
            }
            if (p.getAge() > oldest1.getAge()) {
                oldest1 = p;
            }
        }

        System.out.println("Youngest patient: " + youngest1.getFullname());
        System.out.println("Oldest patient: " + oldest1.getFullname());
        Doctor minSalaryDoctor2 = doctors[0];
        Doctor maxSalaryDoctor2 = doctors[0];
        double sumSalary2 = 0;

        for (Doctor d : doctors2) {
            sumSalary2 += d.getSalary();

            if (d.getSalary() < minSalaryDoctor2.getSalary()) {
                minSalaryDoctor2= d;
            }

            if (d.getSalary() > maxSalaryDoctor2.getSalary()) {
                maxSalaryDoctor2 = d;
            }
        }

        double averageSalary2 = sumSalary2 / doctors.length;
        System.out.println("Doctor with MIN salary:");
        minSalaryDoctor2.displayInfo();

        System.out.println("Doctor with MAX salary:");
        maxSalaryDoctor2.displayInfo();

        System.out.println("Average salary: " + averageSalary2);
        scanner.close();

    }


}

