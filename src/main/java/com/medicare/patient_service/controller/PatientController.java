package com.medicare.patient_service.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.medicare.patient_service.dto.PatientDto;
import com.medicare.patient_service.entity.Patient;
import com.medicare.patient_service.service.PatientService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/patients")
public class PatientController {

	@Autowired
	private PatientService patientService;

	@PostMapping
	public Patient savePatient(@Valid @RequestBody PatientDto patientDto) {

		return patientService.savePatient(patientDto);
	}

	@GetMapping
	public List<Patient> getAllPatients() {
		return patientService.getAllPatients();
	}

	@GetMapping("/{id}")
	public Patient getPatientById(@PathVariable Long id) {

		return patientService.getPatientById(id);
	}
}