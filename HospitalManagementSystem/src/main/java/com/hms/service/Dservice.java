package com.hms.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hms.Patientrepo.Doctorrepo;
import com.hms.model.Doctor;
@Service
public class Dservice implements Doctorservice {
	@Autowired
	Doctorrepo repo;

	@Override
	public Doctor insertTo(Doctor d) {
		return repo.save(d);
		
	}

	@Override
	public List<Doctor> getallDoctors() {
		// TODO Auto-generated method stub
		return repo.findAll();
	}

	@Override
	public Doctor getDoctorById(long id) {
		
		return repo.findById(id).orElse(null);
	}

	@Override
	public Doctor UpdatebyId(long id, Doctor d) {
		Doctor existing=repo.findById(id).orElseThrow(()->new RuntimeException("Doctor not found"));
		existing.setName(d.getName());
		existing.setPhno(d.getPhno());
		existing.setExperience(d.getExperience());
		return repo.save(existing);
	}
	

}
