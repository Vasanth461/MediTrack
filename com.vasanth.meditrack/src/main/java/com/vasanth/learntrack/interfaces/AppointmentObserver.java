package com.vasanth.learntrack.interfaces;

import com.vasanth.learntrack.entity.Appointment;

public interface AppointmentObserver {

    void onAppointmentCreated(Appointment appointment);

    void onAppointmentCancelled(Appointment appointment);
}
