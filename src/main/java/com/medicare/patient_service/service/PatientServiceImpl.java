package com.medicare.patient_service.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.medicare.patient_service.entity.Patient;
import com.medicare.patient_service.repository.PatientRepository;

@Service
public class PatientServiceImpl implements PatientService{
     @Autowired
	private PatientRepository patientRepository;
	@Override
	public Patient savePatient(Patient patient) {
		return patientRepository.save(patient);
	}

	@Override
	public List<Patient> getAllPatients() {
		return patientRepository.findAll();
	}

	@Override
	public Patient getPatientById(Long id) {
		return patientRepository.findById(id).orElseThrow(() -> new RuntimeException("patient not found"));
	}
	

}
