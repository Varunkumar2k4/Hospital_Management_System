package com.hms.Pcontroller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hms.model.Appointment;
import com.hms.service.Aservice;
@RestController
@RequestMapping
public class Appointmentcontroller {
	@Autowired
	Aservice service;
	@PostMapping("/Inserting")
	public  Appointment inserting(@RequestBody Appointment a ) {
		return service.insertto(a);
		
	} 
	@GetMapping("/GetAll")
	public List<Appointment>ALLELEM(){
		return service.GetAll();
		
	}

}
