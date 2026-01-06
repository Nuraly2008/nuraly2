package Nuraly;

import java.util.Scanner;
import NuralyNew.Student_interns;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // ================= HOSPITAL №1 =================
        System.out.println("=== Hospital №1 ===");

        Hospital[] hospitals = {
                new Hospital("President Administration Hospital", "E 495 St, Astana", 172708090)
        };

        Doctor[] doctors = {
                new Doctor(1, "Dr. Almaz", "Pediatrics", 300000),
                new Doctor(2, "Dr. Bekzhan", "Cardiology", 450000),
                new Doctor(3, "Dr. Raushan", "Dermatologist", 343000),
                new Doctor(4, "Dr. Aslan", "Neurosurgeon", 463000),
                new Doctor(5, "Dr. Abai", "Arrhythmiologist", 213000)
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

        System.out.println("\nPatients:");
        for (Patient p : patients) {
            p.displayInfo();
        }

        System.out.println("\nDoctors:");
        for (Doctor d : doctors) {
            d.displayInfo();
        }

        int count = 0;
        for (Patient p : patients) {
            if (p.getAge() > 20) count++;
        }
        System.out.println("\nPatients older than 20: " + count);

        Patient youngest = patients[0];
        Patient oldest = patients[0];

        for (Patient p : patients) {
            if (p.getAge() < youngest.getAge()) youngest = p;
            if (p.getAge() > oldest.getAge()) oldest = p;
        }

        System.out.println("Youngest patient: " + youngest.getFullname());
        System.out.println("Oldest patient: " + oldest.getFullname());

        Doctor minSalaryDoctor = doctors[0];
        Doctor maxSalaryDoctor = doctors[0];
        double sumSalary = 0;

        for (Doctor d : doctors) {
            sumSalary += d.getSalary();
            if (d.getSalary() < minSalaryDoctor.getSalary()) minSalaryDoctor = d;
            if (d.getSalary() > maxSalaryDoctor.getSalary()) maxSalaryDoctor = d;
        }

        System.out.println("\nDoctor with MIN salary:");
        minSalaryDoctor.displayInfo();

        System.out.println("Doctor with MAX salary:");
        maxSalaryDoctor.displayInfo();

        System.out.println("Average salary: " + (sumSalary / doctors.length));

        // ================= HOSPITAL №2 =================
        System.out.println("\n=== Hospital №2 ===");

        Doctor[] doctors2 = {
                new Doctor(6, "Dr. Irina", "Neurology", 450000),
                new Doctor(7, "Dr. Alma", "Hematologist", 320000),
                new Doctor(8, "Dr. Aida", "Genetic", 280000),
                new Doctor(9, "Dr. Dinara", "Obstetrician", 670000),
                new Doctor(10, "Dr. Azamat", "Emergency doctor", 345000)
        };

        Patient[] patients2 = {
                new Patient(6, "Alikhan Kenzhebayev", 18, "Seasonal allergic rhinitis"),
                new Patient(7, "Zarina Omarova", 32, "Type 2 diabetes"),
                new Patient(8, "Askar Dauletov", 41, "Lower back pain"),
                new Patient(9, "Ainur Serikova", 26, "Urinary tract infection"),
                new Patient(10, "Timur Yerzhanov", 22, "Vitamin D deficiency")
        };

        Hospital[] hospitals2 = {
                new Hospital("Gorodskaya Bol'nitsa 1", "Manas St 22, Astana", 172548782)
        };

        for (Hospital h : hospitals2) {
            h.displayInfo();
        }

        System.out.println("\nPatients:");
        for (Patient p : patients2) {
            p.displayInfo();
        }
        System.out.println("\nDoctors:");
        for (Doctor d : doctors2) {
            d.displayInfo();
        }

        int count2 = 0;
        for (Patient p : patients2) {
            if (p.getAge() > 20) count2++;
        }
        System.out.println("\nPatients older than 20: " + count2);

        Patient youngest1 = patients2[0];
        Patient oldest1 = patients2[0];

        for (Patient p : patients2) {
            if (p.getAge() < youngest1.getAge()) youngest1 = p;
            if (p.getAge() > oldest1.getAge()) oldest1 = p;
        }

        System.out.println("Youngest patient: " + youngest1.getFullname());
        System.out.println("Oldest patient: " + oldest1.getFullname());

        Doctor minSalaryDoctor2 = doctors2[0];
        Doctor maxSalaryDoctor2 = doctors2[0];
        double sumSalary2 = 0;

        for (Doctor d : doctors2) {
            sumSalary2 += d.getSalary();
            if (d.getSalary() < minSalaryDoctor2.getSalary()) minSalaryDoctor2 = d;
            if (d.getSalary() > maxSalaryDoctor2.getSalary()) maxSalaryDoctor2 = d;
        }

        System.out.println("\nDoctor with MIN salary:");
        minSalaryDoctor2.displayInfo();

        System.out.println("Doctor with MAX salary:");
        maxSalaryDoctor2.displayInfo();

        System.out.println("Average salary: " + (sumSalary2 / doctors2.length));

        // ================= STUDENT INTERNS =================
        System.out.println("\n=== STUDENT INTERNS ===");

        Student_interns[] interns = {
                new Student_interns(101, "Aruzhan Tolegen", "Java Developer", 180000),
                new Student_interns(102, "Dias Mukhamed", "Frontend Developer", 165000),
                new Student_interns(103, "Madina Serik", "Data Analyst", 175000),
                new Student_interns(104, "Nurlan Zhaksylyk", "Mobile Developer", 160000),
                new Student_interns(105, "Alina Kairat", "QA Engineer", 170000)
        };

        for (Student_interns s : interns) {
            System.out.println(s);
        }

        scanner.close();
    }
}







