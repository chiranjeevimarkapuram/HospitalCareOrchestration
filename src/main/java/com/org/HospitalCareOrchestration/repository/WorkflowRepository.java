package com.org.HospitalCareOrchestration.repository;

import com.org.HospitalCareOrchestration.entity.Workflow;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WorkflowRepository extends JpaRepository<Workflow,Long> {

}
