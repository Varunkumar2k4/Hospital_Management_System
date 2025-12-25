package com.hms.Pcontroller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hms.model.Patient;
import com.hms.service.Pservice;

@RestController
@RequestMapping
@CrossOrigin(origins="")
public class Pcontroller {
	private final Pservice service;
	public Pcontroller(Pservice service) {
		this.service=service;
	}
	@PostMapping("/INP")
	public Patient INP(@RequestBody Patient p) {
		return service.savepatient(p);
		
	}
	@GetMapping("/GA")
	public List<Patient> getALL(){
		return service.Getpatient();
	}
	

}
