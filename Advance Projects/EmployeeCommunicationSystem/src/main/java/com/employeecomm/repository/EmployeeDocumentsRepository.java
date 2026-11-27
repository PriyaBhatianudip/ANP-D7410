package com.employeecomm.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.employeecomm.entity.EmployeeDocument;

public interface EmployeeDocumentsRepository extends 
JpaRepository<EmployeeDocument, Long>
{
	List<EmployeeDocument> findByRegistrationId(String registrationId);
	
	List<EmployeeDocument> findByEmployeeId(String employeeId);
	
	void deleteByRegistrationId(String registrationId);
}
