package com.vasanth.learntrack.util;

import com.vasanth.learntrack.entity.Patient;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PatientMapper {

    public static String toCSV(Patient patient) {
        return patient.getId() + ","
                + patient.getName() + ","
                + patient.getAge() + ","
                + patient.getGender() + ","
                + patient.getPhoneNumber() + ","
                + patient.getBloodGroup();
    }

    public static Patient fromCSV(String line) {
        String[] values = line.split(",");

        return new Patient(
                Integer.parseInt(values[0]),
                values[1],
                Integer.parseInt(values[2]),
                values[3],
                values[4],
                values[5],
                new ArrayList<>()
        );
    }

    public static List<Patient> fromCSVList(List<String> lines) {
        List<Patient> patients = new ArrayList<>();

        for (String line : lines) {
            patients.add(fromCSV(line));
        }

        return patients;
    }
}
