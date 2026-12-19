package com.vasanth.learntrack.test;

import com.vasanth.learntrack.entity.*;
import com.vasanth.learntrack.enums.Specialization;
import com.vasanth.learntrack.service.*;
import com.vasanth.learntrack.util.IdGenerator;

import java.time.LocalDateTime;
import java.util.Arrays;

public class TestRunner {

    public static void main(String[] args) {

        PatientService patientService = new PatientService();
        DoctorService doctorService = new DoctorService();
        AppointmentService appointmentService = new AppointmentService();

        System.out.println("===== MEDTRACK TEST RUNNER =====");

        // Test 1: Create Patient
        Patient patient = new Patient(
                IdGenerator.getInstance().generateId(),
                "Arun",
                30,
                "Male",
                "9876543210",
                "O+",
                Arrays.asList("Diabetes")
        );

        patientService.addPatient(patient);

        System.out.println("Patient created: "
                + patientService.getAllPatients().size());

        // Test 2: Create Doctor
        Doctor doctor = new Doctor(
                IdGenerator.getInstance().generateId(),
                "Dr Kumar",
                45,
                "Male",
                "9876543211",
                Specialization.CARDIOLOGY,
                1000,
                15
        );

        doctorService.addDoctor(doctor);

        System.out.println("Doctor created: "
                + doctorService.getAllDoctors().size());

        // Test 3: Book Appointment
        Appointment appointment = appointmentService.bookAppointment(
                IdGenerator.getInstance().generateId(),
                patient,
                doctor,
                LocalDateTime.now().plusDays(1),
                "Regular Checkup"
        );

        System.out.println("Appointment status: "
                + appointment.getStatus());

        // Test 4: Clone Patient
        Patient clonedPatient = patient.clone();

        System.out.println("Patient deep clone: "
                + (patient != clonedPatient));

        System.out.println("History list independent: "
                + (patient.getMedicalHistory()
                != clonedPatient.getMedicalHistory()));

        // Test 5: Analytics
        PatientAnalyticsService analyticsService =
                new PatientAnalyticsService();

        analyticsService.generateReport(
                patientService.getAllPatients()
        );

        System.out.println("===== TESTS COMPLETED =====");
    }
}
