package com.employeecomm.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Entity
@Table(name = "employee_documents")
public class EmployeeDocument 
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long documentId;
	private String employeeId;
	private String registrationId;
	private String orginalFileName;
	private String storedFileName;
	private String filePath;
	private String contentType;
	private Long fileSize;
}
