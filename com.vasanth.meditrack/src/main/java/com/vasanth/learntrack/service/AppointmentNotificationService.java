package com.vasanth.learntrack.service;
import com.vasanth.learntrack.entity.Appointment;
import com.vasanth.learntrack.interfaces.AppointmentObserver;

public class AppointmentNotificationService implements AppointmentObserver {

    @Override
    public void onAppointmentCreated(Appointment appointment) {
        System.out.println("Notification: Appointment booked for "
                + appointment.getPatient().getName()
                + " with Dr. "
                + appointment.getDoctor().getName());
    }

    @Override
    public void onAppointmentCancelled(Appointment appointment) {
        System.out.println("Notification: Appointment cancelled for "
                + appointment.getPatient().getName());
    }
}