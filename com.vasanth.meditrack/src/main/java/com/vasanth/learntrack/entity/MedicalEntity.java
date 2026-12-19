
package com.vasanth.learntrack.entity;

public abstract class MedicalEntity {

    private int id;
    private String name;

    public MedicalEntity(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public abstract void displayDetails();

    // Common behavior
    public void printEntityInfo() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
    }
}
