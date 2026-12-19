
package com.vasanth.learntrack.factory;

import com.vasanth.learntrack.entity.Doctor;
import com.vasanth.learntrack.entity.Patient;
import com.vasanth.learntrack.enums.Specialization;

import java.util.ArrayList;

public class EntityFactory {

    private EntityFactory() {
    }

    public static Doctor createDoctor(
            int id,
            String name,
            int age,
            String gender,
            String phone,
            Specialization specialization,
            double consultationFee,
            int experienceYears) {

        return new Doctor(
                id, name, age, gender, phone,
                specialization, consultationFee, experienceYears
        );
    }

    public static Patient createPatient(
            int id,
            String name,
            int age,
            String gender,
            String phone,
            String bloodGroup) {

        return new Patient(
                id, name, age, gender, phone,
                bloodGroup, new ArrayList<>()
        );
    }
}
