package com.hms.Patientrepo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hms.model.Appointment;

public interface Appointmentrepo extends JpaRepository<Appointment,Long> {

	



}
