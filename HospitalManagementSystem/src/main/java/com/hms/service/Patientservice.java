package com.hms.service;

import java.util.List;

import com.hms.model.Patient;

public interface Patientservice {
	public Patient savepatient(Patient p);
	List<Patient> Getpatient();
	public Patient GetpatientbyId(int id);

}
