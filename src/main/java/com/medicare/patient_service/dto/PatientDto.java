package com.medicare.patient_service.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PatientDto {

    private Long id;

    @NotBlank(message="Name required")
    private String name;

    @NotNull(message="Age required")
    private Integer age;

    @NotBlank(message="Disease required")
    private String disease;
}