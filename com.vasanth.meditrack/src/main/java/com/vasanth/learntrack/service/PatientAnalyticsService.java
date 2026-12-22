package com.vasanth.learntrack.service;

import com.vasanth.learntrack.entity.Patient;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class PatientAnalyticsService {

    public void generateReport(List<Patient> patients) {

        System.out.println("\n===== PATIENT ANALYTICS =====");

        long totalPatients = patients.stream()
                .count();

        System.out.println("Total Patients: " + totalPatients);

        Map<String, Long> bloodGroupCount = patients.stream()
                .collect(Collectors.groupingBy(
                        Patient::getBloodGroup,
                        Collectors.counting()
                ));

        System.out.println("Patients by Blood Group:");
        bloodGroupCount.forEach((bloodGroup, count) ->
                System.out.println(bloodGroup + " : " + count)
        );

        double averageAge = patients.stream()
                .mapToInt(Patient::getAge)
                .average()
                .orElse(0.0);

        System.out.println("Average Age: " + averageAge);

        List<Patient> seniorPatients = patients.stream()
                .filter(patient -> patient.getAge() >= 60)
                .collect(Collectors.toList());

        System.out.println("Senior Patients: " + seniorPatients.size());

        seniorPatients.forEach(patient ->
                System.out.println(patient.getName() + " - " + patient.getAge())
        );
    }
}
