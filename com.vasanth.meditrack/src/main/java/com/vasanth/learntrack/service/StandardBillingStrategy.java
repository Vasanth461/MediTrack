package com.vasanth.learntrack.service;
import com.vasanth.learntrack.interfaces.BillingStrategy;

public class StandardBillingStrategy implements BillingStrategy {

    @Override
    public double calculateDiscount(double consultationFee) {
        return 0;
    }

    @Override
    public double calculateTax(double consultationFee) {
        return consultationFee * 0.05;
    }
}