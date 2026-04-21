package com.org.HospitalCareOrchestration.repository;

import com.org.HospitalCareOrchestration.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<Patient,Long> {

}
