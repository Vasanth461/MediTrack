
package com.vasanth.learntrack;

import com.vasanth.learntrack.entity.*;
import com.vasanth.learntrack.enums.Specialization;
import com.vasanth.learntrack.service.*;
import com.vasanth.learntrack.util.IdGenerator;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.Optional;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    private static PatientService patientService = new PatientService();
    private static final DoctorService doctorService = new DoctorService();
    private static final AppointmentService appointmentService =
            new AppointmentService();
    PatientAnalyticsService analyticsService = new PatientAnalyticsService();


    private static final IdGenerator idGenerator =
            IdGenerator.getInstance();

    static {
        patientService.loadFromCSV();
    }

    public static void main(String[] args) {

        System.out.println("================================");
        System.out.println("       Welcome to MediTrack");
        System.out.println("================================");

        boolean running = true;

        while (running) {

            displayMenu();

            int choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    addPatient();
                    break;

                case 2:
                    viewPatients();
                    break;

                case 3:
                    addDoctor();
                    break;

                case 4:
                    viewDoctors();
                    break;

                case 5:
                    bookAppointment();
                    break;

                case 6:
                    viewAppointments();
                    break;

                case 7:
                    cancelAppointment();
                    break;

                case 0:
                    running = false;
                    System.out.println("Thank you for using MediTrack!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }

        scanner.close();
    }

    private static void displayMenu() {

        System.out.println("\n========= MediTrack Menu =========");
        System.out.println("1. Add Patient");
        System.out.println("2. View Patients");
        System.out.println("3. Add Doctor");
        System.out.println("4. View Doctors");
        System.out.println("5. Book Appointment");
        System.out.println("6. View Appointments");
        System.out.println("7. Cancel Appointment");
        System.out.println("0. Exit");
        System.out.println("=================================");
    }

    private static void addPatient() {

        try {
            int id = idGenerator.generateId();

            System.out.println("\nPatient Registration");

            String name = readString("Enter name: ");
            int age = readInt("Enter age: ");
            String gender = readString("Enter gender: ");
            String phone = readString("Enter phone number: ");
            String bloodGroup = readString("Enter blood group: ");

            Patient patient = new Patient(
                    id,
                    name,
                    age,
                    gender,
                    phone,
                    bloodGroup,
                    Collections.emptyList()
            );

            patientService.addPatient(patient);

            System.out.println("Generated Patient ID: " + id);

        } catch (IllegalArgumentException e) {
            System.out.println("Validation Error: " + e.getMessage());
        }
    }

    private static void viewPatients() {

        System.out.println("\nRegistered Patients:");

        patientService.getAllPatients()
                .forEach(System.out::println);
    }

    private static void addDoctor() {

        try {
            int id = idGenerator.generateId();

            System.out.println("\nDoctor Registration");

            String name = readString("Enter name: ");
            int age = readInt("Enter age: ");
            String gender = readString("Enter gender: ");
            String phone = readString("Enter phone number: ");

            System.out.println("Available Specializations:");

            for (Specialization specialization :
                    Specialization.values()) {

                System.out.println(specialization);
            }

            Specialization specialization =
                    Specialization.valueOf(
                            readString("Enter specialization: ")
                                    .toUpperCase()
                    );

            double fee = readDouble("Enter consultation fee: ");
            int experience =
                    readInt("Enter experience in years: ");

            Doctor doctor = new Doctor(
                    id,
                    name,
                    age,
                    gender,
                    phone,
                    specialization,
                    fee,
                    experience
            );

            doctorService.addDoctor(doctor);

            System.out.println("Generated Doctor ID: " + id);

        } catch (IllegalArgumentException e) {
            System.out.println("Validation Error: " + e.getMessage());
        }
    }

    private static void viewDoctors() {

        System.out.println("\nRegistered Doctors:");

        doctorService.getAllDoctors()
                .forEach(System.out::println);
    }

    private static void bookAppointment() {

        try {
            int patientId = readInt("Enter Patient ID: ");
            int doctorId = readInt("Enter Doctor ID: ");

            Optional<Patient> patientOptional =
                    patientService.getPatientById(patientId);

            Doctor doctor = doctorService.getDoctorById(doctorId);

            if (!patientOptional.isPresent() || doctor == null) {
                System.out.println("Patient or Doctor not found.");
                return;
            }

            DateTimeFormatter formatter =
                    DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");

            String dateInput =
                    readString("Enter date (dd-MM-yyyy HH:mm): ");

            LocalDateTime appointmentDate =
                    LocalDateTime.parse(dateInput, formatter);

            String reason = readString("Enter appointment reason: ");

            int appointmentId = idGenerator.generateId();

            Appointment appointment =
                    appointmentService.bookAppointment(
                            appointmentId,
                            patientOptional.get(),
                            doctor,
                            appointmentDate,
                            reason
                    );
            appointmentService.addObserver(new AppointmentNotificationService());

            System.out.println(appointment);

        } catch (Exception e) {
            System.out.println("Booking Error: " + e.getMessage());
        }
    }

    private static void viewAppointments() {

        System.out.println("\nAppointments:");

        appointmentService.getAllAppointments()
                .forEach(System.out::println);
    }

    private static void cancelAppointment() {

        try {
            int id = readInt("Enter Appointment ID: ");

            appointmentService.cancelAppointment(id);
            appointmentService.addObserver(new AppointmentNotificationService());

        } catch (Exception e) {
            System.out.println("Cancellation Error: " + e.getMessage());
        }
    }

    private static String readString(String message) {

        System.out.print(message);
        return scanner.nextLine().trim();
    }

    private static int readInt(String message) {

        while (true) {
            try {
                return Integer.parseInt(readString(message));
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid integer.");
            }
        }
    }

    private static double readDouble(String message) {

        while (true) {
            try {
                return Double.parseDouble(readString(message));
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

}
