package com.hms.Patientrepo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hms.model.Doctor;

@Repository
public interface Doctorrepo extends JpaRepository<Doctor,Long>{

}
