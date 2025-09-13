package com.springJpa.HospitalManagment.dto;

import com.springJpa.HospitalManagment.entity.type.BloodGroupType;
import lombok.Data;

import java.time.LocalDate;

@Data
public class PatientResponseDto {

    private Long id;
    private String name;
    private String gender;
    private LocalDate birthDate;
    private BloodGroupType bloodGroup;
    //    private PatientResponseDto patient;
}
