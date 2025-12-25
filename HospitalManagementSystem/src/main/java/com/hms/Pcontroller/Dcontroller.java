package com.hms.Pcontroller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.hms.model.Doctor;
import com.hms.service.Dservice;

@RestController
public class Dcontroller {
	@Autowired
	private Dservice ser;
	
	 @PostMapping("/insert")
	 public Doctor insertto(@RequestBody Doctor s) {
		return ser.insertTo(s);
		 
	 }
	 @GetMapping("/Get")
	 public List<Doctor> getAllstudents() {
		 return ser.getallDoctors();
		 
	 }
	 @GetMapping("/findById/{id}")
	 public Doctor findbyId(@PathVariable long id ) {
		return ser.getDoctorById(id);
		 
	 }
	 @PutMapping("/Update")
	 public Doctor updatebyId(@PathVariable long id,  @RequestBody Doctor d) {
		 return ser.UpdatebyId(id, d);
	 }
	 
	

}
