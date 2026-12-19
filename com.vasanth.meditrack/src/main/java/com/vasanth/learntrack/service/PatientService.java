package com.vasanth.learntrack.service;

import com.vasanth.learntrack.constants.Constants;
import com.vasanth.learntrack.entity.Patient;
import com.vasanth.learntrack.util.CSVUtil;
import com.vasanth.learntrack.util.DataStore;
import com.vasanth.learntrack.util.PatientMapper;
import com.vasanth.learntrack.util.Validator;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class PatientService {

    private final DataStore<Patient> patientStore;

    public PatientService() {
        this.patientStore = new DataStore<>(Patient::getId);
    }

    public void addPatient(Patient patient) {

        Validator.validateName(patient.getName());
        Validator.validateAge(patient.getAge());
        Validator.validatePhoneNumber(patient.getPhoneNumber());
        Validator.validateId(patient.getId());

        patientStore.save(patient);

        saveToCSV();

        System.out.println("Patient added successfully.");
    }

    public Optional<Patient> getPatientById(int id) {
        return patientStore.findById(id);
    }

    public List<Patient> getAllPatients() {
        return patientStore.findAll();
    }

    public boolean deletePatient(int id) {
        boolean deleted = patientStore.deleteById(id);

        if (deleted) {
            saveToCSV();
        }

        return deleted;
    }

    public List<Patient> searchPatient(String name) {

        return patientStore.findAll()
                .stream()
                .filter(patient -> patient.getName()
                        .equalsIgnoreCase(name))
                .collect(java.util.stream.Collectors.toList());
    }

    public List<Patient> searchPatient(int age) {

        return patientStore.findAll()
                .stream()
                .filter(patient -> patient.getAge() == age)
                .collect(java.util.stream.Collectors.toList());
    }

    private void saveToCSV() {

        List<String> lines = new ArrayList<>();

        for (Patient patient : getAllPatients()) {
            lines.add(PatientMapper.toCSV(patient));
        }

        CSVUtil.writeCSV(Constants.PATIENT_FILE, lines);
    }

    public void loadFromCSV() {

        List<String> lines = CSVUtil.readCSV(Constants.PATIENT_FILE);

        for (Patient patient : PatientMapper.fromCSVList(lines)) {
            patientStore.save(patient);
        }
    }
}
