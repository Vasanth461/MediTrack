package com.vasanth.learntrack.interfaces;

public interface BillingStrategy {

    double calculateDiscount(double consultationFee);

    double calculateTax(double consultationFee);

    default double calculateFinalAmount(double consultationFee) {
        double discount = calculateDiscount(consultationFee);
        double taxableAmount = consultationFee - discount;
        double tax = calculateTax(taxableAmount);

        return taxableAmount + tax;
    }
}