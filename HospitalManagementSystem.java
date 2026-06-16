import java.util.*;

// This is the Patient Class.
class Patient {
    int id;
    String name;
    int age;
    String disease;

    Patient(int id, String name, int age, String disease) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.disease = disease;
    }

    // Function to display patient details.
    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Disease: " + disease);
        System.out.println("----------------------");
    }
}

// This is the Doctor Class
class Doctor {
    int id;
    String name;
    String specialization;

    Doctor(int id, String name, String specialization) {
        this.id = id;
        this.name = name;
        this.specialization = specialization;
    }

    // Function to display doctor details.
    void display() {
        System.out.println("Doctor ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Specialization: " + specialization);
        System.out.println("----------------------");
    }
}

// This is the Emergency Patient Class
class EmergencyPatient implements Comparable<EmergencyPatient> {
    String name;
    int priority;

    EmergencyPatient(String name, int priority) {
        this.name = name;
        this.priority = priority;
    }

    @Override
    public int compareTo(EmergencyPatient other) {
        return this.priority - other.priority;
    }
}

public class HospitalManagementSystem {

    static Scanner sc = new Scanner(System.in);

    // Thes are the DSA Structures
    static ArrayList<Patient> patients = new ArrayList<>();
    static ArrayList<Doctor> doctors = new ArrayList<>();

    static Queue<String> appointments = new LinkedList<>();

    static PriorityQueue<EmergencyPatient> emergencyQueue =
            new PriorityQueue<>();

    static HashMap<String, String> loginData = new HashMap<>();

    // Funtion for adding  Patient
    static void addPatient() {
        System.out.print("Enter Patient ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Disease: ");
        String disease = sc.nextLine();

        Patient p = new Patient(id, name, age, disease);
        patients.add(p);

        System.out.println("Patient Added Successfully!");
    }

    // View Patients
    static void viewPatients() {
        if (patients.isEmpty()) {
            System.out.println("No Patients Found!");
            return;
        }

        for (Patient p : patients) {
            p.display();
        }
    }

    // Search Patient
    static void searchPatient() {
        System.out.print("Enter Patient ID to Search: ");
        int id = sc.nextInt();

        boolean found = false;

        for (Patient p : patients) {
            if (p.id == id) {
                p.display();
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Patient Not Found!");
        }
    }

    // Add Doctor
    static void addDoctor() {
        System.out.print("Enter Doctor ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Doctor Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Specialization: ");
        String specialization = sc.nextLine();

        Doctor d = new Doctor(id, name, specialization);
        doctors.add(d);

        System.out.println("Doctor Added Successfully!");
    }

    // View Doctors
    static void viewDoctors() {
        if (doctors.isEmpty()) {
            System.out.println("No Doctors Available!");
            return;
        }

        for (Doctor d : doctors) {
            d.display();
        }
    }

    // Book Appointment
    static void bookAppointment() {
        System.out.print("Enter Patient Name: ");
        sc.nextLine();
        String name = sc.nextLine();

        appointments.add(name);

        System.out.println("Appointment Booked!");
    }

    // View Appointments
    static void viewAppointments() {
        if (appointments.isEmpty()) {
            System.out.println("No Appointments!");
            return;
        }

        System.out.println("Appointments Queue:");

        for (String name : appointments) {
            System.out.println(name);
        }
    }

    // Add Emergency Patient
    static void addEmergencyPatient() {
        System.out.print("Enter Patient Name: ");
        sc.nextLine();
        String name = sc.nextLine();

        System.out.println("Priority Levels:");
        System.out.println("1 = Critical");
        System.out.println("2 = Serious");
        System.out.println("3 = Normal");

        System.out.print("Enter Priority: ");
        int priority = sc.nextInt();

        emergencyQueue.add(new EmergencyPatient(name, priority));

        System.out.println("Emergency Patient Added!");
    }

    // Process Emergency Patient
    static void processEmergencyPatient() {
        if (emergencyQueue.isEmpty()) {
            System.out.println("No Emergency Patients!");
            return;
        }

        EmergencyPatient p = emergencyQueue.poll();

        System.out.println("Treating: " + p.name);
        System.out.println("Priority: " + p.priority);
    }

    // Generate Bill
    static void generateBill() {
        System.out.print("Enter Patient Name: ");
        sc.nextLine();
        String name = sc.nextLine();

        System.out.print("Enter Treatment Charges: ");
        double treatment = sc.nextDouble();

        System.out.print("Enter Medicine Charges: ");
        double medicine = sc.nextDouble();

        System.out.print("Enter Room Charges: ");
        double room = sc.nextDouble();

        double total = treatment + medicine + room;

        System.out.println("\n===== BILL =====");
        System.out.println("Patient Name: " + name);
        System.out.println("Treatment: " + treatment);
        System.out.println("Medicine: " + medicine);
        System.out.println("Room: " + room);
        System.out.println("Total Bill: " + total);
    }

    // Login System
    static boolean login() {

        // Default Admin
        loginData.put("admin", "1234");

        System.out.println("===== LOGIN =====");

        System.out.print("Username: ");
        String user = sc.next();

        System.out.print("Password: ");
        String pass = sc.next();

        if (loginData.containsKey(user)
                && loginData.get(user).equals(pass)) {

            System.out.println("Login Successful!");
            return true;
        } else {
            System.out.println("Invalid Credentials!");
            return false;
        }
    }

    // Main Method
    public static void main(String[] args) {

        if (!login()) {
            return;
        }

        int choice;

        do {
            System.out.println("\n===== HOSPITAL MANAGEMENT SYSTEM =====");

            System.out.println("1. Add Patient");
            System.out.println("2. View Patients");
            System.out.println("3. Search Patient");
            System.out.println("4. Add Doctor");
            System.out.println("5. View Doctors");
            System.out.println("6. Book Appointment");
            System.out.println("7. View Appointments");
            System.out.println("8. Add Emergency Patient");
            System.out.println("9. Process Emergency Patient");
            System.out.println("10. Generate Bill");
            System.out.println("0. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addPatient();
                    break;

                case 2:
                    viewPatients();
                    break;

                case 3:
                    searchPatient();
                    break;

                case 4:
                    addDoctor();
                    break;

                case 5:
                    viewDoctors();
                    break;

                case 6:
                    bookAppointment();
                    break;

                case 7:
                    viewAppointments();
                    break;

                case 8:
                    addEmergencyPatient();
                    break;

                case 9:
                    processEmergencyPatient();
                    break;

                case 10:
                    generateBill();
                    break;

                case 0:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 0);
    }
}