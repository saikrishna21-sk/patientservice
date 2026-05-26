package com.medicare.patient_service.service;

import java.util.List;

import com.medicare.patient_service.entity.Patient;

public interface PatientService {
         
	
	List<Patient> getAllPatients();
	
	Patient getPatientById(Long id);

	Patient savePatient(Patient patient);
}
