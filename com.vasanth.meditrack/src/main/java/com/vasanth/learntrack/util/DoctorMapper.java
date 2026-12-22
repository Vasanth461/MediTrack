package com.vasanth.learntrack.util;

import com.vasanth.learntrack.entity.Doctor;
import com.vasanth.learntrack.enums.Specialization;

import java.util.ArrayList;
import java.util.List;

public class DoctorMapper {

    public static String toCSV(Doctor doctor) {
        return doctor.getId() + ","
                + doctor.getName() + ","
                + doctor.getAge() + ","
                + doctor.getGender() + ","
                + doctor.getPhoneNumber() + ","
                + doctor.getSpecialization() + ","
                + doctor.getConsultationFee() + ","
                + doctor.getExperienceYears();
    }

    public static Doctor fromCSV(String line) {
        String[] data = line.split(",");

        return new Doctor(
                Integer.parseInt(data[0]),
                data[1],
                Integer.parseInt(data[2]),
                data[3],
                data[4],
                Specialization.valueOf(data[5]),
                Double.parseDouble(data[6]),
                Integer.parseInt(data[7])
        );
    }

    public static List<Doctor> fromCSVList(List<String> lines) {
        List<Doctor> doctors = new ArrayList<>();

        for (String line : lines) {
            doctors.add(fromCSV(line));
        }

        return doctors;
    }
}