package com.vasanth.learntrack.constants;

public final class Constants {

    public static final double TAX_RATE = 0.05;

    public static final String PATIENT_FILE = "data/patients.csv";
    public static final String DOCTOR_FILE = "data/doctors.csv";
    public static final String APPOINTMENT_FILE = "data/appointments.csv";

    public static final String APPLICATION_NAME = "MediTrack";

    static {
        System.out.println(APPLICATION_NAME + " configuration initialized.");
    }

    private Constants() {
        // Prevent object creation
    }
}
