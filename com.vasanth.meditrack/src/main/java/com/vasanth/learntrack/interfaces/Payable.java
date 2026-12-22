package com.vasanth.learntrack.interfaces;

public interface Payable {

    double calculateAmount();

    void processPayment();

    default void printPaymentReceipt() {
        System.out.println("Payment receipt generated.");
    }
}

