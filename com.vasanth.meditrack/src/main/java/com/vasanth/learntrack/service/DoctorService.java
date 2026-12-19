package com.vasanth.learntrack.service;
import com.vasanth.learntrack.constants.Constants;
import com.vasanth.learntrack.entity.Doctor;
import com.vasanth.learntrack.enums.Specialization;
import com.vasanth.learntrack.util.CSVUtil;
import com.vasanth.learntrack.util.DataStore;
import com.vasanth.learntrack.util.DoctorMapper;
import com.vasanth.learntrack.util.Validator;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class DoctorService {

    private final DataStore<Doctor> doctorStore;

    public DoctorService() {
        this.doctorStore = new DataStore<>(Doctor::getId);
    }

    public void addDoctor(Doctor doctor) {

        Validator.validateName(doctor.getName());
        Validator.validateAge(doctor.getAge());
        Validator.validatePhoneNumber(doctor.getPhoneNumber());
        Validator.validateId(doctor.getId());
        Validator.validateFee(doctor.getConsultationFee());

        doctorStore.save(doctor);
        saveToCSV();

        System.out.println("Doctor added successfully.");
    }

    public Doctor getDoctorById(int id) {
        return doctorStore.findById(id).orElse(null);
    }

    public List<Doctor> getAllDoctors() {
        return doctorStore.findAll();
    }

    public boolean deleteDoctor(int id) {
        boolean deleted = doctorStore.deleteById(id);
        if (deleted) {
            saveToCSV();
        }
        return deleted;
    }

    public List<Doctor> searchDoctor(String name) {
        return doctorStore.findAll()
                .stream()
                .filter(doctor -> doctor.getName()
                        .equalsIgnoreCase(name))
                .collect(Collectors.toList());
    }

    public List<Doctor> searchDoctor(Specialization specialization) {
        return doctorStore.findAll()
                .stream()
                .filter(doctor -> doctor.getSpecialization() == specialization)
                .collect(Collectors.toList());
    }

    public List<Doctor> searchDoctor(double maxFee) {
        return doctorStore.findAll()
                .stream()
                .filter(doctor -> doctor.getConsultationFee() <= maxFee)
                .collect(Collectors.toList());
    }

    private void saveToCSV() {
        List<String> lines = new ArrayList<>();

        for (Doctor doctor : getAllDoctors()) {
            lines.add(DoctorMapper.toCSV(doctor));
        }

        CSVUtil.writeCSV(Constants.DOCTOR_FILE, lines);
    }

    public void loadFromCSV() {
        List<String> lines = CSVUtil.readCSV(Constants.DOCTOR_FILE);

        for (Doctor doctor : DoctorMapper.fromCSVList(lines)) {
            doctorStore.save(doctor);
        }
    }
}
