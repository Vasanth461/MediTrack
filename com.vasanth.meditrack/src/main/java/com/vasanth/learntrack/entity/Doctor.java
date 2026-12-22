
package com.vasanth.learntrack.entity;

import com.vasanth.learntrack.enums.Specialization;
import com.vasanth.learntrack.interfaces.Searchable;

public class Doctor extends Person implements Searchable, Cloneable {
    private Specialization specialization;
    private double consultationFee;
    private int experienceYears;

    public Doctor(int id, String name, int age, String gender,
                  String phoneNumber, Specialization specialization,
                  double consultationFee, int experienceYears) {

        super(id, name, age, gender, phoneNumber);

        this.specialization = specialization;
        this.consultationFee = consultationFee;
        this.experienceYears = experienceYears;
    }

    public Specialization getSpecialization() {
        return specialization;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    public int getExperienceYears() {
        return experienceYears;
    }

    @Override
    public boolean matches(String keyword) {
        return getName().equalsIgnoreCase(keyword)
                || specialization.name().equalsIgnoreCase(keyword);
    }

    @Override
    public String toString() {
        return "Doctor{id=" + getId() +
                ", name='" + getName() + '\'' +
                ", specialization=" + specialization +
                ", consultationFee=" + consultationFee +
                ", experienceYears=" + experienceYears +
                '}';
    }

    @Override
    public Doctor clone() {
        try {
            return (Doctor) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }
}
