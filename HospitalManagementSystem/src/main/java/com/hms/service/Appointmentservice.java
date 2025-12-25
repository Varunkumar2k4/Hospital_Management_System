package com.hms.service;

import java.util.List;

import com.hms.model.Appointment;

public interface Appointmentservice {
	public Appointment insertto(Appointment a);
	public List<Appointment>GetAll();
	public Appointment updateById(long id ,Appointment a);

}
