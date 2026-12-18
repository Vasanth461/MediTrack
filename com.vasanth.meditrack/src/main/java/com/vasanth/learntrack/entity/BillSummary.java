package com.vasanth.learntrack.entity;

import java.time.LocalDate;

public final class BillSummary {

    private final int billId;
    private final String patientName;
    private final double totalAmount;
    private final boolean paid;
    private final LocalDate billDate;

    public BillSummary(int billId, String patientName,
                       double totalAmount, boolean paid,
                       LocalDate billDate) {

        this.billId = billId;
        this.patientName = patientName;
        this.totalAmount = totalAmount;
        this.paid = paid;
        this.billDate = billDate;
    }

    public int getBillId() {
        return billId;
    }

    public String getPatientName() {
        return patientName;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public boolean isPaid() {
        return paid;
    }

    public LocalDate getBillDate() {
        return billDate;
    }

    @Override
    public String toString() {
        return "BillSummary{" +
                "billId=" + billId +
                ", patientName='" + patientName + '\'' +
                ", totalAmount=" + totalAmount +
                ", paid=" + paid +
                ", billDate=" + billDate +
                '}';
    }
}
