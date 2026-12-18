package com.vasanth.learntrack.entity;

import java.util.ArrayList;
import java.util.List;

import com.vasanth.learntrack.interfaces.Searchable;

public class Patient extends Person implements Cloneable, Searchable {

    private String bloodGroup;
    private List<String> medicalHistory;

    public Patient(int id, String name, int age, String gender,
                   String phoneNumber, String bloodGroup,
                   List<String> medicalHistory) {

        super(id, name, age, gender, phoneNumber);

        this.bloodGroup = bloodGroup;
        this.medicalHistory = new ArrayList<>(medicalHistory);
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public List<String> getMedicalHistory() {
        return new ArrayList<>(medicalHistory);
    }

    public void addMedicalHistory(String history) {
        medicalHistory.add(history);
    }

    @Override
    public boolean matches(String keyword) {
        return getName().equalsIgnoreCase(keyword)
                || String.valueOf(getId()).equals(keyword)
                || bloodGroup.equalsIgnoreCase(keyword);
    }

    @Override
    public Patient clone() {
        try {
            Patient cloned = (Patient) super.clone();
            cloned.medicalHistory = new ArrayList<>(this.medicalHistory);
            return cloned;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    @Override
    public String toString() {
        return "Patient{id=" + getId() +
                ", name='" + getName() + '\'' +
                ", age=" + getAge() +
                ", bloodGroup='" + bloodGroup + '\'' +
                ", medicalHistory=" + medicalHistory +
                '}';
    }
}
