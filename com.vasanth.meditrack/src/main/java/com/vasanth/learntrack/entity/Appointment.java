package com.vasanth.learntrack.entity;

import com.vasanth.learntrack.enums.AppointmentStatus;
import java.time.LocalDateTime;

public class Appointment implements Cloneable {

    private int id;
    private Patient patient;
    private Doctor doctor;
    private LocalDateTime appointmentDate;
    private AppointmentStatus status;
    private String reason;

    public Appointment(int id, Patient patient, Doctor doctor,
                       LocalDateTime appointmentDate, String reason) {

        this.id = id;
        this.patient = patient;
        this.doctor = doctor;
        this.appointmentDate = appointmentDate;
        this.reason = reason;
        this.status = AppointmentStatus.PENDING;
    }

    public int getId() {
        return id;
    }

    public Patient getPatient() {
        return patient;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public LocalDateTime getAppointmentDate() {
        return appointmentDate;
    }

    public AppointmentStatus getStatus() {
        return status;
    }

    public String getReason() {
        return reason;
    }

    public void setStatus(AppointmentStatus status) {
        this.status = status;
    }

    @Override
    public Appointment clone() {
        try {
            Appointment cloned = (Appointment) super.clone();
            cloned.patient = this.patient.clone();
            cloned.doctor = this.doctor;
            return cloned;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    @Override
    public String toString() {
        return "Appointment{id=" + id +
                ", patient=" + patient.getName() +
                ", doctor=" + doctor.getName() +
                ", appointmentDate=" + appointmentDate +
                ", status=" + status +
                ", reason='" + reason + '\'' +
                '}';
    }

}
