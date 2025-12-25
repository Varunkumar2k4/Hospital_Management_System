package com.hms.service;

import java.util.List;

import com.hms.model.Doctor;

public interface Doctorservice {
	Doctor insertTo(Doctor d);
	List<Doctor>getallDoctors();
	Doctor getDoctorById(long id);
	Doctor UpdatebyId(long id,Doctor d);
	

}
