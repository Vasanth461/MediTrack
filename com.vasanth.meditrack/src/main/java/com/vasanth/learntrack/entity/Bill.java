package com.vasanth.learntrack.entity;

import com.vasanth.learntrack.interfaces.BillingStrategy;
import com.vasanth.learntrack.interfaces.Payable;

public class Bill implements Payable {

    private int id;
    private Patient patient;
    private Appointment appointment;
    private double consultationFee;
    private double tax;
    private double totalAmount;
    private boolean paid;
    private BillingStrategy billingStrategy;

    public Bill(int id, Patient patient, Appointment appointment,
                double consultationFee, double tax) {

        this.id = id;
        this.patient = patient;
        this.appointment = appointment;
        this.consultationFee = consultationFee;
        this.tax = tax;
        this.totalAmount = consultationFee + tax;
        this.paid = false;
    }

    public int getId() {
        return id;
    }

    public Patient getPatient() {
        return patient;
    }

    public Appointment getAppointment() {
        return appointment;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    public double getTax() {
        return tax;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public boolean isPaid() {
        return paid;
    }

    public void markAsPaid() {
        this.paid = true;
    }

    @Override
    public String toString() {
        return "Bill{id=" + id +
                ", patient=" + patient.getName() +
                ", consultationFee=" + consultationFee +
                ", tax=" + tax +
                ", totalAmount=" + totalAmount +
                ", paid=" + paid +
                '}';
    }

    @Override
    public double calculateAmount() {
        return totalAmount;
    }

    @Override
    public void processPayment() {
        if (!paid) {
            paid = true;
            System.out.println("Payment successful for Bill ID: " + id);
        } else {
            System.out.println("Bill already paid.");
        }
    }

    @Override
    public void printPaymentReceipt() {
        System.out.println("----- Payment Receipt -----");
        System.out.println("Bill ID: " + id);
        System.out.println("Patient: " + patient.getName());
        System.out.println("Total Amount: " + totalAmount);
        System.out.println("Payment Status: " + (paid ? "PAID" : "UNPAID"));
        System.out.println("---------------------------");
    }

    public Bill(int id, Patient patient, Appointment appointment,
                double consultationFee, BillingStrategy billingStrategy) {

        this.id = id;
        this.patient = patient;
        this.appointment = appointment;
        this.consultationFee = consultationFee;
        this.billingStrategy = billingStrategy;

        double discount = billingStrategy.calculateDiscount(consultationFee);
        double taxableAmount = consultationFee - discount;

        this.tax = billingStrategy.calculateTax(taxableAmount);
        this.totalAmount = taxableAmount + this.tax;
    }

}