package com.vasanth.learntrack.entity;

public class Person extends MedicalEntity {

    private int age;
    private String gender;
    private String phoneNumber;

    public Person(int id, String name, int age, String gender, String phoneNumber) {
        super(id, name);
        this.age = age;
        this.gender = gender;
        this.phoneNumber = phoneNumber;
    }

    public int getAge() {
        return age;
    }

    public String getGender() {
        return gender;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    @Override
    public void displayDetails() {
        printEntityInfo();
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
        System.out.println("Phone: " + phoneNumber);
    }
}
