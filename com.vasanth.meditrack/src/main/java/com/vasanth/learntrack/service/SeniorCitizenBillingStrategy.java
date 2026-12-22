package com.vasanth.learntrack.service;
import com.vasanth.learntrack.interfaces.BillingStrategy;

public class SeniorCitizenBillingStrategy implements BillingStrategy {

    @Override
    public double calculateDiscount(double consultationFee) {
        return consultationFee * 0.10;
    }

    @Override
    public double calculateTax(double consultationFee) {
        return consultationFee * 0.05;
    }
}