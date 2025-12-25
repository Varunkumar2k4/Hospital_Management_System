package com.hms.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hms.Patientrepo.Appointmentrepo;
import com.hms.model.Appointment;

@Service
public class Aservice implements Appointmentservice{
	@Autowired
	Appointmentrepo repo;

	@Override
	public Appointment insertto(Appointment a) {
		return repo.save(a);		
	}

	@Override
	public List<Appointment> GetAll() {
		
		return repo.findAll();
	}

	@Override
	public Appointment updateById(long id, Appointment a) {
		Appointment exist=repo.findById(id).orElseThrow(null);
		exist.setD(a.getD());
		exist.setAD(a.getAD());
		exist.setPatient(a.getPatient());
		return repo.save(exist);
	
	}



}
