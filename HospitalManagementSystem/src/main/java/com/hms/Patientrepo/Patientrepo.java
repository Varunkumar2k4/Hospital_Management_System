package com.hms.Patientrepo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hms.model.Patient;

public interface Patientrepo extends JpaRepository<Patient,Integer> {

}
