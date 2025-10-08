import dao.*;
import model.*;
import util.DatabaseConnection;

import java.sql.Date;
import java.sql.Time;
import java.util.List;
import java.util.Scanner;

public class HospitalManagementSystem {
    
    private static final Scanner scanner = new Scanner(System.in);
    private static final PatientDAO patientDAO = new PatientDAO();
    private static final DoctorDAO doctorDAO = new DoctorDAO();
    private static final AppointmentDAO appointmentDAO = new AppointmentDAO();

    public static void main(String[] args) {
        // Initialize database connection
        DatabaseConnection.getConnection();
        
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║   HOSPITAL MANAGEMENT SYSTEM - v1.0    ║");
        System.out.println("╚════════════════════════════════════════╝\n");

        boolean running = true;
        
        while (running) {
            displayMainMenu();
            int choice = getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1: managePatients(); break;
                case 2: manageDoctors(); break;
                case 3: manageAppointments(); break;
                case 4: 
                    running = false;
                    System.out.println("\n✓ Thank you for using Hospital Management System!");
                    DatabaseConnection.closeConnection();
                    break;
                default:
                    System.out.println("✗ Invalid choice! Please try again.\n");
            }
        }
        scanner.close();
    }

    // ==================== MAIN MENU ====================
    private static void displayMainMenu() {
        System.out.println("┌─────────────────────────────────────┐");
        System.out.println("│          MAIN MENU                  │");
        System.out.println("├─────────────────────────────────────┤");
        System.out.println("│  1. Manage Patients                 │");
        System.out.println("│  2. Manage Doctors                  │");
        System.out.println("│  3. Manage Appointments             │");
        System.out.println("│  4. Exit                            │");
        System.out.println("└─────────────────────────────────────┘");
    }

    // ==================== PATIENT MANAGEMENT ====================
    private static void managePatients() {
        System.out.println("\n--- PATIENT MANAGEMENT ---");
        System.out.println("1. Add Patient");
        System.out.println("2. View All Patients");
        System.out.println("3. View Patient by ID");
        System.out.println("4. Update Patient");
        System.out.println("5. Delete Patient");
        System.out.println("6. Back to Main Menu");
        
        int choice = getIntInput("Enter your choice: ");
        
        switch (choice) {
            case 1: addPatient(); break;
            case 2: viewAllPatients(); break;
            case 3: viewPatientById(); break;
            case 4: updatePatient(); break;
            case 5: deletePatient(); break;
            case 6: return;
            default: System.out.println("✗ Invalid choice!\n");
        }
    }

    private static void addPatient() {
        System.out.println("\n--- ADD NEW PATIENT ---");
        scanner.nextLine(); // Consume newline
        
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        
        int age = getIntInput("Enter Age: ");
        scanner.nextLine();
        
        System.out.print("Enter Gender: ");
        String gender = scanner.nextLine();
        
        System.out.print("Enter Phone: ");
        String phone = scanner.nextLine();
        
        System.out.print("Enter Address: ");
        String address = scanner.nextLine();
        
        Patient patient = new Patient(name, age, gender, phone, address);
        
        if (patientDAO.addPatient(patient)) {
            System.out.println("✓ Patient added successfully!\n");
        } else {
            System.out.println("✗ Failed to add patient.\n");
        }
    }

    private static void viewAllPatients() {
        System.out.println("\n--- ALL PATIENTS ---");
        List<Patient> patients = patientDAO.getAllPatients();
        
        if (patients.isEmpty()) {
            System.out.println("No patients found.\n");
        } else {
            patients.forEach(System.out::println);
            System.out.println();
        }
    }

    private static void viewPatientById() {
        int id = getIntInput("\nEnter Patient ID: ");
        Patient patient = patientDAO.getPatientById(id);
        
        if (patient != null) {
            System.out.println("\n" + patient + "\n");
        } else {
            System.out.println("✗ Patient not found.\n");
        }
    }

    private static void updatePatient() {
        int id = getIntInput("\nEnter Patient ID to update: ");
        Patient patient = patientDAO.getPatientById(id);
        
        if (patient == null) {
            System.out.println("✗ Patient not found.\n");
            return;
        }
        
        System.out.println("Current Details: " + patient);
        scanner.nextLine();
        
        System.out.print("Enter New Name (or press Enter to keep current): ");
        String name = scanner.nextLine();
        if (!name.isEmpty()) patient.setName(name);
        
        System.out.print("Enter New Age (or 0 to keep current): ");
        int age = scanner.nextInt();
        if (age > 0) patient.setAge(age);
        scanner.nextLine();
        
        System.out.print("Enter New Gender (or press Enter to keep current): ");
        String gender = scanner.nextLine();
        if (!gender.isEmpty()) patient.setGender(gender);
        
        System.out.print("Enter New Phone (or press Enter to keep current): ");
        String phone = scanner.nextLine();
        if (!phone.isEmpty()) patient.setPhone(phone);
        
        System.out.print("Enter New Address (or press Enter to keep current): ");
        String address = scanner.nextLine();
        if (!address.isEmpty()) patient.setAddress(address);
        
        if (patientDAO.updatePatient(patient)) {
            System.out.println("✓ Patient updated successfully!\n");
        } else {
            System.out.println("✗ Failed to update patient.\n");
        }
    }

    private static void deletePatient() {
        int id = getIntInput("\nEnter Patient ID to delete: ");
        
        if (patientDAO.deletePatient(id)) {
            System.out.println("✓ Patient deleted successfully!\n");
        } else {
            System.out.println("✗ Failed to delete patient.\n");
        }
    }

    // ==================== DOCTOR MANAGEMENT ====================
    private static void manageDoctors() {
        System.out.println("\n--- DOCTOR MANAGEMENT ---");
        System.out.println("1. Add Doctor");
        System.out.println("2. View All Doctors");
        System.out.println("3. View Doctor by ID");
        System.out.println("4. Update Doctor");
        System.out.println("5. Delete Doctor");
        System.out.println("6. Back to Main Menu");
        
        int choice = getIntInput("Enter your choice: ");
        
        switch (choice) {
            case 1: addDoctor(); break;
            case 2: viewAllDoctors(); break;
            case 3: viewDoctorById(); break;
            case 4: updateDoctor(); break;
            case 5: deleteDoctor(); break;
            case 6: return;
            default: System.out.println("✗ Invalid choice!\n");
        }
    }

    private static void addDoctor() {
        System.out.println("\n--- ADD NEW DOCTOR ---");
        scanner.nextLine();
        
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter Specialization: ");
        String specialization = scanner.nextLine();
        
        System.out.print("Enter Phone: ");
        String phone = scanner.nextLine();
        
        System.out.print("Enter Email: ");
        String email = scanner.nextLine();
        
        Doctor doctor = new Doctor(name, specialization, phone, email);
        
        if (doctorDAO.addDoctor(doctor)) {
            System.out.println("✓ Doctor added successfully!\n");
        } else {
            System.out.println("✗ Failed to add doctor.\n");
        }
    }

    private static void viewAllDoctors() {
        System.out.println("\n--- ALL DOCTORS ---");
        List<Doctor> doctors = doctorDAO.getAllDoctors();
        
        if (doctors.isEmpty()) {
            System.out.println("No doctors found.\n");
        } else {
            doctors.forEach(System.out::println);
            System.out.println();
        }
    }

    private static void viewDoctorById() {
        int id = getIntInput("\nEnter Doctor ID: ");
        Doctor doctor = doctorDAO.getDoctorById(id);
        
        if (doctor != null) {
            System.out.println("\n" + doctor + "\n");
        } else {
            System.out.println("✗ Doctor not found.\n");
        }
    }

    private static void updateDoctor() {
        int id = getIntInput("\nEnter Doctor ID to update: ");
        Doctor doctor = doctorDAO.getDoctorById(id);
        
        if (doctor == null) {
            System.out.println("✗ Doctor not found.\n");
            return;
        }
        
        System.out.println("Current Details: " + doctor);
        scanner.nextLine();
        
        System.out.print("Enter New Name (or press Enter to keep current): ");
        String name = scanner.nextLine();
        if (!name.isEmpty()) doctor.setName(name);
        
        System.out.print("Enter New Specialization (or press Enter to keep current): ");
        String spec = scanner.nextLine();
        if (!spec.isEmpty()) doctor.setSpecialization(spec);
        
        System.out.print("Enter New Phone (or press Enter to keep current): ");
        String phone = scanner.nextLine();
        if (!phone.isEmpty()) doctor.setPhone(phone);
        
        System.out.print("Enter New Email (or press Enter to keep current): ");
        String email = scanner.nextLine();
        if (!email.isEmpty()) doctor.setEmail(email);
        
        if (doctorDAO.updateDoctor(doctor)) {
            System.out.println("✓ Doctor updated successfully!\n");
        } else {
            System.out.println("✗ Failed to update doctor.\n");
        }
    }

    private static void deleteDoctor() {
        int id = getIntInput("\nEnter Doctor ID to delete: ");
        
        if (doctorDAO.deleteDoctor(id)) {
            System.out.println("✓ Doctor deleted successfully!\n");
        } else {
            System.out.println("✗ Failed to delete doctor.\n");
        }
    }

    // ==================== APPOINTMENT MANAGEMENT ====================
    private static void manageAppointments() {
        System.out.println("\n--- APPOINTMENT MANAGEMENT ---");
        System.out.println("1. Book Appointment");
        System.out.println("2. View All Appointments");
        System.out.println("3. View Appointments by Patient");
        System.out.println("4. Update Appointment Status");
        System.out.println("5. Cancel Appointment");
        System.out.println("6. Back to Main Menu");
        
        int choice = getIntInput("Enter your choice: ");
        
        switch (choice) {
            case 1: bookAppointment(); break;
            case 2: viewAllAppointments(); break;
            case 3: viewAppointmentsByPatient(); break;
            case 4: updateAppointmentStatus(); break;
            case 5: cancelAppointment(); break;
            case 6: return;
            default: System.out.println("✗ Invalid choice!\n");
        }
    }

    private static void bookAppointment() {
        System.out.println("\n--- BOOK NEW APPOINTMENT ---");
        
        int patientId = getIntInput("Enter Patient ID: ");
        int doctorId = getIntInput("Enter Doctor ID: ");
        scanner.nextLine();
        
        System.out.print("Enter Date (YYYY-MM-DD): ");
        String dateStr = scanner.nextLine();
        
        System.out.print("Enter Time (HH:MM:SS): ");
        String timeStr = scanner.nextLine();
        
        try {
            Date date = Date.valueOf(dateStr);
            Time time = Time.valueOf(timeStr);
            
            Appointment appointment = new Appointment(patientId, doctorId, date, time);
            
            if (appointmentDAO.bookAppointment(appointment)) {
                System.out.println("✓ Appointment booked successfully!\n");
            } else {
                System.out.println("✗ Failed to book appointment.\n");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("✗ Invalid date or time format!\n");
        }
    }

    private static void viewAllAppointments() {
        System.out.println("\n--- ALL APPOINTMENTS ---");
        List<Appointment> appointments = appointmentDAO.getAllAppointments();
        
        if (appointments.isEmpty()) {
            System.out.println("No appointments found.\n");
        } else {
            appointments.forEach(System.out::println);
            System.out.println();
        }
    }

    private static void viewAppointmentsByPatient() {
        int patientId = getIntInput("\nEnter Patient ID: ");
        List<Appointment> appointments = appointmentDAO.getAppointmentsByPatient(patientId);
        
        if (appointments.isEmpty()) {
            System.out.println("No appointments found for this patient.\n");
        } else {
            System.out.println("\n--- APPOINTMENTS FOR PATIENT ID: " + patientId + " ---");
            appointments.forEach(System.out::println);
            System.out.println();
        }
    }

    private static void updateAppointmentStatus() {
        int id = getIntInput("\nEnter Appointment ID: ");
        scanner.nextLine();
        
        System.out.print("Enter New Status (Scheduled/Completed/Cancelled): ");
        String status = scanner.nextLine();
        
        if (appointmentDAO.updateAppointmentStatus(id, status)) {
            System.out.println("✓ Appointment status updated!\n");
        } else {
            System.out.println("✗ Failed to update appointment.\n");
        }
    }

    private static void cancelAppointment() {
        int id = getIntInput("\nEnter Appointment ID to cancel: ");
        
        if (appointmentDAO.cancelAppointment(id)) {
            System.out.println("✓ Appointment cancelled successfully!\n");
        } else {
            System.out.println("✗ Failed to cancel appointment.\n");
        }
    }

    // ==================== UTILITY METHODS ====================
    private static int getIntInput(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.print("Invalid input. " + prompt);
            scanner.next();
        }
        return scanner.nextInt();
    }
}
