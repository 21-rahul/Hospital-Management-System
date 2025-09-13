package com.springJpa.HospitalManagment.repository;

import com.springJpa.HospitalManagment.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<Doctor,Long> {
}
