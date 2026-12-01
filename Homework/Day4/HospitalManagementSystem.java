//Create Person with name and age. 
// Derive Doctor with specialization and consultation fee, and Patient with disease and assigned doctor. 
// Initialize using constructors, override display() and show complete details.

package Homework.Day4;
public class HospitalManagementSystem {
    public static void main(String[] args) {
        Doctor doctor = new Doctor("Asha Patel", 45, "Cardiology", 150.00);
        Patient patient = new Patient("Ravi Kumar", 32, "Hypertension", doctor);

        doctor.display();
        System.out.println();
        patient.display();
    }
}

class Person {
    private final String name;
    private final int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Doctor extends Person {
    private final String specialization;
    private final double consultationFee;

    public Doctor(String name, int age, String specialization, double consultationFee) {
        super(name, age);
        this.specialization = specialization;
        this.consultationFee = consultationFee;
    }

    public String getSpecialization() {
        return specialization;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    @Override
    public void display() {
        System.out.println("Doctor Details");
        super.display();
        System.out.println("Specialization: " + specialization);
        System.out.printf("Consultation fee: $%.2f%n", consultationFee);
    }
}

class Patient extends Person {
    private final String disease;
    private final Doctor assignedDoctor;

    public Patient(String name, int age, String disease, Doctor assignedDoctor) {
        super(name, age);
        this.disease = disease;
        this.assignedDoctor = assignedDoctor;
    }

    @Override
    public void display() {
        System.out.println("Patient Details");
        super.display();
        System.out.println("Disease: " + disease);
        System.out.println("Assigned doctor: " + assignedDoctor.getName());
        System.out.println("Doctor age: " + assignedDoctor.getAge());
        System.out.println("Doctor specialization: " + assignedDoctor.getSpecialization());
        System.out.printf("Doctor consultation fee: $%.2f%n", assignedDoctor.getConsultationFee());
    }
}
