package com.medicare.patient_service.service;

import java.util.List;

import com.medicare.patient_service.dto.PatientDto;
import com.medicare.patient_service.entity.Patient;

public interface PatientService {

	Patient savePatient(PatientDto patientDto);

	List<Patient> getAllPatients();

	Patient getPatientById(Long id);
}