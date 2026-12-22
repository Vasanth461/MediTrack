package com.vasanth.learntrack.service;

import com.vasanth.learntrack.entity.Appointment;
import com.vasanth.learntrack.entity.Doctor;
import com.vasanth.learntrack.entity.Patient;
import com.vasanth.learntrack.enums.AppointmentStatus;
import com.vasanth.learntrack.exception.AppointmentNotFoundException;
import com.vasanth.learntrack.interfaces.AppointmentObserver;
import com.vasanth.learntrack.util.DataStore;
import com.vasanth.learntrack.util.DateUtil;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class AppointmentService {

    private final DataStore<Appointment> appointmentStore;
    private List<AppointmentObserver> observers = new ArrayList<>();

    public AppointmentService() {
        this.appointmentStore = new DataStore<>(Appointment::getId);
    }

    public Appointment bookAppointment(int id, Patient patient,
                                       Doctor doctor,
                                       LocalDateTime appointmentDate,
                                       String reason) {

        DateUtil.validateAppointmentDate(appointmentDate);

        Appointment appointment = new Appointment(
                id, patient, doctor, appointmentDate, reason);

        appointment.setStatus(AppointmentStatus.CONFIRMED);

        appointmentStore.save(appointment);
        notifyAppointmentCreated(appointment);
        System.out.println("Appointment booked successfully.");

        notifyAppointmentCreated(appointment);

        return appointment;
    }

    public Appointment getAppointmentById(int id)
            throws AppointmentNotFoundException {

        return appointmentStore.findById(id)
                .orElseThrow(() ->
                        new AppointmentNotFoundException(
                                "Appointment not found with ID: " + id));
    }

    public List<Appointment> getAllAppointments() {
        return appointmentStore.findAll();
    }

    public void cancelAppointment(int id)
            throws AppointmentNotFoundException {

        Appointment appointment = getAppointmentById(id);

        appointment.setStatus(AppointmentStatus.CANCELLED);
        notifyAppointmentCancelled(appointment);

        System.out.println("Appointment cancelled successfully.");
    }

    public List<Appointment> getAppointmentsByDoctor(int doctorId) {

        return appointmentStore.findAll()
                .stream()
                .filter(appointment ->
                        appointment.getDoctor().getId() == doctorId)
                .toList();
    }

    public List<Appointment> getAppointmentsByPatient(int patientId) {

        return appointmentStore.findAll()
                .stream()
                .filter(appointment ->
                        appointment.getPatient().getId() == patientId)
                .toList();
    }

    public void addObserver(AppointmentObserver observer) {
        observers.add(observer);
    }

    private void notifyAppointmentCreated(Appointment appointment) {
        for (AppointmentObserver observer : observers) {
            observer.onAppointmentCreated(appointment);
        }
    }

    private void notifyAppointmentCancelled(Appointment appointment) {
        for (AppointmentObserver observer : observers) {
            observer.onAppointmentCancelled(appointment);
        }
    }
}
