package com.org.HospitalCareOrchestration.repository;

import com.org.HospitalCareOrchestration.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<Doctor,Long> {
}
