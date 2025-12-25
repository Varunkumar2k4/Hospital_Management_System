package com.hms.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.hms.Patientrepo.Patientrepo;
import com.hms.model.Patient;
@Service
public class Pservice implements Patientservice {
	private  final Patientrepo repo;
	public Pservice(Patientrepo repo) {
		this.repo=repo;
	}

	@Override
	public Patient savepatient(Patient p) {
		return repo.save(p);
	}

	@Override
	public List<Patient> Getpatient() {
		
		return repo.findAll();
	}

	@Override
	public Patient GetpatientbyId(int id) {
		
		return repo.findById(id).orElse(null);
	}

}
